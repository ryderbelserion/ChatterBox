package com.ryderbelserion.chatterbox.discord;

import com.ryderbelserion.chatterbox.discord.api.commands.CommandHandler;
import com.ryderbelserion.chatterbox.discord.api.enums.Environment;
import com.ryderbelserion.chatterbox.discord.api.listeners.StatusListener;
import com.ryderbelserion.fusion.core.FusionCore;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.requests.GatewayIntent;
import net.dv8tion.jda.api.utils.cache.CacheFlag;
import org.jspecify.annotations.NonNull;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public abstract class DiscordPlugin {

    protected final FusionCore fusion;
    protected final Path dataPath;
    protected final JDA jda;

    public DiscordPlugin(
            @NonNull final FusionCore fusion,

            // discord only
            @NonNull final List<GatewayIntent> intents,
            @NonNull final List<CacheFlag> flags,
            @NonNull final String token
    ) {
        this.fusion = fusion;
        this.dataPath = this.fusion.getDataPath();

        this.jda = JDABuilder.createDefault(token, intents)
                .enableCache(flags)
                .disableCache(CacheFlag.VOICE_STATE, CacheFlag.STICKER, CacheFlag.SCHEDULED_EVENTS)
                .addEventListeners(new StatusListener(this))
                .build();
    }

    protected Environment environment = Environment.CONSTRUCTION;
    protected CommandHandler commandHandler;

    public abstract void onGuildReady(@NonNull final Guild guild);

    public void onReady(@NonNull final JDA jda) {
        this.commandHandler = new CommandHandler(jda);
    }

    public abstract void onReload(@NonNull final JDA jda);

    public abstract void onStop(@NonNull final JDA jda);

    public void addEventListener(@NonNull final Object... listeners) {
        this.jda.addEventListener(listeners);
    }

    public @NonNull final Environment getEnvironment() {
        return this.environment;
    }

    public @NonNull final Path getAddonDirectory() {
        return getDirectory().resolve("addons");
    }

    public @NonNull final Path getCacheDirectory() {
        return getDirectory().resolve("cache");
    }

    public @NonNull final Path getDirectory() {
        return this.dataPath.resolve("discord");
    }

    public void init() {
        final Path directory = getDirectory();

        try {
            if (!Files.exists(directory)) {
                Files.createDirectory(directory);
            }

            final Path addonDirectory = getAddonDirectory();

            if (!Files.exists(addonDirectory)) {
                Files.createDirectory(addonDirectory);
            }

            final Path cacheDirectory = getCacheDirectory();

            if (!Files.exists(cacheDirectory)) {
                Files.createDirectory(cacheDirectory);
            }
        } catch (final IOException exception) {
            exception.printStackTrace();
        }
    }

    public final void stop() {
        if (this.jda != null) {
            this.jda.shutdown();
        }
    }

    public @NonNull final JDA getJDA() {
        return this.jda;
    }
}