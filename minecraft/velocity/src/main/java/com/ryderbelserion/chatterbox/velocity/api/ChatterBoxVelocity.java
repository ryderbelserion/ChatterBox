package com.ryderbelserion.chatterbox.velocity.api;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.ryderbelserion.chatterbox.api.enums.server.ServerPlatform;
import com.ryderbelserion.chatterbox.common.ChatterBoxPlugin;
import com.ryderbelserion.chatterbox.velocity.ChatterBox;
import com.ryderbelserion.chatterbox.velocity.api.registry.VelocityUserRegistry;
import com.ryderbelserion.chatterbox.velocity.api.registry.adapters.VelocityUserAdapter;
import com.ryderbelserion.chatterbox.velocity.commands.BaseCommand;
import com.ryderbelserion.chatterbox.velocity.commands.admin.BroadcastCommand;
import com.ryderbelserion.chatterbox.velocity.commands.admin.ReloadCommand;
import com.ryderbelserion.chatterbox.velocity.commands.admin.chat.MuteChatCommand;
import com.ryderbelserion.chatterbox.velocity.commands.admin.chat.StaffChatCommand;
import com.ryderbelserion.chatterbox.velocity.commands.player.HubCommand;
import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.velocity.FusionVelocity;
import com.velocitypowered.api.command.*;
import com.velocitypowered.api.proxy.ConsoleCommandSource;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.scheduler.ScheduledTask;
import com.velocitypowered.api.scheduler.Scheduler;
import net.kyori.adventure.audience.Audience;
import org.jspecify.annotations.NonNull;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

public class ChatterBoxVelocity extends ChatterBoxPlugin<ScheduledTask, Audience, FusionVelocity, VelocityUserAdapter> {

    private final ChatterBox instance;
    private final ProxyServer server;

    public ChatterBoxVelocity(@NonNull final ChatterBox instance) {
        super(instance.getPath(), new FusionVelocity(instance.getLogger(), "chatterbox", instance.getPath()));

        this.instance = instance;
        this.server = this.instance.getServer();
    }

    private VelocityUserRegistry userRegistry;

    @Override
    public void init() {
        this.fusion.init();

        super.init();

        this.fusion.log(true, Level.warn, "<red>Value: %s", FusionKey.key("test", "testing123"));

        this.userRegistry = new VelocityUserRegistry();
        this.userRegistry.init();

        post();
    }

    @Override
    public void post() {
        super.post();

        final CommandManager commandManager = this.server.getCommandManager();

        List.of( // individual commands like /hub
                new HubCommand()
        ).forEach(key -> {
            final BrigadierCommand brigadier = key.getBrigadierCommand();

            commandManager.register(commandManager.metaBuilder(brigadier).build(), brigadier);
        });

        LiteralArgumentBuilder<CommandSource> root = new BaseCommand().registerPermissions().literal().createBuilder();

        List.of(
                new BroadcastCommand(),

                new StaffChatCommand(),
                new MuteChatCommand(),

                new ReloadCommand()
        ).forEach(key -> root.then(key.registerPermissions().literal()));

        final BrigadierCommand brigadier = new BrigadierCommand(root);

        commandManager.register(commandManager.metaBuilder(brigadier).build(), brigadier);

        this.instance.getFactory().make(this.instance, 30926);
    }

    @Override
    public @NonNull final VelocityUserRegistry getUserRegistry() {
        return this.userRegistry;
    }

    @Override
    public @NonNull final VelocityUserAdapter getSenderAdapter(@NonNull final UUID uuid) {
        return this.userRegistry.getUser(uuid).orElse(getConsoleAdapter());
    }

    @Override
    public @NonNull final VelocityUserAdapter getConsoleAdapter() {
        return this.userRegistry.getConsole();
    }

    @Override
    public @NonNull final ServerPlatform getPlatform() {
        return ServerPlatform.VELOCITY;
    }

    @Override
    public final boolean hasPermission(@NonNull final String permission, @NonNull final Audience sender) {
        if (sender instanceof Player player) {
            return player.hasPermission(permission);
        }

        return sender instanceof ConsoleCommandSource;
    }

    @Override
    public final int getPlayerCount() {
        return this.server.getPlayerCount();
    }

    @Override
    public void runTask(@NonNull final Consumer<ScheduledTask> consumer, final long seconds, final long delay) {
        final Scheduler scheduler = this.server.getScheduler();

        final Scheduler.TaskBuilder builder = scheduler.buildTask(
                this.instance,
                consumer
        );

        if (seconds > 0) {
            builder.repeat(seconds, TimeUnit.SECONDS);
        }

        if (delay > 0) {
            builder.delay(delay, TimeUnit.SECONDS);
        }

        builder.schedule();
    }

    public @NonNull final ProxyServer getServer() {
        return this.server;
    }
}