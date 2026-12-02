package com.ryderbelserion.chatterbox.paper.api.registry.adapters;

import com.ryderbelserion.chatterbox.api.adapters.AbstractSenderAdapter;
import com.ryderbelserion.chatterbox.api.configs.types.keys.RootKeys;
import com.ryderbelserion.chatterbox.api.constants.Support;
import com.ryderbelserion.chatterbox.common.adapters.GroupAdapter;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.kyori.api.mods.objects.Mod;
import com.ryderbelserion.fusion.paper.FusionPaper;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.text.Component;
import org.bukkit.command.ConsoleCommandSender;
import org.jspecify.annotations.NonNull;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import static com.ryderbelserion.chatterbox.api.ChatterBox.CONSOLE_NAME;
import static com.ryderbelserion.chatterbox.api.ChatterBox.CONSOLE_UUID;

public class PaperUserAdapter extends AbstractSenderAdapter<Component, Audience, FusionPaper> {

    public PaperUserAdapter(@NonNull final Audience sender) {
        super(sender);

        this.uuid = sender.get(Identity.UUID).orElse(CONSOLE_UUID);
        this.name = sender.get(Identity.NAME).orElse(CONSOLE_NAME);

        setLocale(sender.get(Identity.LOCALE).orElse(Locale.US).toString());
    }

    @Override
    public PaperUserAdapter init() {
        return (PaperUserAdapter) super.init();
    }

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

        this.registry.getMessageByLocale(this.locale, id).ifPresent(value -> values.add(value.getValue()));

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

        this.registry.getMessageByLocale(this.locale, id).ifPresent(value -> values.add(value.getValue()));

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
    public void setCreationDate(final long date) {
        this.creationDate = Instant.ofEpochSecond(date).atZone(getTimezone()).toLocalDateTime()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm a"));
    }

    @Override
    public @NonNull final String getCreationDate() {
        return this.creationDate;
    }

    @Override
    public void setTimezone(@NonNull final String timezone) {
        this.timezone = timezone;
    }

    @Override
    public @NonNull final ZoneId getTimezone() {
        return this.timezone == null || this.timezone.isBlank() || this.timezone.equalsIgnoreCase("N/A") ? ZoneId.systemDefault() : ZoneId.of(this.timezone);
    }

    @Override
    public GroupAdapter getGroupAdapter() {
        final Mod mod = this.modRegistry.getMod(Support.luckperms_minecraft);

        if (!mod.isEnabled()) {
            return new GroupAdapter();
        }

        return new GroupAdapter(getUniqueId());
    }

    @Override
    public <T> T getSender() {
        return (T) this.sender;
    }

    @Override
    public boolean isConsole() {
        return this.sender instanceof ConsoleCommandSender;
    }
}