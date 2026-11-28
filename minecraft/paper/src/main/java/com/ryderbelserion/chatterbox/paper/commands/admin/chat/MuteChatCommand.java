package com.ryderbelserion.chatterbox.paper.commands.admin.chat;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.ryderbelserion.chatterbox.api.enums.ResultKey;
import com.ryderbelserion.chatterbox.api.enums.server.ServerPermissions;
import com.ryderbelserion.chatterbox.api.enums.messages.Message;
import com.ryderbelserion.chatterbox.common.adapters.ServerAdapter;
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

        final ServerAdapter adapter = this.holder.getServerData();

        final boolean isMuted = adapter.isMuted();

        final ResultKey result = this.holder.updateServerMuteStatus(this.serverName, isMuted ? 0 : 1);

        if (result.equals(ResultKey.success)) {
            final Message broadcast = isMuted ? Message.server_unmuted_broadcast : Message.server_muted_broadcast;
            final Message message = isMuted ? Message.server_unmuted_sender : Message.server_muted_sender;

            broadcast.broadcast(sender, Map.of("{player}", sender.getName()));

            message.sendMessage(sender);
        }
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