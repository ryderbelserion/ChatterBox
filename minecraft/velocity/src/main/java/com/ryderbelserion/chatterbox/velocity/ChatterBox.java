package com.ryderbelserion.chatterbox.velocity;

import com.google.inject.Inject;
import com.ryderbelserion.chatterbox.velocity.api.ChatterBoxVelocity;
import com.ryderbelserion.chatterbox.velocity.listeners.TrafficListener;
import com.ryderbelserion.chatterbox.velocity.loader.VelocityLibraryManager;
import com.ryderbelserion.fusion.velocity.FusionVelocity;
import com.velocitypowered.api.event.EventManager;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.PluginDescription;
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

    private final PluginDescription description;
    private final Metrics.Factory factory;
    private final ComponentLogger logger;
    private final FusionVelocity fusion;
    private final ProxyServer server;

    @Inject
    public ChatterBox(@NonNull final ProxyServer server, final Metrics.@NonNull Factory factory, @NonNull final ComponentLogger logger, @NonNull final PluginDescription description, @DataDirectory final Path directory) {
        instance = this;

        this.description = description;
        this.factory = factory;
        this.server = server;
        this.logger = logger;

        this.fusion = new FusionVelocity(this.logger, "chatterbox", directory);
        this.fusion.init();
    }

    private VelocityLibraryManager libraryManager;
    private ChatterBoxVelocity platform;

    @Subscribe
    public void onProxyInitialization(ProxyInitializeEvent event) {
        this.libraryManager = new VelocityLibraryManager(this.fusion.getDataPath(), this);
        this.libraryManager.init();

        this.platform = new ChatterBoxVelocity(this.fusion, this);
        this.platform.init();

        final EventManager eventManager = this.server.getEventManager();

        eventManager.register(this, new TrafficListener());
    }

    @Subscribe
    public void onProxyShutDown(ProxyShutdownEvent event) {
        if (this.platform != null) {
            this.platform.shutdown();
        }
    }

    public @NonNull final PluginDescription getDescription() {
        return this.description;
    }

    public @NonNull final ChatterBoxVelocity getPlatform() {
        return this.platform;
    }

    public final Metrics.@NonNull Factory getFactory() {
        return this.factory;
    }

    public @NonNull final FusionVelocity getFusion() {
        return this.fusion;
    }

    public @NonNull final ProxyServer getServer() {
        return this.server;
    }

    public static ChatterBox getInstance() {
        return instance;
    }
}