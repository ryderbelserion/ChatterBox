package com.ryderbelserion.chatterbox.api.configs;

import com.ryderbelserion.chatterbox.api.configs.types.ServerConfig;
import com.ryderbelserion.chatterbox.api.configs.types.traffic.TrafficConfig;
import com.ryderbelserion.chatterbox.api.configs.types.keys.DatabaseKeys;
import com.ryderbelserion.chatterbox.api.configs.types.keys.RootKeys;
import com.ryderbelserion.chatterbox.common.enums.FileKeys;
import com.ryderbelserion.chatterbox.api.configs.types.discord.DiscordConfig;
import com.ryderbelserion.fusion.config.ConfigBuilder;
import com.ryderbelserion.fusion.config.properties.PropertyManager;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import org.spongepowered.configurate.loader.HeaderMode;
import org.spongepowered.configurate.yaml.enums.NodeStyle;
import java.nio.file.Path;

public class ConfigManager {

    private final Path path;

    public ConfigManager(final Path path) {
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

        this.trafficConfig = new TrafficConfig(FileKeys.traffic.getYamlConfig());
    }

    public void reload() {
        this.discordConfig = new DiscordConfig(this.config.getProperty(RootKeys.timezone));

        this.serverConfig = new ServerConfig();

        this.trafficConfig = new TrafficConfig(FileKeys.traffic.getYamlConfig());
    }

    public @NotNull final TrafficConfig getTrafficConfig() {
        return this.trafficConfig;
    }

    public @NotNull final DiscordConfig getDiscordConfig() {
        return this.discordConfig;
    }

    public @NotNull final ServerConfig getServerConfig() {
        return this.serverConfig;
    }

    public @NonNull final PropertyManager getConfig() {
        return this.config;
    }
}