package com.ryderbelserion.chatterbox.velocity.commands.admin;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.ryderbelserion.chatterbox.api.enums.messages.Message;
import com.ryderbelserion.chatterbox.api.enums.server.ServerPermissions;
import com.ryderbelserion.chatterbox.velocity.api.ChatterBoxCommand;
import com.ryderbelserion.fusion.velocity.commands.context.VelocityCommandContext;
import com.ryderbelserion.fusion.kyori.permissions.PermissionContext;
import com.velocitypowered.api.command.BrigadierCommand;
import com.velocitypowered.api.command.CommandSource;
import org.jspecify.annotations.NonNull;
import java.util.List;

public class ReloadCommand extends ChatterBoxCommand {

    @Override
    public void run(@NonNull final VelocityCommandContext context) {
        this.platform.reload();

        Message.reload_plugin.sendMessage(context.getSender());
    }

    @Override
    public @NonNull final LiteralCommandNode<CommandSource> literal() {
        return BrigadierCommand.literalArgumentBuilder("reload").requires(this::requirement)
                .executes(context -> {
                    run(new VelocityCommandContext(context));

                    return Command.SINGLE_SUCCESS;
                }).build();
    }

    @Override
    public @NonNull final List<PermissionContext> getPermissions() {
        return List.of(
                ServerPermissions.reload.getContext(),

                new PermissionContext(
                        "chatterbox.reload",
                        "Reloads the plugin!"
                )
        );
    }

    @Override
    public final boolean requirement(@NonNull final CommandSource context) {
        boolean hasPermission = false;

        for (final PermissionContext permissionContext : getPermissions()) {
            final String permission = permissionContext.getPermission();

            hasPermission = context.hasPermission(permission);

            if (hasPermission) {
                break;
            }
        }

        return hasPermission;
    }
}