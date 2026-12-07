package com.ryderbelserion.chatterbox.common.discord.objects;

import com.ryderbelserion.chatterbox.common.ChatterBoxPlugin;
import com.ryderbelserion.chatterbox.common.discord.listeners.DiscordChatListener;
import com.ryderbelserion.chatterbox.api.configs.types.discord.features.PresenceConfig;
import com.ryderbelserion.chatterbox.api.configs.types.discord.features.ServerConfig;
import com.ryderbelserion.chatterbox.api.configs.ConfigManager;
import com.ryderbelserion.chatterbox.discord.DiscordPlugin;
import com.ryderbelserion.chatterbox.discord.api.enums.Environment;
import com.ryderbelserion.chatterbox.api.configs.types.discord.DiscordConfig;
import com.ryderbelserion.fusion.kyori.FusionKyori;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.entities.Activity;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.requests.GatewayIntent;
import net.dv8tion.jda.api.utils.cache.CacheFlag;
import org.jspecify.annotations.NonNull;
import java.util.List;
import java.util.Map;

public class DiscordBot extends DiscordPlugin {

    private final ConfigManager configManager;
    private final ChatterBoxPlugin instance;

    public DiscordBot(@NonNull final FusionKyori fusion,
                      @NonNull final ChatterBoxPlugin instance, @NonNull final List<GatewayIntent> intents,
                      @NonNull final List<CacheFlag> flags,
                      @NonNull final String token
    ) {
        super(fusion, intents, flags, token);

        this.instance = instance;

        this.configManager = this.instance.getConfigManager();
    }

    private Guild guild;

    @Override
    public void init() {
        super.init();

        this.environment = Environment.INITIALIZED;
    }

    @Override
    public void onReady(@NonNull final JDA jda) {
        final PresenceConfig config = this.configManager.getDiscordConfig().getPresenceConfig();

        if (config.isEnabled()) {
            setPresence(); // set presence initially.

            this.instance.runTask(_ -> setPresence(), 60L, 0L); // run repeated task
        }

        this.jda.addEventListener(
                new DiscordChatListener(this.instance)
        );
    }

    @Override
    public void onGuildReady(@NonNull final Guild guild) { // no multi guild support yet.
        this.guild = guild;

        final DiscordConfig discordConfig = configManager.getDiscordConfig();

        if (discordConfig.isServerAlertsEnabled()) {
            final ServerConfig serverConfig = discordConfig.getDefault();

            serverConfig.sendMessage(null, this.guild, this.environment, Map.of(
                    "{server}", this.instance.getServerName()
            ));
        }
    }

    @Override
    public void onReload(@NonNull final JDA jda) {

    }

    @Override
    public void onStop(@NonNull final JDA jda) {

    }

    private void setPresence() {
        final PresenceConfig config = this.configManager.getDiscordConfig().getPresenceConfig();

        final int count = this.instance.getPlayerCount();

        final Activity customStatus = Activity.customStatus(this.fusion.replacePlaceholders(config.getStatus(), Map.of(
                "{count}", String.valueOf(count)
        )));

        jda.getPresence().setPresence(customStatus, false);
    }

    public @NonNull final Guild getGuild() {
        return this.guild;
    }
}