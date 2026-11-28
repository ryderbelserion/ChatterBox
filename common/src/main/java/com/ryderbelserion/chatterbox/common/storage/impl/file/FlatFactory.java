package com.ryderbelserion.chatterbox.common.storage.impl.file;

import com.ryderbelserion.chatterbox.common.ChatterBoxPlugin;
import com.ryderbelserion.chatterbox.common.storage.cache.CacheManager;
import com.ryderbelserion.chatterbox.common.storage.impl.ConnectionFactory;
import com.ryderbelserion.fusion.core.FusionCore;
import org.jspecify.annotations.NullMarked;

@NullMarked
public abstract class FlatFactory extends ConnectionFactory {

    protected final CacheManager cacheManager;
    protected final ChatterBoxPlugin plugin;
    protected final FusionCore fusion;
    protected final String impl;

    public FlatFactory(final ChatterBoxPlugin plugin, final String impl) {
        this.cacheManager = plugin.getCacheManager();
        this.fusion = plugin.getFusion();
        this.plugin = plugin;
        this.impl = impl;
    }

    @Override
    public final String getServerName() {
        return this.plugin.getServerName();
    }

    @Override
    public final int queryTimeout() {
        return this.plugin.queryTime();
    }

    @Override
    public final String getImpl() {
        return this.impl;
    }

    @Override
    public final int timeout() {
        return this.plugin.timeout();
    }
}