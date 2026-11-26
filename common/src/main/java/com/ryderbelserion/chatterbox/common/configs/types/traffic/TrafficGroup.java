package com.ryderbelserion.chatterbox.common.configs.types.traffic;

import org.jspecify.annotations.NullMarked;
import org.spongepowered.configurate.CommentedConfigurationNode;

@NullMarked
public final class TrafficGroup {

    private final boolean isEnabled;
    private final TitleConfig title;
    private final String output;

    public TrafficGroup(final CommentedConfigurationNode configuration,
                        final String output,
                        final String header,
                        final String footer,
                        final boolean isEnabled
    ) {
        this.output = configuration.node("output").getString(output);
        this.title = new TitleConfig(
                configuration.node("title"),
                header,
                footer
        );

        this.isEnabled = configuration.node("toggle").getBoolean(isEnabled);
    }

    public TitleConfig getTitle() {
        return this.title;
    }

    public boolean isEnabled() {
        return this.isEnabled;
    }

    public String getOutput() {
        return this.output;
    }
}