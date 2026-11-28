package com.ryderbelserion.chatterbox.velocity.api.registry.adapters;

import com.ryderbelserion.chatterbox.api.ChatterBox;
import com.ryderbelserion.chatterbox.api.constants.Support;
import com.ryderbelserion.chatterbox.api.user.IUser;
import com.ryderbelserion.chatterbox.common.ChatterBoxPlugin;
import com.ryderbelserion.chatterbox.common.api.adapters.GroupAdapter;
import com.ryderbelserion.fusion.api.FusionProvider;
import com.ryderbelserion.fusion.api.objects.FusionKey;
import com.ryderbelserion.fusion.kyori.api.mods.ModRegistry;
import com.ryderbelserion.fusion.kyori.api.mods.objects.Mod;
import com.ryderbelserion.fusion.velocity.FusionVelocity;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.proxy.Player;
import org.jspecify.annotations.NonNull;
import org.jetbrains.annotations.Nullable;
import java.util.UUID;

public class VelocityUserAdapter extends IUser {

    private final FusionVelocity fusion = (FusionVelocity) FusionProvider.api();

    private final ModRegistry registry = this.fusion.getModRegistry();

    private Player player;

    public VelocityUserAdapter(@Nullable final CommandSource sender) {
        if (sender instanceof Player reference) {
            this.player = reference;
        }
    }

    public VelocityUserAdapter() {
        this(null);
    }

    @Override
    public @NonNull final UUID getUniqueId() {
        return this.player == null ? ChatterBoxPlugin.CONSOLE_UUID : this.player.getUniqueId();
    }

    @Override
    public @NonNull final String getUsername() {
        return this.player == null ? ChatterBoxPlugin.CONSOLE_NAME : this.player.getUsername();
    }

    @Override
    public @NonNull final FusionKey getLocaleKey() {
        return this.player == null ? ChatterBox.default_locale : this.locale;
    }

    @Override
    public @NonNull final GroupAdapter getGroupAdapter() {
        final Mod mod = this.registry.getMod(Support.luckperms_minecraft);

        if (!mod.isEnabled()) {
            return new GroupAdapter();
        }

        return new GroupAdapter(getUniqueId());
    }
}