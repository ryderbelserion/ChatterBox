package com.ryderbelserion.chatterbox.paper.api;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.ryderbelserion.chatterbox.paper.ChatterBox;
import com.ryderbelserion.chatterbox.api.enums.server.ServerPlatform;
import com.ryderbelserion.chatterbox.paper.api.registry.PaperUserRegistry;
import com.ryderbelserion.chatterbox.paper.api.registry.adapters.PaperUserAdapter;
import com.ryderbelserion.chatterbox.paper.commands.BaseCommand;
import com.ryderbelserion.chatterbox.common.ChatterBoxPlugin;
import com.ryderbelserion.chatterbox.paper.commands.admin.BroadcastCommand;
import com.ryderbelserion.chatterbox.paper.commands.admin.ReloadCommand;
import com.ryderbelserion.chatterbox.paper.commands.admin.chat.MuteChatCommand;
import com.ryderbelserion.chatterbox.paper.commands.admin.chat.StaffChatCommand;
import com.ryderbelserion.chatterbox.paper.commands.player.MotdCommand;
import com.ryderbelserion.chatterbox.paper.commands.player.social.MsgCommand;
import com.ryderbelserion.chatterbox.paper.support.PlaceholderAPISupport;
import com.ryderbelserion.fusion.paper.FusionPaper;
import com.ryderbelserion.fusion.paper.builders.folia.FoliaScheduler;
import com.ryderbelserion.fusion.paper.builders.folia.Scheduler;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.plugin.lifecycle.event.LifecycleEventManager;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import io.papermc.paper.util.Tick;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.title.Title;
import org.bstats.bukkit.Metrics;
import org.bukkit.Server;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jspecify.annotations.NonNull;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Consumer;

public class ChatterBoxPaper extends ChatterBoxPlugin<FoliaScheduler, Audience, FusionPaper, PaperUserAdapter> {

    private final ChatterBox plugin;
    private final Server server;

    public ChatterBoxPaper(@NonNull final ChatterBox plugin, @NonNull final FusionPaper fusion) {
        super(fusion.getDataPath());

        this.plugin = plugin;
        this.server = this.plugin.getServer();
        this.fusion = fusion;
    }

    private PaperUserRegistry userRegistry;

    @Override
    public void init() {
        super.init();

        this.userRegistry = new PaperUserRegistry();
        this.userRegistry.init();

        post();
    }

    @Override
    public void post() {
        super.post();

        final LifecycleEventManager<Plugin> eventManager = this.plugin.getLoader().getLifecycleManager();

        // Register commands.
        eventManager.registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            LiteralArgumentBuilder<CommandSourceStack> root = new BaseCommand().registerPermissions().literal().createBuilder();

            List.of(
                    new BroadcastCommand(),

                    new StaffChatCommand(),
                    new MuteChatCommand(),

                    new ReloadCommand(),
                    new MotdCommand(),

                    new MsgCommand()
            ).forEach(command -> root.then(command.registerPermissions().literal()));

            event.registrar().register(root.build(), "The base command for ChatterBox");
        });

        if (this.fusion.isModReady("PlaceholderAPI")) {
            new PlaceholderAPISupport().register();
        }

        new Metrics(this.plugin.getLoader(), 30926);
    }

    @Override
    public @NonNull PaperUserAdapter getSenderAdapter(@NonNull final UUID uuid) {
        return this.userRegistry.getUser(uuid).orElse(getConsoleAdapter());
    }

    @Override
    public @NonNull PaperUserAdapter getConsoleAdapter() {
        return this.userRegistry.getConsole();
    }

    @Override
    public boolean hasPermission(@NonNull final String permission, @NonNull final Audience sender) {
        if (sender instanceof Player player) {
            return player.hasPermission(permission);
        }

        return sender instanceof ConsoleCommandSender;
    }

    @Override
    public @NonNull final PaperUserRegistry getUserRegistry() {
        return this.userRegistry;
    }

    @Override
    public @NonNull final ServerPlatform getPlatform() {
        return ServerPlatform.MINECRAFT;
    }

    @Override
    public final int getPlayerCount() {
        return this.server.getOnlinePlayers().size();
    }

    @Override
    public void runTask(@NonNull final Consumer<FoliaScheduler> consumer, final long seconds, final long delay) {
        if (seconds > 0) {
            new FoliaScheduler(this.plugin.getLoader(), Scheduler.global_scheduler) {
                @Override
                public void run() {
                    consumer.accept(this);
                }
            }.runAtFixedRate(delay, Tick.tick().fromDuration(Duration.ofSeconds(seconds))); // 20 ticks = 1 second

            return;
        }

        new FoliaScheduler(this.plugin.getLoader(), Scheduler.global_scheduler) {
            @Override
            public void run() {
                consumer.accept(this);
            }
        }.runDelayed(delay);
    }

    @Override
    public void broadcast(@NonNull final Audience sender, @NonNull final String message, @NonNull final Map<String, String> placeholders) {
        this.server.broadcast(this.fusion.asComponent(sender, message, placeholders));
    }

    @Override
    public void broadcast(@NonNull final String message, @NonNull final Map<String, String> placeholders) {
        broadcast(this.server.getConsoleSender(), message, placeholders);
    }

    @Override
    public void broadcast(@NonNull final Component message) {
        this.server.broadcast(message);
    }

    @Override
    public void sendTitle(
            @NonNull final Audience sender,
            final boolean notifyServer,
            @NonNull final String title, @NonNull final String subtitle, final int duration, final int fadeIn, final int fadeOut,
            @NonNull final Map<String, String> placeholders
    ) {
        this.server.showTitle(Title.title(
                this.fusion.asComponent(title, placeholders),
                this.fusion.asComponent(subtitle, placeholders),
                fadeIn,
                duration,
                fadeOut
        ));
    }

    public @NonNull final Server getServer() {
        return this.server;
    }
}