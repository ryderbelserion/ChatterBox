package com.ryderbelserion.chatterbox.paper.api.registry.adapters;

import com.ryderbelserion.chatterbox.api.ChatterBox;
import com.ryderbelserion.chatterbox.api.adapters.AbstractSenderAdapter;
import com.ryderbelserion.chatterbox.api.configs.types.keys.RootKeys;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.paper.FusionPaper;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.Component;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import static com.ryderbelserion.chatterbox.api.ChatterBox.CONSOLE_NAME;
import static com.ryderbelserion.chatterbox.api.ChatterBox.CONSOLE_UUID;

public class PaperUserAdapter extends AbstractSenderAdapter<Component, Audience, FusionPaper> {

    private final String name;
    private final UUID uuid;

    public PaperUserAdapter(@NonNull final Audience sender) {
        super(sender);

        if (sender instanceof Player index) {
            setLocale(index.locale().toString());

            this.uuid = index.getUniqueId();
            this.name = index.getName();

            return;
        }

        this.uuid = CONSOLE_UUID;
        this.name = CONSOLE_NAME;

        setLocale("en-US.yml");
    }

    private FusionKey locale;

    @Override
    public void sendActionBar(@NonNull final FusionKey id, @NonNull final Map<String, String> placeholders) {
        final Component component = getComponent(id, placeholders);

        if (component.equals(Component.empty())) {
            return;
        }

        if (isConsole()) {
            this.sender.sendMessage(component);

            return;
        }

        this.sender.sendActionBar(component);
    }

    @Override
    public PaperUserAdapter init() {
        return (PaperUserAdapter) super.init();
    }

    @Override
    public void sendMessage(@NonNull final FusionKey id, @NonNull final Map<String, String> placeholders) {
        final Component component = getComponent(id, placeholders);

        if (component.equals(Component.empty())) {
            return;
        }

        this.sender.sendMessage(component);
    }

    @Override
    public Component getComponent(@NonNull final FusionKey id, @NonNull final Map<String, String> placeholders) {
        final List<String> values = new ArrayList<>();

        this.registry.getMessage(id).ifPresent(value -> values.add(value.getValue()));

        if (values.isEmpty()) {
            return Component.empty();
        }

        final String value = values.getFirst();

        if (value.isEmpty()) {
            return Component.empty();
        }

        final Map<String, String> map = new HashMap<>(placeholders);

        final String prefix = this.config.getProperty(RootKeys.command_prefix);

        if (!prefix.isEmpty()) {
            map.putIfAbsent("{prefix}", prefix);
            map.putIfAbsent("%prefix%", prefix);
            map.putIfAbsent("%Prefix%", prefix);
        }

        return this.fusion.asComponent(this.sender, value, map);
    }

    @Override
    public String getMessage(@NonNull final FusionKey id, @NonNull final Map<String, String> placeholders) {
        final List<String> values = new ArrayList<>();

        this.registry.getMessage(id).ifPresent(value -> values.add(value.getValue()));

        if (values.isEmpty()) {
            return "";
        }

        final String value = values.getFirst();

        if (value.isEmpty()) {
            return "";
        }

        final Map<String, String> map = new HashMap<>(placeholders);

        final String prefix = this.config.getProperty(RootKeys.command_prefix);

        if (!prefix.isEmpty()) {
            map.putIfAbsent("{prefix}", prefix);
            map.putIfAbsent("%prefix%", prefix);
            map.putIfAbsent("%Prefix%", prefix);
        }

        return this.fusion.replacePlaceholders(this.fusion.papi(this.sender, value), map);
    }

    @Override
    public <T> T getSender() {
        return (T) this.sender;
    }

    @Override
    public FusionKey getLocaleKey() {
        return this.locale;
    }

    @Override
    public void setLocale(@NonNull final String locale) {
        final String[] splitter = locale.contains("-") ? locale.split("-") : locale.split("_");

        final String language = splitter[0];
        final String country = splitter[1];

        final String value = "%s_%s.yml".formatted(language, country).toLowerCase();

        if (!value.equalsIgnoreCase("en_us.yml")) {
            this.locale = FusionKey.key(ChatterBox.namespace, value);
        }
    }

    @Override
    public boolean isConsole() {
        return this.sender instanceof ConsoleCommandSender;
    }

    @Override
    public UUID getUniqueId() {
        return this.uuid;
    }

    @Override
    public String getName() {
        return this.name;
    }
}