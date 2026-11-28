package com.ryderbelserion.chatterbox.common.storage.cache;

import com.ryderbelserion.chatterbox.common.adapters.ServerAdapter;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class CacheManager {

    private final Map<String, ServerAdapter> servers = new HashMap<>();

    public ServerAdapter addServerAdapter(final String name, final ServerAdapter adapter) {
        return this.servers.computeIfAbsent(name, _ -> adapter);
    }

    public Optional<ServerAdapter> getServerAdapter(final String name) {
        return Optional.of(this.servers.get(name));
    }

    public boolean hasServerData(final String name) {
        return this.servers.containsKey(name);
    }
}