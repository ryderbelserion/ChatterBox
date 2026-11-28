package com.ryderbelserion.chatterbox.common.storage.holder;

import com.ryderbelserion.chatterbox.api.enums.ResultKey;
import com.ryderbelserion.chatterbox.api.storage.AbstractStorageHolder;
import com.ryderbelserion.chatterbox.common.adapters.ServerAdapter;
import com.ryderbelserion.chatterbox.common.storage.impl.ConnectionFactory;
import com.ryderbelserion.fusion.api.exceptions.FusionException;
import org.jetbrains.annotations.ApiStatus;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;
import java.util.UUID;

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
    public void removeUser(final UUID uuid) {

    }

    @Override
    public void addUser(final UUID uuid) {

    }

    @Override
    public boolean hasUser(final UUID uuid) {
        return false;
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
    public ResultKey updateServerMuteStatus(final String serverName, final int isMuted) {
        return this.factory.updateServerMuteStatus(serverName, isMuted);
    }

    @Override
    public boolean hasServerData(final String serverName) {
        return this.factory.hasServerData(serverName);
    }

    @Override
    public void addServerData(final String serverName) {
        this.factory.addServerData(serverName);
    }
}