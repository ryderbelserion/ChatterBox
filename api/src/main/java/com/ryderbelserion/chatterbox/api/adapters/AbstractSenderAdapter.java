package com.ryderbelserion.chatterbox.api.adapters;

import com.ryderbelserion.chatterbox.api.ChatterBox;
import com.ryderbelserion.chatterbox.ChatterBoxProvider;
import com.ryderbelserion.chatterbox.api.configs.ConfigManager;
import com.ryderbelserion.chatterbox.api.enums.user.UserState;
import com.ryderbelserion.chatterbox.api.storage.AbstractStorageHolder;
import com.ryderbelserion.fusion.api.FusionProvider;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.config.properties.PropertyManager;
import com.ryderbelserion.fusion.core.api.registry.message.MessageRegistry;
import com.ryderbelserion.fusion.kyori.FusionKyori;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public abstract class AbstractSenderAdapter<C, S, F extends FusionKyori<S>> {

    protected final FusionKyori<S> fusion = (FusionKyori<S>) FusionProvider.api();

    protected final MessageRegistry registry = this.fusion.getMessageRegistry();

    protected final ChatterBox<C, S, AbstractSenderAdapter<C, S, F>, F> instance = ChatterBoxProvider.getInstance();

    protected final ConfigManager configManager = this.instance.getConfigManager();

    protected final PropertyManager config = this.configManager.getConfig();

    protected final AbstractStorageHolder holder = this.instance.getStorageHolder();

    protected final List<UserState> states = new ArrayList<>();

    protected final S sender;

    public AbstractSenderAdapter(@NonNull final S sender) {
        this.sender = sender;
    }

    public abstract UUID getUniqueId();

    public abstract String getName();

    public abstract void sendActionBar(@NonNull final FusionKey id, @NonNull final Map<String, String> placeholders);

    public abstract void sendMessage(@NonNull final FusionKey id, @NonNull final Map<String, String> placeholders);

    public abstract C getComponent(@NonNull final FusionKey id, @NonNull final Map<String, String> placeholders);

    public abstract String getMessage(@NonNull final FusionKey id, @NonNull final Map<String, String> placeholders);

    public String getMessage(@NonNull final FusionKey id) {
        return getMessage(id, Map.of());
    }

    public C getComponent(@NonNull final FusionKey id) {
        return getComponent(id, new HashMap<>());
    }

    public void sendActionBar(@NonNull final FusionKey id) {
        sendActionBar(id, new HashMap<>());
    }

    public void sendMessage(@NonNull final FusionKey id) {
        sendMessage(id, new HashMap<>());
    }

    public void addUserState(@NonNull final UserState state) {
        this.states.add(state);
    }

    public void removeUserState(@NonNull final UserState state) {
        this.states.remove(state);
    }

    public boolean hasUserState(@NonNull final UserState state) {
        return this.states.contains(state);
    }

    public AbstractSenderAdapter<C, S, F> init() {
        final UUID uuid = this.getUniqueId();

        if (this.holder.hasUser(uuid)) {
            return this;
        }

        this.holder.addUser(uuid);

        return this;
    }

    public abstract <T> T getSender();

    public abstract boolean isConsole();

    public abstract FusionKey getLocaleKey();

    @ApiStatus.Internal
    public abstract void setLocale(final String locale);

    public String getLocale() {
        return getLocaleKey().asString();
    }
}