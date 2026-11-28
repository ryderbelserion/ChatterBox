package com.ryderbelserion.chatterbox.velocity.commands.admin.staff;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.ryderbelserion.chatterbox.api.enums.server.ServerPermissions;
import com.ryderbelserion.chatterbox.common.ChatterBoxPlugin;
import com.ryderbelserion.chatterbox.api.enums.messages.Message;
import com.ryderbelserion.chatterbox.velocity.api.ChatterBoxCommand;
import com.ryderbelserion.fusion.kyori.permissions.PermissionContext;
import com.ryderbelserion.fusion.velocity.commands.context.VelocityCommandContext;
import com.velocitypowered.api.command.BrigadierCommand;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.proxy.Player;
import net.kyori.adventure.identity.Identity;
import org.jspecify.annotations.NonNull;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class StaffChatCommand extends ChatterBoxCommand {

    @Override
    public void run(@NonNull final VelocityCommandContext context) {
        final CommandSource sender = context.getSender();

        final UUID uuid = sender.get(Identity.UUID).orElse(ChatterBoxPlugin.CONSOLE_UUID);
        final String username = sender.get(Identity.NAME).orElse("Console");

        if (!context.hasArgument("message")) {
            Message.msg_cannot_be_blank.sendMessage(sender);

            return;
        }

        context.getStringArgument("message").ifPresent(message -> {
            if (message.isBlank()) {
                Message.msg_cannot_be_blank.sendMessage(sender);

                return;
            }

            final String asString = uuid.toString();

            final Map<String, String> placeholders = Map.of(
                    "{message}", message,
                    "{player}", username
            );

            if (sender instanceof Player player) { // if player, send to me.;
                Message.staff_chat_format.sendMessage(player, placeholders);

                Message.staff_chat_format.sendMessage(this.server.getConsoleCommandSource(), placeholders);
            } else { // console sender
                Message.staff_chat_format.sendMessage(sender, placeholders);
            }

            for (final Player target : this.server.getAllPlayers()) {
                final UUID id = target.getUniqueId();

                if (id.toString().equals(asString)) continue;

                if (!ServerPermissions.staff_chat.hasPermission(target)) continue;

                Message.staff_chat_format.sendMessage(target, placeholders);
            }
        });
    }

    @Override
    public @NonNull final LiteralCommandNode<CommandSource> literal() {
        final LiteralArgumentBuilder<CommandSource> root = BrigadierCommand.literalArgumentBuilder("staffchat").requires(this::requirement)
                .executes(context -> {
                    run(new VelocityCommandContext(context));

                    return Command.SINGLE_SUCCESS;
                });

        final RequiredArgumentBuilder<CommandSource, String> arg1 = BrigadierCommand.requiredArgumentBuilder("message", StringArgumentType.greedyString()).suggests((_, builder) -> builder.buildFuture())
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