package com.ryderbelserion.chatterbox.common.configs.types.traffic;

import org.jspecify.annotations.NullMarked;
import org.spongepowered.configurate.CommentedConfigurationNode;

@NullMarked
public final class TitleConfig {

    private final boolean isTitleEnabled;
    private final String header;
    private final String footer;

    private final int duration;
    private final int fadeOut;
    private final int fadeIn;

    public TitleConfig(final CommentedConfigurationNode configuration, final String defaultHeader, final String defaultFooter) {
        this.isTitleEnabled = configuration.node("toggle").getBoolean(false);
        this.header = configuration.node("header").getString(defaultHeader);
        this.footer = configuration.node("footer").getString(defaultFooter);

        this.duration = configuration.node("delay", "duration").getInt(5);
        this.fadeOut = configuration.node("delay", "fade", "out").getInt(1);
        this.fadeIn = configuration.node("delay", "fade", "in").getInt(1);
    }

    public boolean isTitleEnabled() {
        return this.isTitleEnabled;
    }

    public String getHeader() {
        return this.header;
    }

    public String getFooter() {
        return this.footer;
    }

    public int getDuration() {
        return this.duration;
    }

    public int getFadeOut() {
        return this.fadeOut;
    }

    public int getFadeIn() {
        return this.fadeIn;
    }
}