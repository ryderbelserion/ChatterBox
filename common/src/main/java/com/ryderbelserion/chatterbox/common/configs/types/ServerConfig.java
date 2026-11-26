package com.ryderbelserion.chatterbox.common.configs.types;

import com.ryderbelserion.chatterbox.common.enums.FileKeys;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.configurate.CommentedConfigurationNode;

public class ServerConfig {

    private FilterConfig filterConfig;

    public ServerConfig init() {
        final CommentedConfigurationNode config = FileKeys.server.getYamlConfig();

        this.filterConfig = new FilterConfig(config.node("settings", "log-filter"));

        return this;
    }

    public @NotNull final FilterConfig getFilterConfig() {
        return this.filterConfig;
    }
}