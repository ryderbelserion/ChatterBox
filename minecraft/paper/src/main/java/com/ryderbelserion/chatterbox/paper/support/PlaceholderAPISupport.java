package com.ryderbelserion.chatterbox.paper.support;

import com.ryderbelserion.chatterbox.common.storage.holder.StorageHolder;
import com.ryderbelserion.chatterbox.paper.ChatterBox;
import com.ryderbelserion.chatterbox.paper.api.ChatterBoxPaper;
import com.ryderbelserion.chatterbox.paper.support.types.SimplePlaceholder;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NullMarked;

@NullMarked
public final class PlaceholderAPISupport extends PlaceholderExpansion {
    
    private final ChatterBox plugin = ChatterBox.getInstance();
    
    private final ChatterBoxPaper platform = this.plugin.getPlatform();

    private final StorageHolder holder = this.platform.getStorageHolder();

    @Override
    public String onPlaceholderRequest(final Player player, final String arg) {
        if (arg.isEmpty()) {
            return "N/A";
        }

        switch (arg) {
            case "is_server_muted" -> {
                return String.valueOf(this.holder.isMuted(this.platform.getServerName()));
            }
        }

        return new SimplePlaceholder(player.getUniqueId()).get(arg).orElse("N/A");
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public boolean canRegister() {
        return true;
    }

    @Override
    public String getIdentifier() {
        return this.plugin.getLoader().getName().toLowerCase();
    }

    @Override
    public String getAuthor() {
        return "ryderbelserion";
    }

    @Override
    public String getVersion() {
        return this.plugin.getLoader().getPluginMeta().getVersion();
    }
}