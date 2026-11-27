package com.ryderbelserion.chatterbox.hytale.commands.subs.admin;

import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;
import com.ryderbelserion.chatterbox.api.enums.server.ServerPermissions;
import com.ryderbelserion.chatterbox.common.enums.messages.Messages;
import com.ryderbelserion.chatterbox.hytale.ChatterBox;
import com.ryderbelserion.chatterbox.hytale.api.ChatterBoxHytale;
import com.ryderbelserion.chatterbox.hytale.api.registry.adapters.HytaleSenderAdapter;
import org.jetbrains.annotations.NotNull;

public class ReloadCommand extends CommandBase {

    private final ChatterBox instance = ChatterBox.getInstance();

    private final ChatterBoxHytale platform = this.instance.getPlatform();

    private final HytaleSenderAdapter adapter = this.platform.getSenderAdapter();

    public ReloadCommand() {
        super("reload", "Reloads the plugin!", false);

        requirePermission(ServerPermissions.reload.getPermissionNode());
    }

    @Override
    protected void executeSync(@NotNull final CommandContext context) {
        this.adapter.sendMessage(context.sender(), Messages.reload_plugin.getKey());

        this.platform.reload();
    }
}