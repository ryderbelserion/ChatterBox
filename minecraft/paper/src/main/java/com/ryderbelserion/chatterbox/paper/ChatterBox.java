package com.ryderbelserion.chatterbox.paper;

import com.ryderbelserion.chatterbox.paper.api.ChatterBoxPaper;
import com.ryderbelserion.chatterbox.paper.listeners.TrafficListener;
import com.ryderbelserion.chatterbox.paper.listeners.chat.ChatListener;
import com.ryderbelserion.chatterbox.paper.listeners.staff.StaffListener;
import com.ryderbelserion.chatterbox.paper.loader.PaperLibraryManager;
import com.ryderbelserion.fusion.paper.FusionPaper;
import com.ryderbelserion.masher.loader.MasherBootstrap;
import org.bukkit.Server;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;
import java.util.List;

public class ChatterBox implements MasherBootstrap {

    private static ChatterBox instance;

    private final JavaPlugin plugin;
    private final Server server;

    private PaperLibraryManager libraryManager;
    private ChatterBoxPaper platform;
    private FusionPaper fusion;

    public ChatterBox(final JavaPlugin plugin) {
        this.plugin = plugin;
        this.server = this.plugin.getServer();
    }

    @Override
    public void onLoad() {
        this.libraryManager = new PaperLibraryManager(this.plugin.getDataPath(), this);
        this.libraryManager.init();
    }

    @Override
    public void onEnable() {
        instance = this;

        this.fusion = new FusionPaper(this.plugin);
        this.fusion.init();

        this.platform = new ChatterBoxPaper(this, this.fusion);
        this.platform.init();

        final PluginManager pluginManager = getServer().getPluginManager();

        List.of(
                new TrafficListener(),

                new StaffListener(),

                new ChatListener()
        ).forEach(event -> pluginManager.registerEvents(event, this.plugin));
    }

    @Override
    public void onDisable() {
        if (this.platform != null) {
            this.platform.shutdown();
        }

        final Server server = getServer();

        server.getGlobalRegionScheduler().cancelTasks(this.plugin);
        server.getAsyncScheduler().cancelTasks(this.plugin);
    }

    @Override
    public JavaPlugin getLoader() {
        return this.plugin;
    }

    public @NonNull final ChatterBoxPaper getPlatform() {
        return this.platform;
    }

    public @NonNull final FusionPaper getFusion() {
        return this.fusion;
    }

    @ApiStatus.Internal
    public static ChatterBox getInstance() {
        return instance;
    }

    public @NonNull final Server getServer() {
        return this.server;
    }
}