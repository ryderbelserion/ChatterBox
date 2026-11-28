package com.ryderbelserion.chatterbox.paper.api;

import com.ryderbelserion.chatterbox.common.storage.holder.StorageHolder;
import com.ryderbelserion.chatterbox.paper.ChatterBox;
import com.ryderbelserion.chatterbox.paper.api.registry.PaperUserRegistry;
import com.ryderbelserion.fusion.paper.FusionPaper;
import com.ryderbelserion.fusion.paper.builders.commands.PaperCommand;
import org.bukkit.Server;

public abstract class ChatterBoxCommand extends PaperCommand {

    protected final ChatterBox instance = ChatterBox.getInstance();

    protected final ChatterBoxPlatform platform = this.instance.getPlatform();

    protected final String serverName = this.platform.getServerName();

    protected final PaperUserRegistry userRegistry = this.platform.getUserRegistry();

    protected final StorageHolder holder = this.platform.getStorageHolder();

    protected final FusionPaper fusion =  this.instance.getFusion();

    protected final Server server = this.instance.getServer();

}