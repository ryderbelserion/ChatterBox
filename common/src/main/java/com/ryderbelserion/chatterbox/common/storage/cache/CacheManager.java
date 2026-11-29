package com.ryderbelserion.chatterbox.common.storage.cache;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.ryderbelserion.chatterbox.common.adapters.ServerAdapter;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

public class CacheManager {

    private final Cache<String, ServerAdapter> servers = Caffeine.newBuilder().expireAfterAccess(20, TimeUnit.MINUTES).build();

    public ServerAdapter addServerAdapter(final String name, final ServerAdapter adapter) {
        this.servers.put(name, adapter);

        return this.servers.getIfPresent(name);
    }

    public Optional<ServerAdapter> getServerAdapter(final String name) {
        return Optional.ofNullable(this.servers.getIfPresent(name));
    }

    public void removeServerAdapter(final String name) {
        this.servers.invalidate(name);
    }

    public boolean hasServerData(final String name) {
        return this.servers.getIfPresent(name) != null;
    }
}