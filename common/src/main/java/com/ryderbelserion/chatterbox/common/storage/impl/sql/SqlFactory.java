package com.ryderbelserion.chatterbox.common.storage.impl.sql;

import com.ryderbelserion.chatterbox.common.ChatterBoxPlugin;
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
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public abstract class SqlFactory extends FlatFactory {

    protected final String create_users_table = "create table if not exists chatterbox_players(%s, %s, %s)"
            .formatted(
                    "uuid varchar(36) primary key",
                    "creation_date bigint not null",
                    "timezone varchar(36) not null"
            );

    protected final String create_servers_table = "create table if not exists chatterbox_servers(%s, %s)"
            .formatted(
                    "server_name varchar(36) primary key",
                    "is_muted int not null"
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
    public void addUser(final UUID player_uuid) {
        if (hasUser(player_uuid)) {
            return;
        }

        CompletableFuture.runAsync(() -> {
            try (final Connection connection = this.source.getConnection(); final PreparedStatement statement =
                    connection.prepareStatement("insert into vouchers_players(player_uuid) values (?)")) {
                statement.setQueryTimeout(queryTimeout());

                statement.setString(1, player_uuid.toString());

                statement.executeUpdate();
            } catch (final SQLException exception) {
                this.fusion.log(true, Level.error, "<red>An error has occurred with the reason for data type <green>%s</green>, <gold>%s</gold> while inserting a user using the <gold>uuid %s</gold>!",
                        this.impl, exception.getMessage(), player_uuid);
            }
        }).orTimeout(timeout(), TimeUnit.SECONDS);
    }

    @Override
    public void removeUser(final UUID player_uuid) {
        if (!hasUser(player_uuid)) {
            return;
        }

        CompletableFuture.runAsync(() -> {
            try (final Connection connection = this.source.getConnection(); final PreparedStatement statement =
                    connection.prepareStatement("delete from vouchers_players where player_uuid=?")) {
                statement.setQueryTimeout(queryTimeout());

                statement.setString(1, player_uuid.toString());

                statement.executeUpdate();
            } catch (final SQLException exception) {
                this.fusion.log(true, Level.error, "<red>An error has occurred with the reason for data type <green>%s</green>, <gold>%s</gold> while deleting a user using the <gold>uuid %s</gold>!",
                        this.impl, exception.getMessage(), player_uuid);
            }
        }).orTimeout(timeout(), TimeUnit.SECONDS);
    }

    @Override
    public boolean hasUser(final UUID player_uuid) {
        return CompletableFuture.supplyAsync(() -> {
            try (final Connection connection = this.source.getConnection(); final PreparedStatement statement =
                    connection.prepareStatement("select 1 from vouchers_players where player_uuid=? limit 1")) {
                statement.setQueryTimeout(queryTimeout());

                statement.setString(1, player_uuid.toString());

                try (final ResultSet resultSet = statement.executeQuery()) {
                    return resultSet.next();
                }
            } catch (final SQLException exception) {
                this.fusion.log(true, Level.error, "<red>An error has occurred with the reason for data type <green>%s</green>, <gold>%s</gold> while checking if <gold>%s</gold> exists!",
                        this.impl, exception.getMessage(), player_uuid);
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