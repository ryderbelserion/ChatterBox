package com.ryderbelserion.chatterbox.paper.api.registry;

import com.ryderbelserion.chatterbox.api.registry.AbstractUserRegistry;
import com.ryderbelserion.chatterbox.paper.ChatterBox;
import com.ryderbelserion.chatterbox.paper.api.registry.adapters.PaperUserAdapter;
import com.ryderbelserion.fusion.paper.FusionPaper;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.text.Component;
import org.bukkit.Server;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;
import java.util.*;

public class PaperUserRegistry implements AbstractUserRegistry<Component, Audience, PaperUserAdapter, FusionPaper> {

    private final Map<UUID, PaperUserAdapter> users = new HashMap<>();

    private final ChatterBox plugin = ChatterBox.getInstance();

    private final Server server = this.plugin.getServer();

    @Override
    public void init() {
        this.users.put(com.ryderbelserion.chatterbox.api.ChatterBox.CONSOLE_UUID, new PaperUserAdapter(this.server.getConsoleSender()));
    }

    @Override
    public PaperUserAdapter addUser(@NonNull final Audience sender) {
        final Optional<UUID> optional = sender.get(Identity.UUID);

        return optional.map(uuid -> this.users.computeIfAbsent(uuid, _ -> new PaperUserAdapter(sender).init())).orElse(null);
    }

    @Override
    public PaperUserAdapter removeUser(@NonNull final UUID uuid) {
        return this.users.remove(uuid);
    }

    @Override
    public Optional<PaperUserAdapter> getUser(@NonNull final UUID uuid) {
        final Player player = this.server.getPlayer(uuid);

        if (!this.users.containsKey(uuid) && player != null) {
            return Optional.of(addUser(player));
        }

        return Optional.of(this.users.get(uuid));
    }

    @Override
    public @NonNull final PaperUserAdapter getConsole() {
        return this.users.get(com.ryderbelserion.chatterbox.api.ChatterBox.CONSOLE_UUID);
    }
}