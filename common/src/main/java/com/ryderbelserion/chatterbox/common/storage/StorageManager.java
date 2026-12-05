package com.ryderbelserion.chatterbox.common.storage;

import com.ryderbelserion.chatterbox.common.ChatterBoxPlugin;
import com.ryderbelserion.chatterbox.api.configs.ConfigManager;
import com.ryderbelserion.chatterbox.api.configs.types.keys.DatabaseKeys;
import com.ryderbelserion.chatterbox.common.storage.holder.StorageHolder;
import com.ryderbelserion.chatterbox.common.storage.impl.file.SqliteFactory;
import com.ryderbelserion.chatterbox.common.storage.impl.sql.types.MariadbFactory;
import com.ryderbelserion.chatterbox.common.storage.impl.sql.types.PostgresFactory;
import com.ryderbelserion.fusion.paper.config.properties.PropertyManager;
import java.util.HashMap;
import java.util.Map;

public class StorageManager {

    private final ConfigManager configManager;
    private final ChatterBoxPlugin plugin;

    public StorageManager(final ChatterBoxPlugin plugin) {
        this.configManager = plugin.getConfigManager();
        this.plugin = plugin;
    }

    public StorageHolder init() {
        final PropertyManager config = this.configManager.getConfig();

        final Map<String, Object> values = new HashMap<>();

        for (final String line : config.getProperty(DatabaseKeys.properties)) {
            if (!line.contains(":")) {
                continue;
            }

            final String[] splitter = line.split(":");

            final String key = splitter[0];
            final Object value = splitter[1];

            values.putIfAbsent(key, value);
        }

        final StorageCredentials credentials = new StorageCredentials(
                config.getProperty(DatabaseKeys.database_name),
                config.getProperty(DatabaseKeys.database_username),
                config.getProperty(DatabaseKeys.database_password),
                config.getProperty(DatabaseKeys.database_address),
                config.getProperty(DatabaseKeys.connection_timeout),
                config.getProperty(DatabaseKeys.maximum_lifetime),
                config.getProperty(DatabaseKeys.maximum_pool_size),
                config.getProperty(DatabaseKeys.connection_heartbeat),
                config.getProperty(DatabaseKeys.minimum_pool_size),
                config.getProperty(DatabaseKeys.database_port),
                values
        );

        final String storageType = config.getProperty(DatabaseKeys.storage_type);

        return switch (storageType.toLowerCase()) {
            case "sqlite" -> new StorageHolder(new SqliteFactory(this.plugin)).init();
            case "mariadb" -> new StorageHolder(new MariadbFactory(credentials, this.plugin)).init();
            case "postgres" -> new StorageHolder(new PostgresFactory(credentials, this.plugin)).init();
            default -> throw new IllegalStateException("Unexpected storage type value: " + storageType);
        };
    }
}