package com.ryderbelserion.chatterbox.hytale.listeners;

import com.hypixel.hytale.event.EventRegistry;
import com.hypixel.hytale.server.core.event.events.player.PlayerDisconnectEvent;
import com.hypixel.hytale.server.core.universe.PlayerRef;
import com.hypixel.hytale.server.core.universe.Universe;
import com.ryderbelserion.chatterbox.common.api.discord.DiscordManager;
import com.ryderbelserion.chatterbox.api.configs.types.discord.DiscordConfig;
import com.ryderbelserion.chatterbox.api.configs.types.discord.features.alerts.PlayerAlertConfig;
import com.ryderbelserion.chatterbox.api.configs.ConfigManager;
import com.ryderbelserion.chatterbox.api.configs.types.traffic.TitleConfig;
import com.ryderbelserion.chatterbox.api.configs.types.traffic.TrafficConfig;
import com.ryderbelserion.chatterbox.hytale.api.ChatterBoxHytale;
import com.ryderbelserion.chatterbox.hytale.api.registry.HytaleUserRegistry;
import com.ryderbelserion.chatterbox.hytale.ChatterBox;
import com.ryderbelserion.chatterbox.hytale.api.listeners.EventListener;
import com.ryderbelserion.chatterbox.hytale.api.registry.adapters.HytaleUserAdapter;
import com.ryderbelserion.discord.api.enums.alerts.PlayerAlert;
import com.ryderbelserion.fusion.hytale.FusionHytale;
import java.util.HashMap;
import java.util.Map;

public class DisconnectListener implements EventListener<PlayerDisconnectEvent> {

    private final ChatterBox instance = ChatterBox.getInstance();

    private final ChatterBoxHytale platform = this.instance.getPlatform();

    private final DiscordManager discordManager = this.platform.getDiscordManager();

    private final HytaleUserRegistry registry = this.platform.getUserRegistry();

    private final ConfigManager configManager = this.platform.getConfigManager();

    private final FusionHytale fusion = this.instance.getFusion();

    @Override
    public void init(EventRegistry registry) {
        registry.register(getEvent(), event -> {
            final PlayerRef player = event.getPlayerRef();

            final HytaleUserAdapter user = this.registry.removeUser(player.getUuid());

            final Map<String, String> placeholders = new HashMap<>(this.platform.getPlaceholders(user, player.getUsername()));

            final DiscordConfig discordConfig = this.configManager.getDiscordConfig();

            if (discordConfig.isEnabled() && discordConfig.isPlayerAlertsEnabled()) {
                final PlayerAlertConfig alertConfig = discordConfig.getAlertConfig();

                alertConfig.sendDiscord(player, this.discordManager.getGuild(), PlayerAlert.QUIT_ALERT, placeholders);
            }

            final TrafficConfig traffic = this.configManager.getTrafficConfig();

            if (traffic.isQuitModuleEnabled()) {
                final Universe universe = Universe.get();

                final String group = placeholders.getOrDefault("{group}", "").toLowerCase();

                traffic.getExitGroup(group).ifPresent(index -> {
                    if (!index.isEnabled()) {
                        universe.sendMessage(this.fusion.asMessage(player, index.getOutput(), placeholders));

                        return;
                    }

                    final TitleConfig titleConfig = index.getTitle();

                    if (titleConfig.isTitleEnabled()) {
                        this.platform.sendTitle(
                                player,
                                true,
                                titleConfig.getHeader(),
                                titleConfig.getFooter(),
                                titleConfig.getDuration(),
                                titleConfig.getFadeIn(),
                                titleConfig.getFadeOut(),
                                placeholders
                        );
                    }
                });
            }
        });
    }

    @Override
    public Class<PlayerDisconnectEvent> getEvent() {
        return PlayerDisconnectEvent.class;
    }
}