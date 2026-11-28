package com.ryderbelserion.chatterbox.api;

import com.ryderbelserion.chatterbox.api.adapters.AbstractSenderAdapter;
import com.ryderbelserion.chatterbox.api.adapters.AbstractServerAdapter;
import com.ryderbelserion.chatterbox.api.configs.ConfigManager;
import com.ryderbelserion.chatterbox.api.enums.server.ServerPlatform;
import com.ryderbelserion.chatterbox.api.registry.AbstractUserRegistry;
import com.ryderbelserion.chatterbox.api.storage.AbstractStorageHolder;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.kyori.FusionKyori;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;
import java.nio.file.Path;
import java.util.Map;
import java.util.UUID;

@NullMarked
public abstract class ChatterBox<C, S, A extends AbstractSenderAdapter<C, S, F>, F extends FusionKyori<S>> {

    public static final UUID CONSOLE_UUID = new UUID(0, 0);
    public static final String CONSOLE_NAME = "Console";

    public static final String namespace = "chatterbox";
    public static final FusionKey default_locale = FusionKey.key(namespace, "default");

    protected final Path path;

    public ChatterBox(final Path path) {
        this.path = path;
    }

    public void broadcast(final S sender, final String message, final Map<String, String> placeholders) {

    }

    public void broadcast(final String message, final Map<String, String> placeholders) {

    }

    public void broadcast(final C message) {

    }

    public abstract AbstractUserRegistry<C, S, A, F> getUserRegistry();

    public abstract AbstractStorageHolder getStorageHolder();

    public abstract ConfigManager getConfigManager();

    public abstract A getSenderAdapter(final UUID uuid);

    public abstract A getConsoleAdapter();

    public abstract AbstractServerAdapter getServerAdapter();

    public abstract boolean hasPermission(final String permission, final S sender);

    @ApiStatus.Internal
    public abstract F getFusion();

    public abstract ServerPlatform getPlatform();

    public abstract void loadMessages();

    public abstract void init();

    public abstract void reload();

    public abstract void post();

    public abstract void shutdown();

    public abstract int queryTime();

    public abstract String getServerName();

    @ApiStatus.Internal
    public abstract int timeout();

    public Path getDataPath() {
        return this.path;
    }
}