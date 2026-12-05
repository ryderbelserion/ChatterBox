package com.ryderbelserion.chatterbox.api.enums.messages;

import com.ryderbelserion.chatterbox.api.ChatterBox;
import com.ryderbelserion.chatterbox.ChatterBoxProvider;
import com.ryderbelserion.chatterbox.api.configs.ConfigManager;
import com.ryderbelserion.chatterbox.api.configs.types.keys.RootKeys;
import com.ryderbelserion.chatterbox.api.enums.server.ServerPlatform;
import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.core.api.registry.message.MessageRegistry;
import com.ryderbelserion.fusion.core.api.registry.message.adapter.YamlMessageAdapter;
import com.ryderbelserion.fusion.core.utils.StringUtils;
import com.ryderbelserion.fusion.files.types.YamlCustomFile;
import com.ryderbelserion.fusion.kyori.FusionKyori;
import com.ryderbelserion.fusion.paper.config.properties.PropertyManager;
import com.ryderbelserion.fusion.paper.config.properties.objects.enums.PropertyType;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.identity.Identity;
import org.jspecify.annotations.NullMarked;
import org.spongepowered.configurate.CommentedConfigurationNode;
import org.spongepowered.configurate.serialize.SerializationException;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import static com.ryderbelserion.chatterbox.api.ChatterBox.namespace;

@NullMarked
public enum Message {

    reload_plugin("command.reload.plugin", "{prefix}<yellow>You have reloaded the plugin!",
            "messages", "reload-plugin"),
    no_permission("player.no.permission", "{prefix}<red>You do not have permission to use that command!",
            "messages", "player", "no-permission"),

    must_be_player("player.requirements.must.be.player", "{prefix}<red>You must be a player to use this command.",
            "messages", "player", "requirements", "must-be-player"),
    must_be_console_sender("player.requirements.must.be.console.sender", "{prefix}<red>You must be using console to use this command.",
            "messages", "player", "requirements", "must-be-console-sender"),

    target_not_online("player.target.not.online", "{prefix}<red>{player} <gray>is not online.",
            "messages", "player", "target-not-online"),
    target_same_player("player.target.same.player", "{prefix}<red>You cannot use this command on yourself.",
            "messages", "player", "target-same-player"),

    sender_format("message.sender.format", "<bold><red>(!)</red> <white>[</white><yellow>You</yellow></bold> <light_purple>-></light_purple> <yellow>{player}</yellow><bold><white>]</white></bold> <green>{message}",
            "messages", "msg", "sender-format"),
    receiver_format("message.receiver.format", "<bold><red>(!)</red> <white>[</white></bold><yellow>{player} <light_purple>-></light_purple> You</yellow><bold><white>]</white></bold> <green>{message}",
            "messages", "msg", "receiver-format"),

    cannot_msg_yourself("messaage.cannot.message.yourself", "{prefix}<red>You cannot message yourself!",
            "messages", "msg", "cannot-message-yourself"),
    msg_cannot_be_blank("message.cannot.be.blank", "{prefix}<red>You cannot send a blank message!",
            "messages", "msg", "cannot-be-blank"),

    broadcast_format("broadcast.format", " <red>[<dark_red>Alert</dark_red>]</red> {message}",
            "messages", "broadcast", "format"),

    staff_chat_enabled("staff.chat.enabled", "{prefix}<green>You have enabled Staff Chat!",
            "messages", "staff", "chat_enabled"),
    staff_chat_disabled("staff.chat.disabled", "{prefix}<red>You have disabled Staff Chat!",
            "messages", "staff", "chat_disabled"),
    staff_chat_format("staff.chat.format", "<yellow>[<green>StaffChat</green>]</yellow> <green>{player}</green> <gray>></gray> <blue>{message}</blue>",
            "messages", "staff", "chat_format"),
    staff_chat_cannot_enable("staff.chat.cannot.enable", "{prefix}<red>You cannot enable Staff Chat!",
            "messages", "staff", "chat_cannot_enable"),

