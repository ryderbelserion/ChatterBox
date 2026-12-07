package com.ryderbelserion.chatterbox.velocity;

import com.google.inject.Inject;
import com.ryderbelserion.chatterbox.velocity.api.ChatterBoxVelocity;
import com.ryderbelserion.chatterbox.velocity.loader.VelocityLibraryManager;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.ProxyServer;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import org.bstats.velocity.Metrics;
import org.jspecify.annotations.NonNull;
import java.nio.file.Path;

@Plugin(id = "chatterbox", name = "ChatterBox", version = "1.0.0",
        url = "https://github.com/ChatterBox", description = "Spice up your chat!", authors = {"ryderbelserion"})
public class ChatterBox {

    private static ChatterBox instance;

    private final Metrics.Factory factory;
    private final ComponentLogger logger;
    private final ProxyServer server;
    private final Path path;

    @Inject
    public ChatterBox(@NonNull final ProxyServer server, final Metrics.@NonNull Factory factory, @NonNull final ComponentLogger logger, @DataDirectory final Path directory) {
        instance = this;

        this.factory = factory;
        this.path = directory;
        this.server = server;
        this.logger = logger;
    }

    private VelocityLibraryManager libraryManager;
    private ChatterBoxVelocity platform;

    @Subscribe(priority = 1)
    public void onProxyInitialization(ProxyInitializeEvent event) {
        this.libraryManager = new VelocityLibraryManager(this.path, this);
        this.libraryManager.init();

        this.logger.warn("Value: {}", FusionKey.key("alpha", "beans"));

        this.platform = new ChatterBoxVelocity(this);
        this.platform.init();
    }

    @Subscribe
    public void onProxyShutDown(ProxyShutdownEvent event) {
        this.platform.shutdown();
    }

    public static ChatterBox getInstance() {
        return instance;
    }

    public ChatterBoxVelocity getPlatform() {
        return this.platform;
    }

    public Metrics.Factory getFactory() {
        return this.factory;
    }

    public ComponentLogger getLogger() {
        return this.logger;
    }

    public ProxyServer getServer() {
        return this.server;
    }

    public Path getPath() {
        return this.path;
    }
}