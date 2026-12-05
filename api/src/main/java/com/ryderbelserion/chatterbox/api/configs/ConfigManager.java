package com.ryderbelserion.chatterbox.api.configs;

import com.ryderbelserion.chatterbox.api.configs.types.ServerConfig;
import com.ryderbelserion.chatterbox.api.configs.types.traffic.TrafficConfig;
import com.ryderbelserion.chatterbox.api.configs.types.keys.DatabaseKeys;
import com.ryderbelserion.chatterbox.api.configs.types.keys.RootKeys;
import com.ryderbelserion.chatterbox.api.enums.FileKeys;
import com.ryderbelserion.chatterbox.api.configs.types.discord.DiscordConfig;
import com.ryderbelserion.chatterbox.api.enums.server.ServerPlatform;
import com.ryderbelserion.fusion.paper.config.ConfigBuilder;
import com.ryderbelserion.fusion.paper.config.properties.PropertyManager;
import org.jspecify.annotations.NonNull;
import org.spongepowered.configurate.loader.HeaderMode;
import org.spongepowered.configurate.yaml.enums.NodeStyle;
import java.nio.file.Path;

public class ConfigManager {

    private final ServerPlatform platform;
    private final Path path;

    public ConfigManager(final Path path, final ServerPlatform platform) {
        this.platform = platform;
        this.path = path;
    }

    private TrafficConfig trafficConfig;
    private DiscordConfig discordConfig;
    private ServerConfig serverConfig;

    private PropertyManager config;

    public void init() {
        this.config = ConfigBuilder.withYamlPath(this.path.resolve("config.yml"))
                .configuration(RootKeys.class, DatabaseKeys.class)
                .withNodeStyle(NodeStyle.BLOCK)
                .withHeaderMode(HeaderMode.PRESERVE)
                .withIndent(1)
                .create();

        this.discordConfig = new DiscordConfig(this.config.getProperty(RootKeys.timezone));

        this.serverConfig = new ServerConfig();

        switch (this.platform) {
            case MINECRAFT, HYTALE -> {
                this.trafficConfig = new TrafficConfig(FileKeys.traffic.getConfig());
            }
        }
    }

    public void reload() {
        this.discordConfig = new DiscordConfig(this.config.getProperty(RootKeys.timezone));

        this.serverConfig = new ServerConfig();

        switch (this.platform) {
            case MINECRAFT, HYTALE -> {
                this.trafficConfig = new TrafficConfig(FileKeys.traffic.getConfig());
            }
        }
    }

    public @NonNull final TrafficConfig getTrafficConfig() {
        return this.trafficConfig;
    }

    public @NonNull final DiscordConfig getDiscordConfig() {
        return this.discordConfig;
    }

    public @NonNull final ServerConfig getServerConfig() {
        return this.serverConfig;
    }

    public @NonNull final PropertyManager getConfig() {
        return this.config;
    }
}