    server_name_blank("hub.server.name.blank", "", "{prefix}<red>Server name cannot be blank!",
            List.of(ServerPlatform.VELOCITY), "messages", "hub", "server-name-blank"),
    server_doesnt_exist("hub.server.doesnt.exist", "", "{prefix}<red>Server does not exist in velocity.toml, or is not registered/online.",
            List.of(ServerPlatform.VELOCITY), "messages", "hub", "server-doesnt-exist"),
    server_transfer_success("hub.server.transfer.successful", "", "{prefix}<green>Successfully forwarded you to {server}.",
            List.of(ServerPlatform.VELOCITY), "messages", "hub", "server-transfer-successful"),
    server_transfer_failed("hub.server.transfer.failed", "", "{prefix}<red>Failed to forward you to {server}.",
            List.of(ServerPlatform.VELOCITY), "messages", "hub", "server-transfer-failed"),
    server_already_there("hub.server.already.there", "", "{prefix}<red>You are already on that server.",
            List.of(ServerPlatform.VELOCITY), "messages", "hub", "server-already-there"),

    server_cannot_be_blank("server.cannot.be.blank", "", "{prefix}<red>Server Name cannot be blank!", "messages", "server", "cannot-be-blank"),
    cannot_find_server("server.cannot.find.server", "", "{prefix}<red>Cannot find the server named <gold>{server}</gold>. Does the server name in velocity.toml match the config.yml server-name on your backends?",
            List.of(ServerPlatform.VELOCITY), "messages", "server", "cannot-find-server"),

    inventory_not_empty("player.inventory.not.empty", "", "{prefix}<red>Inventory is not empty, Please clear up some room.",
            List.of(ServerPlatform.MINECRAFT, ServerPlatform.HYTALE), "messages", "player", "inventory-not-empty"),

    server_muted_broadcast("mute.chat.server.muted.broadcast", "Available Placeholders: {player}, {server}", "{prefix}{player} <red>has muted the chat, You cannot speak!",
            List.of(ServerPlatform.MINECRAFT, ServerPlatform.HYTALE), "messages", "mute", "chat", "server-muted-broadcast"),
    server_unmuted_broadcast("mute.chat.server.unmuted.broadcast", "Available Placeholders: {player}, {server}", "{prefix}{player} <red>has unmuted the chat, You can now speak!",
            List.of(ServerPlatform.MINECRAFT, ServerPlatform.HYTALE), "messages", "mute", "chat", "server-unmuted-broadcast"),
    server_muted_sender("mute.chat.server.muted.sender", "Available Placeholders: {player}, {server}", "{prefix}<red>You have muted the server chat!",
            List.of(ServerPlatform.MINECRAFT, ServerPlatform.HYTALE), "messages", "mute", "chat", "server-muted-sender"),
    server_unmuted_sender("mute.chat.server.unmuted.sender", "Available Placeholders: {player}, {server}", "{prefix}<red>You have unmuted the server chat!",
            List.of(ServerPlatform.MINECRAFT, ServerPlatform.HYTALE), "messages", "mute", "chat", "server-unmuted-sender"),

    cannot_speak_while_muted("mute.chat.cannot.speak.while.muted", "Available Placeholders: {player}, {server}", "{prefix}<red>You cannot speak while the server chat is muted!",
            List.of(ServerPlatform.MINECRAFT, ServerPlatform.HYTALE), "messages", "mute", "chat", "cannot-speak-while-muted"),

    message_of_the_day("motd", List.of(), List.of(
            "<gray>------------------------------------",
            "",
            "<green>Welcome to the server <blue>{player}</blue>!",
            "",
            "<green>If you need any help, Please message online staff!",
            "",
            "<green>You can change this message in the messages.yml or the locale folder.",
            "<gray>------------------------------------"
    ), List.of(ServerPlatform.MINECRAFT, ServerPlatform.HYTALE), "messages", "motd");

    private final ChatterBox platform = ChatterBoxProvider.getInstance();

    private final FusionKyori<?> fusion = this.platform.getFusion();

    private final ConfigManager configManager = this.platform.getConfigManager();

    private final PropertyManager pluginConfig = this.configManager.getConfig();

    private final List<String> defaultComment;
    private final List<ServerPlatform> platforms;
    private final String defaultValue;
    private final PropertyType type;
    private final Object[] path;
    private final FusionKey id;

    Message(final String id, final List<String> defaultComment, final String defaultValue, final List<ServerPlatform> platforms, final Object... path) {
        this.defaultComment = defaultComment;
        this.defaultValue = defaultValue;
        this.id = FusionKey.key(namespace, id);
        this.type = PropertyType.STRING;
        this.platforms = platforms;
        this.path = path;
    }

    Message(final String id, final List<String> defaultComment, final List<String> defaultValue, final List<ServerPlatform> platforms, final Object... path) {
        this.defaultValue = StringUtils.toString(defaultValue);
        this.defaultComment = defaultComment;
        this.id = FusionKey.key(namespace, id);
        this.type = PropertyType.STRING_LIST;
        this.platforms = platforms;
        this.path = path;
    }

