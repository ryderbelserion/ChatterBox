package com.ryderbelserion.chatterbox.api.configs.types.discord.features;

import org.jspecify.annotations.NonNull;
import org.spongepowered.configurate.CommentedConfigurationNode;

public class PresenceConfig {

    private boolean isEnabled;
    private String status;

    public PresenceConfig(@NonNull final CommentedConfigurationNode configuration) {
        init(configuration);
    }

    public void init(@NonNull final CommentedConfigurationNode configuration) {
        this.isEnabled = configuration.node("enabled").getBoolean(false);
        this.status = configuration.node("status").getString("");
    }

    public @NonNull final String getStatus() {
        return this.status;
    }

    public final boolean isEnabled() {
        return this.isEnabled && !this.status.isBlank();
    }
}