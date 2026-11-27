package com.ryderbelserion.chatterbox.api.configs.types;

import com.ryderbelserion.chatterbox.api.enums.FileKeys;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.configurate.CommentedConfigurationNode;

public class ServerConfig {

    private final FilterConfig filterConfig;

    public ServerConfig() {
        final CommentedConfigurationNode config = FileKeys.server.getConfig();

        this.filterConfig = new FilterConfig(config.node("settings", "log-filter"));
    }

    public @NotNull final FilterConfig getFilterConfig() {
        return this.filterConfig;
    }
}