    Message(final String id, final String defaultComment, final String defaultValue, final Object... path) {
        this(id, List.of(defaultComment), defaultValue, List.of(), path);
    }

    Message(final String id, final String defaultComment, final List<String> defaultValue, final Object... path) {
        this(id, List.of(defaultComment), defaultValue, List.of(), path);
    }

    public void addVelocityKey(final MessageRegistry registry, final YamlCustomFile customFile, final FusionKey id) {
        if (!this.platforms.contains(ServerPlatform.VELOCITY)) return;

        addKey(registry, customFile, id);
    }

    public void addMinecraftKey(final MessageRegistry registry, final YamlCustomFile customFile, final FusionKey id) {
        if (this.platforms.contains(ServerPlatform.VELOCITY)) return;

        addKey(registry, customFile, id);
    }

    public void addKey(final MessageRegistry registry, final YamlCustomFile customFile, final FusionKey id) {
        final CommentedConfigurationNode configuration = customFile.getConfig();
        final YamlMessageAdapter adapter = new YamlMessageAdapter(configuration, this.defaultValue, this.path);

        if (!configuration.hasChild(this.path)) {
            final CommentedConfigurationNode section = configuration.node(this.path);

            switch (this.type) {
                case STRING_LIST -> {
                    try {
                        section.set(toList(this.defaultValue));

                        if (!this.defaultComment.isEmpty()) {
                            section.commentIfAbsent(StringUtils.toString(this.defaultComment));
                        }

                        customFile.save();
                    } catch (final SerializationException exception) {
                        this.fusion.log(true, Level.error, "<red>Failed to save the list %s to %s. (<gold>%s</gold>)", this.path, customFile.getName(), exception.getMessage() != null ? exception.getMessage() : "N/A");
                    }
                }

                case STRING -> {
                    try {
                        section.set(this.defaultValue);

                        if (!this.defaultComment.isEmpty()) {
                            section.commentIfAbsent(StringUtils.toString(this.defaultComment));
                        }

                        customFile.save();
                    } catch (final SerializationException exception) {
                        this.fusion.log(true, Level.error, "<red>Failed to save the string %s to %s (<gold>%s</gold>)", this.path, customFile.getName(), exception.getMessage() != null ? exception.getMessage() : "N/A");
                    }
                }
            }
        }

        registry.addKey(
                id,
                this.id,
                adapter
        );
    }

    public List<String> toList(final String value) {
        return value.lines().toList();
    }

    public void sendMessage(final Audience audience, final Map<String, String> placeholders) {
        final UUID uuid = audience.getOrDefault(Identity.UUID, ChatterBox.CONSOLE_UUID);

        switch (this.pluginConfig.getProperty(RootKeys.message_state)) {
            case send_message -> this.platform.getSenderAdapter(uuid).sendMessage(this.id, placeholders);
            case send_actionbar -> this.platform.getSenderAdapter(uuid).sendActionBar(this.id, placeholders);
        }
    }

    public void sendMessage(final Audience audience, final String placeholder, final String value) {
        sendMessage(audience, Map.of(placeholder, value));
    }

    public void sendMessage(final Audience audience) {
        sendMessage(audience, Map.of());
    }

    public void broadcast(final Audience audience, final Map<String, String> placeholders) {
        this.platform.broadcast(getComponent(audience, placeholders));
    }

    public String getMessage(final Audience audience, final Map<String, String> placeholders) {
        return this.platform.getSenderAdapter(audience.getOrDefault(Identity.UUID, ChatterBox.CONSOLE_UUID)).getMessage(this.id, placeholders);
    }

    public String getMessage(final Audience audience, final String placeholder, final String value) {
        return getMessage(audience, Map.of(placeholder, value));
    }

    public String getMessage(final Audience audience) {
        return this.platform.getSenderAdapter(audience.getOrDefault(Identity.UUID, ChatterBox.CONSOLE_UUID)).getMessage(this.id);
    }

    public Object getComponent(final Audience audience, final Map<String, String> placeholders) {
        return this.platform.getSenderAdapter(audience.getOrDefault(Identity.UUID, ChatterBox.CONSOLE_UUID)).getComponent(this.id, placeholders);
    }

    public Object getComponent(final Audience audience) {
        return getComponent(audience, Map.of());
    }

    public String getMessage() {
        return getMessage(Audience.empty());
    }

    public FusionKey getKey() {
        return this.id;
    }
}