package com.ryderbelserion.chatterbox.paper.listeners;

import com.ryderbelserion.chatterbox.api.configs.types.discord.DiscordConfig;
import com.ryderbelserion.chatterbox.api.configs.types.discord.features.alerts.PlayerAlertConfig;
import com.ryderbelserion.chatterbox.api.configs.types.traffic.TitleConfig;
import com.ryderbelserion.chatterbox.api.configs.types.traffic.TrafficConfig;
import com.ryderbelserion.chatterbox.api.enums.FileKeys;
import com.ryderbelserion.chatterbox.common.discord.DiscordManager;
import com.ryderbelserion.chatterbox.api.configs.ConfigManager;
import com.ryderbelserion.chatterbox.discord.enums.alerts.PlayerAlert;
import com.ryderbelserion.chatterbox.paper.ChatterBox;
import com.ryderbelserion.chatterbox.paper.api.ChatterBoxPaper;
import com.ryderbelserion.chatterbox.paper.api.registry.PaperUserRegistry;
import com.ryderbelserion.chatterbox.paper.api.registry.adapters.PaperUserAdapter;
import com.ryderbelserion.fusion.paper.FusionPaper;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.spongepowered.configurate.CommentedConfigurationNode;
import java.util.HashMap;
import java.util.Map;

public class TrafficListener implements Listener {

    private final ChatterBox plugin = ChatterBox.getInstance();

    private final FusionPaper fusion = this.plugin.getFusion();

    private final ChatterBoxPaper platform = this.plugin.getPlatform();

    private final PaperUserRegistry userRegistry = this.platform.getUserRegistry();

    private final DiscordManager discordManager = this.platform.getDiscordManager();

    private final ConfigManager configManager = this.platform.getConfigManager();

    @EventHandler
    public void onPlayerJoin(final PlayerJoinEvent event) {
        final Player player = event.getPlayer();

        final PaperUserAdapter user = this.userRegistry.addUser(player);
        final DiscordConfig discordConfig = this.configManager.getDiscordConfig();

        final Map<String, String> placeholders = new HashMap<>(this.platform.getPlaceholders(user, user.getName()));

        if (discordConfig.isEnabled() && discordConfig.isPlayerAlertsEnabled()) {
            final PlayerAlertConfig alertConfig = discordConfig.getAlertConfig();

            alertConfig.sendDiscord(player, this.discordManager.getGuild(), PlayerAlert.JOIN_ALERT, placeholders);
        }

        final CommentedConfigurationNode config = FileKeys.config.getConfig();

        this.platform.sendMessageOfTheDay(config, player, placeholders);

        final TrafficConfig traffic = this.configManager.getTrafficConfig();

        if (traffic.isJoinModuleEnabled()) {
            final String group = placeholders.getOrDefault("{group}", "").toLowerCase();

            traffic.getJoinGroup(group).ifPresent(index -> {
                if (!index.isEnabled()) {
                    event.joinMessage(this.fusion.asComponent(player, index.getOutput(), placeholders));

                    return;
                }

                event.joinMessage(null);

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
    }

    @EventHandler
    public void onPlayerQuit(final PlayerQuitEvent event) {
        final Player player = event.getPlayer();

        final PaperUserAdapter user = this.userRegistry.removeUser(player.getUniqueId());

        final Map<String, String> placeholders = new HashMap<>(this.platform.getPlaceholders(user, user.getName()));

        final DiscordConfig discordConfig = this.configManager.getDiscordConfig();

        if (discordConfig.isEnabled() && discordConfig.isPlayerAlertsEnabled()) {
            final PlayerAlertConfig alertConfig = discordConfig.getAlertConfig();

            alertConfig.sendDiscord(player, this.discordManager.getGuild(), PlayerAlert.QUIT_ALERT, placeholders);
        }

        final TrafficConfig traffic = this.configManager.getTrafficConfig();

        if (traffic.isQuitModuleEnabled()) {
            final String group = placeholders.getOrDefault("{group}", "").toLowerCase();

            traffic.getExitGroup(group).ifPresent(index -> {
                if (!index.isEnabled()) {
                    event.quitMessage(this.fusion.asComponent(player, index.getOutput(), placeholders));

                    return;
                }

                event.quitMessage(null);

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
    }
}