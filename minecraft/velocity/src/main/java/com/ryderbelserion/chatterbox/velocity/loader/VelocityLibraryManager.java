package com.ryderbelserion.chatterbox.velocity.loader;

import com.ryderbelserion.chatterbox.common.loader.LibraryManager;
import com.ryderbelserion.chatterbox.velocity.ChatterBox;
import com.ryderbelserion.masher.loader.enums.PlatformType;
import com.velocitypowered.api.plugin.PluginManager;
import com.velocitypowered.api.proxy.ProxyServer;

import java.nio.file.Path;

public class VelocityLibraryManager extends LibraryManager {

    private final PluginManager pluginManager;
    private final ProxyServer server;

    public VelocityLibraryManager(final Path path, final ChatterBox plugin) {
        super(path, plugin);

        this.server = plugin.getServer();
        this.pluginManager = this.server.getPluginManager();
    }

    @Override
    public void addClassPath(final Object plugin, final Path path) {
        this.pluginManager.addToClasspath(plugin, path);
    }

    @Override
    public PlatformType getType() {
        return PlatformType.velocity;
    }
}