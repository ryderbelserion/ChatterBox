package com.ryderbelserion.chatterbox.common.enums;

import com.ryderbelserion.chatterbox.common.ChatterBoxPlugin;
import com.ryderbelserion.chatterbox.api.ChatterBoxProvider;
import com.ryderbelserion.fusion.api.exceptions.FusionException;
import com.ryderbelserion.fusion.files.FileManager;
import com.ryderbelserion.fusion.files.types.YamlCustomFile;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.configurate.CommentedConfigurationNode;
import java.nio.file.Path;
import java.util.Optional;

public enum FileKeys {

    discord("config.yml", "discord"),
    alerts("alerts.yml", "discord"),

    server("server.yml"),
    config("config.yml"),
    //traffic("traffic.yml"),
    chat("chat.yml");

    private final ChatterBoxPlugin plugin = (ChatterBoxPlugin) ChatterBoxProvider.getInstance();

    private final FileManager fileManager = this.plugin.getFileManager();
    private final Path path = this.plugin.getDataPath();

    private final Path location; // the file location
    private final Path folder;

    FileKeys(@NotNull final String fileName, @NotNull final String folder) {
        this.folder = this.path.resolve(folder);
        this.location = this.folder.resolve(fileName);
    }

    FileKeys(@NotNull final String name) {
        this.location = this.path.resolve(name);
        this.folder = this.path;
    }

    public @NotNull final CommentedConfigurationNode getYamlConfig() {
        return getYamlCustomFile().getConfig();
    }

    public @NotNull final YamlCustomFile getYamlCustomFile() {
        @NotNull final Optional<YamlCustomFile> customFile = this.fileManager.getYamlFile(this.location);

        if (customFile.isEmpty()) {
            throw new FusionException("Could not find custom file for " + this.location);
        }

        return customFile.get();
    }

    public @NotNull final Path getPath() {
        return this.location;
    }
}