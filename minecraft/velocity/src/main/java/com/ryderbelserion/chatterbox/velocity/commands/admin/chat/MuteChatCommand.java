package com.ryderbelserion.chatterbox.velocity.commands.admin.chat;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.ryderbelserion.chatterbox.api.enums.messages.Message;
import com.ryderbelserion.chatterbox.api.enums.server.ServerPermissions;
import com.ryderbelserion.chatterbox.velocity.api.ChatterBoxCommand;
import com.ryderbelserion.fusion.kyori.permissions.PermissionContext;
import com.ryderbelserion.fusion.velocity.commands.context.VelocityCommandContext;
import com.velocitypowered.api.command.BrigadierCommand;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import net.kyori.adventure.identity.Identity;
import org.jspecify.annotations.NonNull;
import java.util.List;
import java.util.Map;

public class MuteChatCommand extends ChatterBoxCommand {

    @Override
    public void run(@NonNull final VelocityCommandContext context) {
        final CommandSource sender = context.getSender();

        final String username = sender.get(Identity.NAME).orElse("Console");

        context.getStringArgument("server").ifPresentOrElse(server -> {
            if (server.isBlank()) {
                Message.server_cannot_be_blank.sendMessage(sender);

                return;
            }

            if (server.equalsIgnoreCase("global")) {
                //todo() mute all servers whether through mariadb or postgres, or plugin messaging if db type is sqlite

                return;
            }

            this.holder.getServerData(server).ifPresentOrElse(adapter -> {
                final boolean isMuted = this.holder.isMuted(server, adapter.isMuted() ? 0 : 1, true);

                final Message broadcast = isMuted ? Message.server_muted_broadcast : Message.server_unmuted_broadcast;
                final Message message = isMuted ? Message.server_muted_sender : Message.server_unmuted_sender;

                broadcast.broadcast(sender, Map.of(
                        "{player}", username,
                        "{server}", server
                ));

                message.sendMessage(sender);
            }, () -> Message.cannot_find_server.sendMessage(sender, Map.of("{server}", server)));
        }, () -> Message.server_cannot_be_blank.sendMessage(sender));
    }

    @Override
    public @NonNull final LiteralCommandNode<CommandSource> literal() {
        final LiteralArgumentBuilder<CommandSource> root = BrigadierCommand.literalArgumentBuilder("mutechat").requires(this::requirement)
                .executes(context -> {
                    run(new VelocityCommandContext(context));

                    return Command.SINGLE_SUCCESS;
                });

        final RequiredArgumentBuilder<CommandSource, String> arg1 = BrigadierCommand.requiredArgumentBuilder("server", StringArgumentType.greedyString()).suggests((_, builder) -> {
                    for (final RegisteredServer server : this.server.getAllServers()) {
                        final String serverName = server.getServerInfo().getName();

                        builder.suggest(serverName);
                    }

                    builder.suggest("global"); // add this to mute chat on all servers

                    return builder.buildFuture();
                })
                .executes(context -> {
                    run(new VelocityCommandContext(context));

                    return Command.SINGLE_SUCCESS;
                });

        return root.then(arg1).build();
    }

    @Override
    public @NonNull final List<PermissionContext> getPermissions() {
        return List.of(ServerPermissions.staff_chat.getContext());
    }

    @Override
    public final boolean requirement(@NonNull final CommandSource context) {
        return context.hasPermission(getPermissions().getFirst().getPermission());
    }
}