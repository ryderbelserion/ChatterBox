package com.ryderbelserion.chatterbox.api.configs.types;

import com.ryderbelserion.chatterbox.api.enums.FileKeys;
import org.jspecify.annotations.NonNull;
import org.spongepowered.configurate.CommentedConfigurationNode;

public class ServerConfig {

    private final FilterConfig filterConfig;

    public ServerConfig() {
        final CommentedConfigurationNode config = FileKeys.server.getConfig();

        this.filterConfig = new FilterConfig(config.node("settings", "log-filter"));
    }

    public @NonNull final FilterConfig getFilterConfig() {
        return this.filterConfig;
    }
}