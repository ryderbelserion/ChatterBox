package com.ryderbelserion.chatterbox.common.discord.listeners;

import com.ryderbelserion.chatterbox.api.enums.server.ServerState;
import com.ryderbelserion.chatterbox.common.ChatterBoxPlugin;
import com.ryderbelserion.chatterbox.api.configs.types.discord.DiscordConfig;
import com.ryderbelserion.chatterbox.api.configs.types.discord.features.alerts.PlayerAlertConfig;
import com.ryderbelserion.chatterbox.api.configs.ConfigManager;
import com.ryderbelserion.chatterbox.common.adapters.ServerAdapter;
import com.ryderbelserion.chatterbox.common.storage.holder.StorageHolder;
import com.ryderbelserion.chatterbox.discord.api.enums.alerts.PlayerAlert;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.entities.channel.Channel;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import org.jspecify.annotations.NonNull;
import java.util.Map;

public class DiscordChatListener extends ListenerAdapter {

    private final ConfigManager configManager;
    private final StorageHolder holder;
    private final String serverName;

    public DiscordChatListener(@NonNull final ChatterBoxPlugin instance) {
        this.configManager = instance.getConfigManager();
        this.holder = instance.getStorageHolder();
        this.serverName = instance.getServerName();
    }

    @Override
    public void onMessageReceived(@NonNull final MessageReceivedEvent event) {
        if (event.isWebhookMessage() || !event.isFromGuild()) {
            return;
        }

        final User user = event.getAuthor();

        if (user.isBot() || user.isSystem()) {
            return;
        }

        final DiscordConfig config = this.configManager.getDiscordConfig();

        if (!config.isPlayerAlertsEnabled()) {
            return;
        }

        final Member member = event.getMember();

        if (member == null) {
            return;
        }

        final ServerAdapter adapter = this.holder.getServerData();

        if (adapter.hasState(ServerState.chat_muted)) {
            //todo() send message that chat is muted in-game.

            return;
        }

        final PlayerAlertConfig alertConfig = config.getAlertConfig();

        final Message message = event.getMessage();

        final Channel channel = event.getChannel();

        final String id = channel.getId();

        alertConfig.sendMinecraft(member, id, message.getContentStripped(), PlayerAlert.DC_CHAT_ALERT, Map.of(
                "{message_raw_format}", message.getContentRaw(),
                "{message_display_format}", message.getContentDisplay()
        ));
    }
}