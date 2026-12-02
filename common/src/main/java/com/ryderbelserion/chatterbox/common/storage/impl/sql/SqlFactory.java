package com.ryderbelserion.chatterbox.common.storage.impl.sql;

import com.ryderbelserion.chatterbox.api.adapters.AbstractSenderAdapter;
import com.ryderbelserion.chatterbox.api.enums.ResultKey;
import com.ryderbelserion.chatterbox.common.ChatterBoxPlugin;
import com.ryderbelserion.chatterbox.common.adapters.ServerAdapter;
import com.ryderbelserion.chatterbox.common.storage.impl.file.FlatFactory;
import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.api.exceptions.FusionException;
import com.zaxxer.hikari.HikariDataSource;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.NullUnmarked;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public abstract class SqlFactory extends FlatFactory {

    protected final String create_users_table = "create table if not exists chatterbox_players(%s, %s, %s)"
            .formatted(
                    "uuid varchar(36) primary key",
                    "creation_date bigint not null",
                    "timezone varchar(36) not null default 'America/New_York'"
            );

    protected final String create_servers_table = "create table if not exists chatterbox_servers(%s, %s)"
            .formatted(
                    "server_name varchar(36) primary key",
                    "is_muted int not null default 0" // 0 is false, 1 is true
            );

    protected HikariDataSource source;
    
    public SqlFactory(final ChatterBoxPlugin plugin, final String impl) {
        super(plugin, impl);
    }

    public abstract String url();

    @Override
    public void init() {
        CompletableFuture.runAsync(() -> {
            try (final Connection connection = getConnection()) {
                if (connection == null) {
                    return;
                }

                connection.setAutoCommit(false);

                try (final Statement statement = connection.createStatement()) {
                    statement.setQueryTimeout(queryTimeout());

                    statement.addBatch(this.create_servers_table);
                    statement.addBatch(this.create_users_table);

                    statement.executeBatch();
                } catch (final SQLException exception) {
                    connection.rollback();
                } finally {
                    connection.setAutoCommit(true);
                }
            } catch (final SQLException exception) {
                this.fusion.log(true, Level.error, "<red>An error has occurred with the reason <gold>%s</gold> while initializing the tables!", exception.getMessage());
            }
        }).orTimeout(timeout(), TimeUnit.SECONDS);
    }

    @Override
    public void stop() {
        try {
            final Connection connection = getConnection();

            if (connection != null) {
                connection.close();
            }
        } catch (SQLException exception) {
            this.fusion.log(true, Level.error, "<red>An error has occurred with the reason <gold>%s</gold> while closing the connection!", exception.getMessage());
        }
    }

    @Override
    public void save() {

    }

    @Override
    public void populate(final AbstractSenderAdapter user) {
        final UUID uuid = user.getUniqueId();

        CompletableFuture.runAsync(() -> {
            try (final Connection connection = this.source.getConnection(); final PreparedStatement statement =
                    connection.prepareStatement("select creation_date, timezone from chatterbox_players where uuid=?")) {

                statement.setString(1, uuid.toString());

                final ResultSet resultSet = statement.executeQuery();

                while (resultSet.next()) {
                    user.setTimezone(resultSet.getString("timezone"));

                    user.setCreationDate(resultSet.getLong("creation_date"));
                }
            } catch (final SQLException exception) {
                exception.printStackTrace();
            }
        }).orTimeout(timeout(), TimeUnit.SECONDS);
    }

    @Override
    public void addUser(final AbstractSenderAdapter user) {
        final UUID uuid = user.getUniqueId();

        CompletableFuture.runAsync(() -> {
            try (final Connection connection = this.source.getConnection(); final PreparedStatement statement =
                    connection.prepareStatement("insert into chatterbox_players(uuid, creation_date, timezone) values (?, ?, ?)")) {
                statement.setQueryTimeout(queryTimeout());

                statement.setString(1, uuid.toString());
                statement.setLong(2, Instant.now().getEpochSecond());

                statement.executeUpdate();
            } catch (final SQLException exception) {
                exception.printStackTrace();
            }
        }).orTimeout(timeout(), TimeUnit.SECONDS);
    }

    @Override
    public void removeUser(final AbstractSenderAdapter user) {
        final UUID uuid = user.getUniqueId();

        CompletableFuture.runAsync(() -> {
            try (final Connection connection = this.source.getConnection(); final PreparedStatement statement =
                    connection.prepareStatement("delete from chatterbox_players where uuid=?")) {
                statement.setQueryTimeout(queryTimeout());

                statement.setString(1, uuid.toString());

                statement.executeUpdate();
            } catch (final SQLException exception) {
                exception.printStackTrace();
            }
        }).orTimeout(timeout(), TimeUnit.SECONDS);
    }

    @Override
    public boolean hasUser(final AbstractSenderAdapter user) {
        final UUID uuid = user.getUniqueId();

        return CompletableFuture.supplyAsync(() -> {
            try (final Connection connection = this.source.getConnection(); final PreparedStatement statement =
                    connection.prepareStatement("select 1 from chatterbox_players where uuid=? limit 1")) {
                statement.setQueryTimeout(queryTimeout());

                statement.setString(1, uuid.toString());

                try (final ResultSet resultSet = statement.executeQuery()) {
                    return resultSet.next();
                }
            } catch (final SQLException exception) {
                exception.printStackTrace();
            }

            return false;
        }).completeOnTimeout(false, timeout(), TimeUnit.SECONDS).join();
    }

    // server data
    @Override
    public void addServerData(final String serverName, final boolean isQuery) {
        getServerData(serverName, isQuery).ifPresentOrElse(adapter -> this.cacheManager.addServerAdapter(serverName, adapter), () -> {
            CompletableFuture.runAsync(() -> {
                try (final Connection connection = this.source.getConnection(); final PreparedStatement statement =
                        connection.prepareStatement("insert into chatterbox_servers(server_name, is_muted) values (?, ?)", Statement.RETURN_GENERATED_KEYS)) {
                    statement.setString(1, serverName);
                    statement.setInt(2, 0);

                    statement.executeUpdate();

                    try (final ResultSet resultSet = statement.executeQuery()) {
                        if (resultSet.next()) {
                            this.cacheManager.addServerAdapter(serverName, new ServerAdapter(serverName, resultSet.getInt(1))); // add to read only cache
                        }
                    }
                } catch (final SQLException exception) {
                    exception.printStackTrace();
                }
            });
        });
    }

    @Override
    public boolean isMuted(final String serverName, final int isMuted, final boolean isQuery) {
        final ResultKey resultKey = CompletableFuture.supplyAsync(() -> {
            try (final Connection connection = this.source.getConnection(); final PreparedStatement statement =
                    connection.prepareStatement("update chatterbox_servers set is_muted=? where server_name=?")) {
                statement.setInt(1, isMuted);
                statement.setString(2, serverName);

                statement.executeUpdate();

                return ResultKey.success;
            } catch (final SQLException exception) {
                exception.printStackTrace();

                return ResultKey.failure;
            }
        }).join();

        final ServerAdapter adapter = getServerData(serverName, isQuery).orElse(new ServerAdapter(serverName, 0));

        if (resultKey == ResultKey.success) {
            adapter.setMuted(isMuted);
        }

        return adapter.isMuted();
    }

    @Override
    public boolean isMuted(final String serverName, final boolean isQuery) {
        return getServerData(serverName, isQuery).map(ServerAdapter::isMuted).orElse(false);
    }

    @Override
    public Optional<ServerAdapter> getServerData(final String serverName, final boolean isQuery) {
        return Optional.of(this.cacheManager.getServerAdapter(serverName).orElseGet(() -> this.cacheManager.addServerAdapter(serverName, CompletableFuture.supplyAsync(() -> {
            ServerAdapter adapter = new ServerAdapter(serverName, 0);

            try (final Connection connection = this.source.getConnection(); final PreparedStatement statement =
                    connection.prepareStatement("select * from chatterbox_servers where server_name=? limit 1")) {
                statement.setQueryTimeout(queryTimeout());

                statement.setString(1, serverName);

                try (final ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        adapter.setMuted(resultSet.getInt("is_muted")); // update value.
                    }
                }
            } catch (final SQLException exception) {
                exception.printStackTrace();
            }

            return adapter; // return adapter.
        }).join())));
    }

    @Override
    public ServerAdapter getServerData(final boolean isQuery) {
        final String serverName = getServerName();

        return getServerData(serverName, isQuery).orElse(new ServerAdapter(serverName, 0));
    }

    @Override
    public boolean hasServerData(final String serverName, final boolean isQuery) {
        if (!isQuery && this.cacheManager.hasServerData(serverName)) { // do not query the database, the map persists the entire time the plugin is available as it's a small object to store.
            return true;
        }

        return CompletableFuture.supplyAsync(() -> { // query if above is false just in case.
            try (final Connection connection = this.source.getConnection(); final PreparedStatement statement =
                    connection.prepareStatement("select 1 from chatterbox_servers where server_name=? limit 1")) {
                statement.setQueryTimeout(queryTimeout());

                statement.setString(1, serverName);

                try (final ResultSet resultSet = statement.executeQuery()) {
                    return resultSet.next();
                }
            } catch (final SQLException exception) {
                exception.printStackTrace();
            }

            return false;
        }).completeOnTimeout(false, timeout(), TimeUnit.SECONDS).join();
    }

    @Override
    @NullUnmarked
    public Connection getConnection() throws SQLException {
        if (this.source.isClosed()) {
            throw new FusionException("Failed to get connection from pool. (Source returned closed)");
        }

        return this.source.getConnection();
    }

    @Override
    public boolean tableExists(@NonNull final String table) {
        try (final ResultSet resultSet = getConnection().getMetaData().getTables(
                null,
                null,
                table,
                null
        )) {
            return resultSet.next();
        } catch (SQLException exception) {
            this.fusion.log(true, Level.error, "<red>An error has occurred with the reason <gold>%s</gold> while checking if a table exists!", exception.getMessage());

            return false;
        }
    }
}