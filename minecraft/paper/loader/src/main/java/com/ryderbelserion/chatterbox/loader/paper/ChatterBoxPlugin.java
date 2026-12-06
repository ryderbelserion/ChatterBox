package com.ryderbelserion.chatterbox.loader.paper;

import com.ryderbelserion.masher.loader.MasherBootstrap;
import com.ryderbelserion.masher.loader.objects.reflection.CustomClassLoader;
import org.bukkit.plugin.java.JavaPlugin;

public class ChatterBoxPlugin extends JavaPlugin {

    private static final String BOOTSTRAP_CLASS = "com.ryderbelserion.chatterbox.paper.ChatterBox";
    private static final String JAR_NAME = "chatterbox-paper.jarinjar";

    private final MasherBootstrap bootstrap;

    @SuppressWarnings("resource")
    public ChatterBoxPlugin() {
        final CustomClassLoader classLoader = new CustomClassLoader(getClass().getClassLoader(), JAR_NAME);

        this.bootstrap = classLoader.instantiatePlugin(BOOTSTRAP_CLASS, JavaPlugin.class, this);
    }

    @Override
    public void onLoad() {
        this.bootstrap.onLoad();
    }

    @Override
    public void onEnable() {
        this.bootstrap.onEnable();
    }

    @Override
    public void onDisable() {
        this.bootstrap.onDisable();
    }
}