package com.ryderbelserion.chatterbox.common.storage.holder;

import com.ryderbelserion.chatterbox.api.adapters.AbstractSenderAdapter;
import com.ryderbelserion.chatterbox.api.storage.AbstractStorageHolder;
import com.ryderbelserion.chatterbox.common.adapters.ServerAdapter;
import com.ryderbelserion.chatterbox.common.storage.impl.ConnectionFactory;
import com.ryderbelserion.fusion.api.exceptions.FusionException;
import org.jetbrains.annotations.ApiStatus;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;

public class StorageHolder extends AbstractStorageHolder {

    private final ConnectionFactory factory;

    public StorageHolder(final ConnectionFactory factory) {
        this.factory = factory;
    }

    @ApiStatus.Internal
    @Override
    public Connection getConnection() {
        try {
            return this.factory.getConnection();
        } catch (final SQLException exception) {
            throw new FusionException("Failed to get connection. (%s)".formatted(exception.getMessage()));
        }
    }

    @Override
    public StorageHolder init() {
        this.factory.init();

        return this;
    }

    @Override
    public StorageHolder save() {
        this.factory.save();

        return this;
    }

    @Override
    public StorageHolder stop() {
        this.factory.stop();

        return this;
    }

    @Override
    public void populate(final AbstractSenderAdapter user) {
        this.factory.populate(user);
    }

    @Override
    public void removeUser(final AbstractSenderAdapter user) {
        this.factory.removeUser(user);
    }

    @Override
    public void addUser(final AbstractSenderAdapter user) {
        this.factory.addUser(user);
    }

    @Override
    public boolean hasUser(final AbstractSenderAdapter user) {
        return this.factory.hasUser(user);
    }

    @Override
    public Optional<ServerAdapter> getServerData(final String serverName) {
        return this.factory.getServerData(serverName);
    }

    @Override
    public ServerAdapter getServerData() {
        return this.factory.getServerData();
    }

    @Override
    public boolean isMuted(final String serverName, final int isMuted) {
        return this.factory.isMuted(serverName, isMuted);
    }

    @Override
    public boolean isMuted(String serverName) {
        return this.factory.isMuted(serverName);
    }

    @Override
    public boolean hasServerData(final String serverName) {
        return this.factory.hasServerData(serverName);
    }

    @Override
    public Optional<ServerAdapter> getServerData(final String serverName, final boolean isQuery) {
        return this.factory.getServerData(serverName, isQuery);
    }

    @Override
    public boolean isMuted(final String serverName, final int isMuted, final boolean isQuery) {
        return this.factory.isMuted(serverName, isMuted, isQuery);
    }

    @Override
    public boolean isMuted(final String serverName, final boolean isQuery) {
        return this.factory.isMuted(serverName, isQuery);
    }

    @Override
    public ServerAdapter getServerData(final boolean isQuery) {
        return this.factory.getServerData(isQuery);
    }

    @Override
    public boolean hasServerData(final String serverName, final boolean isQuery) {
        return this.factory.hasServerData(serverName, isQuery);
    }

    @Override
    public void addServerData(final String serverName, final boolean isQuery) {
        this.factory.addServerData(serverName, isQuery);
    }

    @Override
    public void addServerData(final String serverName) {
        this.factory.addServerData(serverName);
    }
}