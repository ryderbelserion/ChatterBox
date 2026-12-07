package com.ryderbelserion.chatterbox.common.discord;

import com.ryderbelserion.chatterbox.common.ChatterBoxPlugin;
import com.ryderbelserion.chatterbox.api.configs.ConfigManager;
import com.ryderbelserion.chatterbox.common.discord.objects.DiscordBot;
import com.ryderbelserion.chatterbox.discord.api.enums.Environment;
import com.ryderbelserion.chatterbox.api.configs.types.discord.DiscordConfig;
import com.ryderbelserion.fusion.api.enums.Level;
import com.ryderbelserion.fusion.kyori.FusionKyori;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.requests.GatewayIntent;
import net.dv8tion.jda.api.utils.cache.CacheFlag;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NonNull;
import java.util.List;
import java.util.Map;

public class DiscordManager {

    private final ChatterBoxPlugin instance;
    private final FusionKyori fusion;

    public DiscordManager(@NonNull final FusionKyori fusion, @NonNull final ChatterBoxPlugin instance) {
        this.instance = instance;
        this.fusion = fusion;
    }

    private DiscordBot bot;

    public void init() {
        final ConfigManager configManager = this.instance.getConfigManager();

        final DiscordConfig discordConfig = configManager.getDiscordConfig();

        if (!discordConfig.isEnabled()) {
            if (this.bot != null) { // stop the bot just in case
                this.bot.stop();
            }

            return;
        }

        final String token = discordConfig.getToken();

        if (token.isBlank()) {
            this.fusion.log(Level.warn, "Bot Token not provided! We are not starting the bot.");

            return;
        }

        if (this.bot != null) {
            this.fusion.log(Level.warn, "Bot is already in use! We are not starting the bot again.");

            return;
        }

        this.bot = new DiscordBot(
                this.fusion,
                this.instance,
                // This will never be configurable, gateway intents ensure all features function.
                List.of(
                        // message intents
                        GatewayIntent.MESSAGE_CONTENT,

                        // guild intents
                        GatewayIntent.GUILD_EXPRESSIONS,
                        GatewayIntent.GUILD_PRESENCES,
                        GatewayIntent.GUILD_MESSAGES,
                        GatewayIntent.GUILD_WEBHOOKS
                ),
                List.of(
                        CacheFlag.ACTIVITY,
                        CacheFlag.EMOJI
                ),
                token
        );

        this.bot.init();
    }

    public void stop() {
        final ConfigManager configManager = this.instance.getConfigManager();

        final DiscordConfig discordConfig = configManager.getDiscordConfig();

        if (discordConfig.isServerAlertsEnabled()) {
            discordConfig.getDefault().sendMessage(null, getGuild(), Environment.SHUTDOWN, Map.of("{server}", this.instance.getServerName()));
        }
    }

    @ApiStatus.Internal
    public @NonNull final DiscordBot getBot() {
        return this.bot;
    }

    public @NonNull final Guild getGuild() {
        return this.bot.getGuild();
    }
}