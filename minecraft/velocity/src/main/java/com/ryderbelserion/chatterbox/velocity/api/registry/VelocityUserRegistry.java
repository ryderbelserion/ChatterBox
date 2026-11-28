package com.ryderbelserion.chatterbox.velocity.api.registry;

import com.ryderbelserion.chatterbox.api.registry.AbstractUserRegistry;
import com.ryderbelserion.chatterbox.common.ChatterBoxPlugin;
import com.ryderbelserion.chatterbox.velocity.api.registry.adapters.VelocityUserAdapter;
import com.ryderbelserion.fusion.velocity.FusionVelocity;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.text.Component;
import org.jspecify.annotations.NonNull;
import java.util.*;

public class VelocityUserRegistry implements AbstractUserRegistry<Component, Audience, VelocityUserAdapter, FusionVelocity> {

    private final Map<UUID, VelocityUserAdapter> users = new HashMap<>();

    @Override
    public void init() {
        this.users.put(ChatterBoxPlugin.CONSOLE_UUID, new VelocityUserAdapter());
    }

    @Override
    public @NonNull final VelocityUserAdapter addUser(@NonNull final Audience player) {
        final Optional<UUID> optional = player.get(Identity.UUID);

        return optional.map(uuid -> this.users.computeIfAbsent(uuid, _ -> new VelocityUserAdapter(player).init())).orElse(null);
    }

    @Override
    public @NonNull final VelocityUserAdapter removeUser(@NonNull final UUID uuid) {
        return this.users.remove(uuid);
    }

    @Override
    public @NonNull final Optional<VelocityUserAdapter> getUser(@NonNull UUID uuid) {
        return Optional.of(this.users.get(uuid));
    }

    @Override
    public @NonNull final VelocityUserAdapter getConsole() {
        return this.users.get(ChatterBoxPlugin.CONSOLE_UUID);
    }
}