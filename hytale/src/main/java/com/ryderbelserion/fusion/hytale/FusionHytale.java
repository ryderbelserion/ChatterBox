package com.ryderbelserion.fusion.hytale;

import com.hypixel.hytale.common.plugin.PluginIdentifier;
import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.plugin.PluginBase;
import com.hypixel.hytale.server.core.plugin.PluginManager;
import com.hypixel.hytale.server.core.receiver.IMessageReceiver;
import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.hytale.utils.ColorUtils;
import com.ryderbelserion.fusion.kyori.FusionKyori;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class FusionHytale extends FusionKyori<IMessageReceiver> {

    private final HytaleLogger logger;

    public FusionHytale(@NotNull final HytaleLogger logger, @NotNull final Path path) {
        super(path);

        this.logger = logger;
    }

    public Message asMessage(@NotNull final IMessageReceiver receiver, @NotNull final String message, @NotNull final Map<String, String> placeholders) {
        return ColorUtils.toHytale(asComponent(receiver, message, placeholders));
    }

    public Message asMessage(@NotNull final IMessageReceiver receiver, @NotNull final String message) {
        return asMessage(receiver, message, new HashMap<>());
    }

    @Override
    public @NonNull String papi(@Nullable final IMessageReceiver sender, @NotNull final String message) {
        return message;
    }

    @Override
    public void log(final boolean isVerbose, @NonNull final Level level, @NonNull final String message, @NonNull final Exception exception, @NonNull final Object @NonNull ... args) {
        if (!this.isVerbose()) return;

        final String format = message.formatted(args);

        switch (level) {
            case warn -> this.logger.atWarning().log(format, exception);
            case error -> this.logger.atSevere().log(format, exception);
            case info -> this.logger.atInfo().log(format, exception);
        }
    }

    @Override
    public void log(@NotNull final Level level, @NotNull final String message, @NotNull final Exception exception, @NotNull final Object @NonNull ... args) {
       log(isVerbose(), level, message, exception, args);
    }

    @Override
    public void log(final boolean isVerbose, @NonNull final Level level, @NonNull final String message, @NonNull final Object @NonNull ... args) {
        if (!isVerbose) return;

        final String format = message.formatted(args);

        switch (level) {
            case warn -> this.logger.atWarning().log(format);
            case error -> this.logger.atSevere().log(format);
            case info -> this.logger.atInfo().log(format);
        }
    }

    @Override
    public void log(@NotNull final Level level, @NotNull final String message, @NotNull final Object @NonNull ... args) {
        log(isVerbose(), level, message, args);
    }

    @Override
    public boolean isModReady(@NotNull final FusionKey key) {
        final PluginBase plugin = PluginManager.get().getPlugin(PluginIdentifier.fromString(key.getValue()));

        return plugin != null && plugin.isEnabled();
    }

    @Override
    public boolean isModReady(@NonNull final String key) { // not used for hytale
        return isModReady(FusionKey.key("", ""));
    }

    @Override
    public @NonNull final String getNamespace() {
        return "chatterbox";
    }
}