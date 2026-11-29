package com.ryderbelserion.chatterbox.api.storage;

import com.ryderbelserion.chatterbox.api.adapters.AbstractServerAdapter;
import com.ryderbelserion.chatterbox.api.enums.ResultKey;

import java.util.Optional;

public interface AbstractServerHolder<T extends AbstractServerAdapter> {

    Optional<T> getServerData(final String serverName, final boolean isQuery);

    boolean isMuted(final String serverName, final int isMuted, final boolean isQuery);

    boolean isMuted(final String serverName, final boolean isQuery);

    T getServerData(final boolean isQuery);

    boolean hasServerData(final String serverName, final boolean isQuery);

    void addServerData(final String serverName, final boolean isQuery);

    default void addServerData(final String serverName) {
        addServerData(serverName, false);
    }

    default boolean hasServerData(final String serverName) {
        return hasServerData(serverName, false);
    }

    default Optional<T> getServerData(final String serverName) {
        return getServerData(serverName, false);
    }

    default T getServerData() {
        return getServerData(false);
    }

    default boolean isMuted(final String serverName, final int isMuted) {
        return isMuted(serverName, isMuted, false);
    }

    default boolean isMuted(final String serverName) {
        return isMuted(serverName, false);
    }
}