package com.ryderbelserion.chatterbox.common;

import com.ryderbelserion.chatterbox.ChatterBoxProvider;
import com.ryderbelserion.chatterbox.api.ChatterBox;
import com.ryderbelserion.chatterbox.api.adapters.AbstractGroupAdapter;
import com.ryderbelserion.chatterbox.api.adapters.AbstractSenderAdapter;
import com.ryderbelserion.chatterbox.api.configs.types.FilterConfig;
import com.ryderbelserion.chatterbox.api.configs.types.ServerConfig;
import com.ryderbelserion.chatterbox.api.configs.types.discord.DiscordConfig;
import com.ryderbelserion.chatterbox.api.enums.messages.Message;
import com.ryderbelserion.chatterbox.api.enums.server.ServerPermissions;
import com.ryderbelserion.chatterbox.api.enums.server.ServerPlatform;
import com.ryderbelserion.chatterbox.common.adapters.filter.types.RegexFilterAdapter;
import com.ryderbelserion.chatterbox.common.adapters.filter.types.SimpleFilterAdapter;
import com.ryderbelserion.chatterbox.common.discord.DiscordManager;
import com.ryderbelserion.chatterbox.api.configs.types.keys.DatabaseKeys;
import com.ryderbelserion.chatterbox.api.configs.types.keys.RootKeys;
import com.ryderbelserion.chatterbox.api.configs.ConfigManager;
import com.ryderbelserion.chatterbox.common.groups.LuckPermsSupport;
import com.ryderbelserion.chatterbox.common.storage.StorageManager;
import com.ryderbelserion.chatterbox.common.storage.cache.CacheManager;
import com.ryderbelserion.chatterbox.common.storage.holder.StorageHolder;
import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.core.api.registry.message.MessageRegistry;
import com.ryderbelserion.fusion.files.FileManager;
import com.ryderbelserion.fusion.files.enums.FileType;
import com.ryderbelserion.fusion.kyori.FusionKyori;
import com.ryderbelserion.fusion.kyori.api.mods.ModRegistry;
import com.ryderbelserion.fusion.paper.config.properties.PropertyManager;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import org.apache.logging.log4j.core.Logger;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;
import org.spongepowered.configurate.CommentedConfigurationNode;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.function.Consumer;

public abstract class ChatterBoxPlugin<R, S extends Audience, F extends FusionKyori<S>, A extends AbstractSenderAdapter<Component, S, F>> extends ChatterBox<Component, S, A, F> {

    protected final MessageRegistry messageRegistry;
    protected final ConfigManager configManager;
    protected final FileManager fileManager;
    protected final ModRegistry modRegistry;
    protected final F fusion;

    protected DiscordManager discordManager;
    protected PropertyManager config;

    protected CacheManager cacheManager;
    protected StorageHolder holder;

    public ChatterBoxPlugin(final F fusion) {
        super(fusion.getDataPath());

        this.configManager = new ConfigManager(this.path, getPlatform());

        this.fusion = fusion;
        this.messageRegistry = this.fusion.getMessageRegistry();
        this.fileManager = this.fusion.getFileManager();
        this.modRegistry = this.fusion.getModRegistry();
    }

    public void runTask(final Consumer<R> consumer, final long seconds, final long delay) {

    }

    public void runTask(final Consumer<R> consumer, final long seconds) {
        runTask(consumer, seconds, 0);
    }

    public void runTask(final Consumer<R> consumer) {
        runTask(consumer, 0, 0);
    }

    public void runDelayedTask(final Consumer<R> consumer, final long delay) {
        runTask(consumer, 0, delay);
    }

    public void sendTitle(
            final S sender, final boolean notifyServer,
            final String title, final String subtitle, final int duration, final int fadeIn, final int fadeOut,
            final Map<String, String> placeholders
    ) {

    }

    public void sendMessageOfTheDay(final CommentedConfigurationNode config, final S sender, final Map<String, String> placeholders) {
        if (config.node("root", "motd", "toggle").getBoolean(false)) {
            final int delay = config.node("root", "motd", "delay").getInt(0);

            if (delay > 0) {
                runDelayedTask(_ -> Message.message_of_the_day.sendMessage(sender, placeholders), delay);

                return;
            }

            Message.message_of_the_day.sendMessage(sender, placeholders);
        }
    }

    public abstract int getPlayerCount();

