package com.ryderbelserion.chatterbox.common.configs;

import com.ryderbelserion.chatterbox.common.configs.types.ServerConfig;
import com.ryderbelserion.chatterbox.common.configs.types.traffic.TrafficConfig;
import com.ryderbelserion.chatterbox.common.enums.FileKeys;
import com.ryderbelserion.chatterbox.common.configs.types.discord.DiscordConfig;
import com.ryderbelserion.chatterbox.common.storage.StorageCredentials;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.configurate.CommentedConfigurationNode;

public class ConfigManager {

    private StorageCredentials credentials;

    private TrafficConfig trafficConfig;

    private DiscordConfig discord;
    private ServerConfig server;

    private String serverName;
    private String timezone;

    private int queryTimeout;
    private int futureTimeout;

    public void init() {
        final CommentedConfigurationNode configuration = FileKeys.config.getYamlConfig();

        this.serverName = configuration.node("root", "server-name").getString("global");
        this.timezone = configuration.node("root", "timezone").getString("America/New_York");

        this.discord = new DiscordConfig(this.timezone);

        this.server = new ServerConfig().init();

        final CommentedConfigurationNode storage = configuration.node("root", "storage");

        this.credentials = new StorageCredentials(
                storage.node("connection", "database").getString(""),
                storage.node("connection", "username").getString(""),
                storage.node("connection", "password").getString(""),
                storage.node("connection", "address").getString(""),
                storage.node("connection"),
                "",
                "",
                "",
                "",
                storage.node("connection", "port").getInt(-1),
                ""
        );

        this.queryTimeout = configuration.node("root").getInt(5);
        this.futureTimeout = configuration.node("root", "futures", "timeout").getInt(10);
    }

    public void reload() {
        final CommentedConfigurationNode configuration = FileKeys.config.getYamlConfig();

        this.serverName = configuration.node("root", "server-name").getString("global");
        this.timezone = configuration.node("root", "timezone").getString("America/New_York");

        this.discord = new DiscordConfig(this.timezone);

        this.server = new ServerConfig().init();

        this.queryTimeout = configuration.node("root").getInt(5);
        this.futureTimeout = configuration.node("root", "futures", "timeout").getInt(10);
    }

    public final int queryTime() {
        return this.queryTimeout;
    }

    public final int timeout() {
        return this.futureTimeout;
    }

    public @NotNull final DiscordConfig getDiscord() {
        return this.discord;
    }

    public @NotNull final ServerConfig getServer() {
        return this.server;
    }

    public @NotNull final String getServerName() {
        return this.serverName;
    }

    public @NotNull final String getTimezone() {
        return this.timezone;
    }
}