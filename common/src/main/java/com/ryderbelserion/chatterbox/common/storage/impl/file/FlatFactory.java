package com.ryderbelserion.chatterbox.common.storage.impl.file;

import com.ryderbelserion.chatterbox.common.ChatterBoxPlugin;
import com.ryderbelserion.chatterbox.common.storage.impl.ConnectionFactory;
import com.ryderbelserion.fusion.core.FusionCore;
import org.jspecify.annotations.NullMarked;

@NullMarked
public abstract class FlatFactory extends ConnectionFactory {

    protected final ChatterBoxPlugin plugin;
    protected final FusionCore fusion;
    protected final String impl;

    public FlatFactory(final ChatterBoxPlugin plugin, final String impl) {
        this.fusion = plugin.getFusion();
        this.plugin = plugin;
        this.impl = impl;
    }

    @Override
    public String getImpl() {
        return this.impl;
    }

    @Override
    public int queryTimeout() {
        return this.plugin.queryTime();
    }

    @Override
    public int timeout() {
        return this.plugin.timeout();
    }
}