    @Override
    public void init() {
        ChatterBoxProvider.register(this);

        try {
            Files.createDirectories(this.path);
        } catch (final IOException ignored) {}

        final ServerPlatform platform = getPlatform();

        final String jarFolder = platform.getJarFolder();

        this.fileManager
                .addFile(this.path.resolve("server.yml"), FileType.YAML)
                .addFolder(this.path.resolve("discord"), FileType.YAML)
                .addFolder(this.path.resolve("locale"), jarFolder, FileType.YAML);

        final List<String> files = new ArrayList<>(List.of(
                "messages.yml",
                "config.yml"
        ));

        switch (platform) {
            case HYTALE, MINECRAFT -> files.addAll(List.of("chat.yml", "traffic.yml"));
        }

        files.forEach(file -> this.fileManager.addFile(this.path.resolve(file), jarFolder, FileType.YAML));

        this.configManager.init();
        this.config = this.configManager.getConfig();

        List.of(
                new LuckPermsSupport(platform)
        ).forEach(mod -> this.modRegistry.addMod(mod.getKey(), mod));

        loadMessages();

        this.cacheManager = new CacheManager(); // quick read cache for common values.
        this.holder = new StorageManager(this).init();

        this.holder.addServerData(getServerName());
    }

    @Override
    public void loadMessages() {
        this.messageRegistry.init(action -> {
            final List<Path> paths = this.fileManager.getFilesByPath(this.path.resolve("locale"), List.of(".yml"), 1);

            paths.add(this.path.resolve("messages.yml")); // add to list

            final ServerPlatform platform = getPlatform();

            for (final Path path : paths) {
                this.fileManager.getYamlFile(path).ifPresentOrElse(file -> {
                    final String fileName = file.getName();

                    final FusionKey key = FusionKey.key(ChatterBox.namespace, fileName.equalsIgnoreCase("messages.yml") ? "default" : fileName.toLowerCase());

                    for (final Message message : Message.values()) {
                        switch (platform) {
                            case MINECRAFT, HYTALE -> message.addMinecraftKey(action, file, key);
                            case VELOCITY -> message.addVelocityKey(action, file, key);
                            default -> message.addKey(action, file, key);
                        }
                    }
                }, () -> this.fusion.log(Level.warn, "Path %s not found in cache.".formatted(path)));
            }
        });
    }

    @Override
    public void post() {
        final DiscordConfig discordConfig = this.configManager.getDiscordConfig();

        if (discordConfig.isEnabled()) {
            this.discordManager = new DiscordManager(this.fusion, this);
            this.discordManager.init();
        }

        final ServerConfig serverConfig = this.configManager.getServerConfig();
        final FilterConfig config = serverConfig.getFilterConfig();

        if (config.isEnabled()) {
            final Logger logger = (Logger) org.apache.logging.log4j.LogManager.getRootLogger();

            if (config.isUseRegex()) {
                logger.addFilter(new RegexFilterAdapter(config));
            } else {
                logger.addFilter(new SimpleFilterAdapter(config));
            }
        }

        for (final ServerPermissions permission : ServerPermissions.values()) {
            permission.registerPermission();
        }
    }

    @Override
    public void reload() {
        this.fileManager.refresh(false).addFolder(this.path.resolve("locale"), FileType.YAML);

        this.fusion.reload();

        this.configManager.reload();

        loadMessages();

        if (this.discordManager != null) {
            this.discordManager.init();
        }
    }

    @Override
    public void shutdown() {
        if (this.discordManager != null) {
            this.discordManager.stop();
        }
    }

    @Override
    public @NonNull final ConfigManager getConfigManager() {
        return this.configManager;
    }

    @Override
    public @NonNull final StorageHolder getStorageHolder() {
        return this.holder;
    }

    @Override
    public @NonNull final F getFusion() {
        return this.fusion;
    }

    @Override
    public @NonNull final String getServerName() {
        return this.config.getProperty(RootKeys.server_name);
    }

    @Override
    public final int queryTime() {
        return this.config.getProperty(DatabaseKeys.query_timeout);
    }

    @Override
    public final int timeout() {
        return this.config.getProperty(RootKeys.future_timeout);
    }

    public final Map<String, String> getPlaceholders(@Nullable final AbstractSenderAdapter<Component, S, F> user, final String playerName) {
        final Map<String, String> placeholders = new HashMap<>();

        placeholders.putIfAbsent("{player}", playerName);

        if (user != null) {
            final AbstractGroupAdapter adapter = user.getGroupAdapter();

            final Map<String, String> map = adapter.getPlaceholders();

            if (!map.isEmpty()) {
                placeholders.putAll(map);
            }
        }

        return placeholders;
    }

    public final DiscordManager getDiscordManager() {
        return this.discordManager;
    }

    public final CacheManager getCacheManager() {
        return this.cacheManager;
    }
}