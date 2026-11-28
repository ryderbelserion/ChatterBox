package com.ryderbelserion.chatterbox.velocity.commands;

import com.mojang.brigadier.tree.LiteralCommandNode;
import com.ryderbelserion.chatterbox.api.enums.server.ServerPermissions;
import com.ryderbelserion.chatterbox.velocity.api.ChatterBoxCommand;
import com.ryderbelserion.fusion.velocity.commands.context.VelocityCommandContext;
import com.ryderbelserion.fusion.kyori.permissions.PermissionContext;
import com.velocitypowered.api.command.BrigadierCommand;
import com.velocitypowered.api.command.CommandSource;
import org.jspecify.annotations.NonNull;
import java.util.List;

public class BaseCommand extends ChatterBoxCommand {

    @Override
    public @NonNull final LiteralCommandNode<CommandSource> literal() {
        return BrigadierCommand.literalArgumentBuilder("cbv").requires(this::requirement).build();
    }

    @Override
    public @NonNull final List<PermissionContext> getPermissions() {
        return List.of(
                ServerPermissions.use.getContext(),

                new PermissionContext(
                        "chatterbox.use",
                        "Allows you to use /cbv"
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

    @Override
    public void run(@NonNull final VelocityCommandContext context) {}
}