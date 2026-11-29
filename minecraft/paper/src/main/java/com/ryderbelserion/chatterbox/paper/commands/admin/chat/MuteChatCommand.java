package com.ryderbelserion.chatterbox.paper.commands.admin.chat;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.ryderbelserion.chatterbox.api.enums.server.ServerPermissions;
import com.ryderbelserion.chatterbox.api.enums.messages.Message;
import com.ryderbelserion.chatterbox.paper.api.ChatterBoxCommand;
import com.ryderbelserion.fusion.kyori.permissions.PermissionContext;
import com.ryderbelserion.fusion.paper.builders.commands.context.PaperCommandContext;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import org.bukkit.command.CommandSender;
import org.jspecify.annotations.NonNull;
import java.util.List;
import java.util.Map;

public class MuteChatCommand extends ChatterBoxCommand {

    @Override
    public void run(@NonNull final PaperCommandContext context) {
        final CommandSender sender = context.getSender();

        this.holder.getServerData(this.serverName).ifPresentOrElse(adapter -> {
            final boolean isMuted = this.holder.isMuted(this.serverName, adapter.isMuted() ? 0 : 1, true);

            final Message broadcast = isMuted ? Message.server_muted_broadcast : Message.server_unmuted_broadcast;
            final Message message = isMuted ? Message.server_muted_sender : Message.server_unmuted_sender;

            broadcast.broadcast(sender, Map.of(
                    "{player}", sender.getName(),
                    "{server}", this.serverName
            ));

            message.sendMessage(sender);
        }, () -> Message.cannot_find_server.sendMessage(sender, Map.of("{server}", this.serverName)));
    }

    @Override
    public @NonNull final LiteralCommandNode<CommandSourceStack> literal() {
        return Commands.literal("mutechat").requires(this::requirement)
                .executes(context -> {
                    run(new PaperCommandContext(context));

                    return Command.SINGLE_SUCCESS;
                }).build();
    }

    @Override
    public @NonNull final List<PermissionContext> getPermissions() {
        return List.of(
                ServerPermissions.mute_chat.getContext()
        );
    }

    @Override
    public final boolean requirement(@NonNull final CommandSourceStack context) {
        return context.getSender().hasPermission(getPermissions().getFirst().getPermission());
    }
}