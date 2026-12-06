package com.ryderbelserion.chatterbox.velocity.api;

import com.ryderbelserion.chatterbox.common.storage.holder.StorageHolder;
import com.ryderbelserion.chatterbox.velocity.ChatterBox;
import com.ryderbelserion.fusion.velocity.FusionVelocity;
import com.ryderbelserion.fusion.velocity.commands.VelocityCommand;
import com.velocitypowered.api.proxy.ProxyServer;

public abstract class ChatterBoxCommand extends VelocityCommand {

    protected final ChatterBox plugin = ChatterBox.getInstance();

    protected final ChatterBoxVelocity platform = this.plugin.getPlatform();

    protected final StorageHolder holder = this.platform.getStorageHolder();

    protected final FusionVelocity fusion = this.platform.getFusion();

    protected final ProxyServer server = this.plugin.getServer();

}