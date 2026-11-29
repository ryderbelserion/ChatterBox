package com.ryderbelserion.chatterbox.common.storage.cache;

import com.ryderbelserion.chatterbox.common.adapters.ServerAdapter;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class CacheManager {

    private final Map<String, ServerAdapter> servers = new HashMap<>();

    public ServerAdapter addServerAdapter(final String serverName, final ServerAdapter adapter) {
        return this.servers.computeIfAbsent(serverName, _ -> adapter);
    }

    public Optional<ServerAdapter> getServerAdapter(final String serverName) {
        return Optional.ofNullable(this.servers.getOrDefault(serverName, new ServerAdapter(serverName, 0)));
    }

    public void removeServerAdapter(final String serverName) {
        this.servers.remove(serverName);
    }

    public boolean hasServerData(final String serverName) {
        return this.servers.containsKey(serverName);
    }
}