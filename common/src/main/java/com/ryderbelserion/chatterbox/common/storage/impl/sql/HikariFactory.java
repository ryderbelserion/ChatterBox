package com.ryderbelserion.chatterbox.common.storage.impl.sql;

import com.ryderbelserion.chatterbox.common.ChatterBoxPlugin;
import com.ryderbelserion.chatterbox.common.storage.StorageCredentials;
import com.ryderbelserion.fusion.api.exceptions.FusionException;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.jspecify.annotations.NonNull;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Map;

public abstract class HikariFactory extends SqlFactory {

    private final StorageCredentials credentials;

    private HikariDataSource source;

    public HikariFactory(
            @NonNull final StorageCredentials credentials,
            @NonNull final ChatterBoxPlugin plugin,
            @NonNull final String impl
    ) {
        super(plugin, impl);

        this.credentials = credentials;
    }

    public abstract String getDriverIdentifier();

    public abstract String getJDBCIdentifier();

    public abstract int getDefaultPort();

    protected void configure(
            @NonNull final HikariConfig config,
            @NonNull final String database,
            @NonNull final String username,
            @NonNull final String password,
            @NonNull final String address,
            final int port
    ) {
        config.setDriverClassName(getDriverIdentifier());

        config.setJdbcUrl(url().formatted(getJDBCIdentifier(), address, port == -1 ? getDefaultPort() : port, database));

        config.setUsername(username);
        config.setPassword(password);
    }

    @Override
    public void init() {
        final HikariConfig config = new HikariConfig();

        config.setPoolName("corecraft-hikari");

        configure(
                config,
                this.credentials.database(),
                this.credentials.username(),
                this.credentials.password(),
                this.credentials.address(),
                this.credentials.port()
        );

        for (final Map.Entry<String, Object> property : this.credentials.values().entrySet()) {
            config.addDataSourceProperty(property.getKey(), property.getValue());
        }

        config.setMaximumPoolSize(this.credentials.maxPoolSize());
        config.setMinimumIdle(this.credentials.minIdle());
        config.setMaxLifetime(this.credentials.maxLifetime());
        config.setKeepaliveTime(this.credentials.heartbeat());
        config.setConnectionTimeout(this.credentials.connectionTimeout());

        config.setInitializationFailTimeout(-1);

        this.source = new HikariDataSource(config);

        super.init();
    }

    @Override
    public void stop() {
        if (this.source != null) {
            this.source.close();
        }
    }

    @Override
    public Connection getConnection() throws SQLException {
        if (this.source == null) {
            throw new FusionException("Failed to get connection from pool. (Source returned null)");
        }

        final Connection connection = this.source.getConnection();

        if (connection == null) {
            throw new FusionException("Failed to get connection from pool. (getConnection returned null)");
        }

        return connection;
    }
}