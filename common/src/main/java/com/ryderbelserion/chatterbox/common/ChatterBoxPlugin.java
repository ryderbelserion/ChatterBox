package com.ryderbelserion.chatterbox.common;

import com.ryderbelserion.chatterbox.ChatterBoxProvider;
import com.ryderbelserion.chatterbox.api.ChatterBox;
import com.ryderbelserion.chatterbox.api.adapters.AbstractSenderAdapter;
import com.ryderbelserion.chatterbox.common.adapters.ServerAdapter;
import com.ryderbelserion.chatterbox.common.discord.DiscordManager;
import com.ryderbelserion.chatterbox.api.configs.types.keys.DatabaseKeys;
import com.ryderbelserion.chatterbox.api.configs.types.keys.RootKeys;
import com.ryderbelserion.chatterbox.api.configs.ConfigManager;
import com.ryderbelserion.fusion.config.properties.PropertyManager;
import com.ryderbelserion.fusion.kyori.FusionKyori;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;
import org.spongepowered.configurate.CommentedConfigurationNode;
import java.io.*;
import java.nio.file.Files;
import java.util.*;
import java.util.function.Consumer;

public abstract class ChatterBoxPlugin<R, S extends Audience, F extends FusionKyori<S>, A extends AbstractSenderAdapter<Component, S>> extends ChatterBox<Component, S, A, F> {

    protected final ConfigManager configManager;
    protected final F fusion;

    protected DiscordManager discordManager;
    protected ServerAdapter serverAdapter; //todo() replace with database
    protected PropertyManager config;

    public ChatterBoxPlugin(final F fusion) {
        super(fusion.getDataPath());

        this.configManager = new ConfigManager(this.path);

        this.fusion = fusion;
    }

    public void broadcast(final S sender, final String message, final Map<String, String> placeholders) {

    }

    public void broadcast(final String message, final Map<String, String> placeholders) {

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

            //final ISenderAdapter adapter = getSenderAdapter();

            if (delay > 0) {
                //runDelayedTask(_ -> adapter.sendMessage(sender, Message.message_of_the_day.getKey(), placeholders), delay);

                return;
            }

            //adapter.sendMessage(sender, Messages.message_of_the_day.getKey(), placeholders);
        }
    }

    public abstract int getPlayerCount();

    @Override
    public void init() {
        ChatterBoxProvider.register(this);

        try {
            Files.createDirectories(this.path);
        } catch (final IOException ignored) {}

        /*final ServerPlatform platform = getPlatform();
        final String jarFolder = platform.getJarFolder();

        this.fileManager.addFolder(this.dataPath.resolve("discord"), FileType.YAML);

        this.fileManager.addFile(this.dataPath.resolve("server.json"), FileType.JSON);

        this.fileManager.addFolder(this.dataPath.resolve("locale"), jarFolder, FileType.YAML);

        final List<String> files = new ArrayList<>(List.of(
                "messages.yml",
                "config.yml"
        ));

        switch (platform) {
            case HYTALE, MINECRAFT -> files.add("chat.yml");
        }

        files.forEach(file -> this.fileManager.addFile(this.dataPath.resolve(file), jarFolder, FileType.YAML));

        final ModRegistry registry = this.fusion.getModRegistry();

        List.of(
                new LuckPermsSupport(platform)
        ).forEach(mod -> registry.addMod(mod.getKey(), mod));

        this.serverAdapter = new ServerAdapter();*/
    }

    @Override
    public void loadMessages() {
        /*this.messageRegistry.init(action -> {
            final List<Path> paths = this.fileManager.getFilesByPath(this.dataPath.resolve("locale"), List.of(".yml"), 1);

            paths.add(this.dataPath.resolve("messages.yml")); // add to list

            final ServerPlatform platform = getPlatform();

            for (final Path path : paths) {
                this.fileManager.getYamlFile(path).ifPresentOrElse(file -> {
                    final String fileName = file.getName();

                    final FusionKey key = FusionKey.key(ChatterBox.namespace, fileName.equalsIgnoreCase("messages.yml") ? "default" : fileName.toLowerCase());

                    final CommentedConfigurationNode configuration = file.getConfig();

                    for (final Messages message : Messages.values()) {
                        switch (platform) {
                            case MINECRAFT, HYTALE -> message.addMinecraftKey(action, configuration, key);
                            case VELOCITY -> message.addVelocityKey(action, configuration, key);
                            default -> message.addKey(action, configuration, key);
                        }
                    }
                }, () -> this.fusion.log(Level.warn, "Path %s not found in cache.".formatted(path)));
            }
        });*/
    }

    @Override
    public void post() {
        /*this.configManager.init();

        loadMessages();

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
        }*/
    }

    @Override
    public void reload() {
        /*this.fileManager.refresh(false).addFolder(this.dataPath.resolve("locale"), FileType.YAML);

        this.fusion.reload();

        this.configManager.reload();

        loadMessages();

        if (this.discordManager != null) {
            this.discordManager.init();
        }*/
    }

    @Override
    public void shutdown() {
        this.discordManager.stop();
    }

    @Override
    public final ServerAdapter getServerAdapter() {
        return this.serverAdapter;
    }

    public final Map<String, String> getPlaceholders(@Nullable final AbstractSenderAdapter<Component, S> user, final String playerName) {
        final Map<String, String> placeholders = new HashMap<>();

        placeholders.putIfAbsent("{player}", playerName);

        /*if (user != null) {
            final AbstractGroupAdapter adapter = user.getGroupAdapter();

            final Map<String, String> map = adapter.getPlaceholders();

            if (!map.isEmpty()) {
                placeholders.putAll(map);
            }
        }*/

        return placeholders;
    }

    @Override
    public @NonNull final ConfigManager getConfigManager() {
        return this.configManager;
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

    public final DiscordManager getDiscordManager() {
        return this.discordManager;
    }
}