package com.ryderbelserion.chatterbox.velocity.listeners;

import com.ryderbelserion.chatterbox.velocity.ChatterBox;
import com.ryderbelserion.chatterbox.velocity.api.ChatterBoxVelocity;
import com.ryderbelserion.chatterbox.velocity.api.registry.VelocityUserRegistry;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.DisconnectEvent;
import com.velocitypowered.api.event.player.ServerPostConnectEvent;

public class TrafficListener {

    private final ChatterBox plugin = ChatterBox.getInstance();

    private final ChatterBoxVelocity platform = this.plugin.getPlatform();

    private final VelocityUserRegistry userRegistry = this.platform.getUserRegistry();

    @Subscribe
    public void onPlayerJoin(ServerPostConnectEvent event) {
        this.userRegistry.addUser(event.getPlayer());
    }

    @Subscribe
    public void onPlayerQuit(DisconnectEvent event) {
        this.userRegistry.removeUser(event.getPlayer().getUniqueId());
    }
}