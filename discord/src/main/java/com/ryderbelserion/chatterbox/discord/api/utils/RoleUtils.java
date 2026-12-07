package com.ryderbelserion.chatterbox.discord.api.utils;

import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.Role;
import net.dv8tion.jda.api.entities.RoleColors;
import org.jspecify.annotations.NullMarked;
import java.util.List;
import java.util.Optional;

@NullMarked
public class RoleUtils {

    public static Optional<Role> getHighestRoleByColor(final Member member) {
        Role foundRole = null;

        for (final Role role : member.getRoles()) {
            final RoleColors colors = role.getColors();

            if (colors.getPrimary() == null) {
                continue;
            }

            foundRole = role;

            break;
        }

        return Optional.ofNullable(foundRole);
    }

    public static Optional<Role> getHighestRole(final Member member) {
        final List<Role> roles = member.getRoles();

        return roles.isEmpty() ? Optional.empty() : Optional.of(roles.getFirst());
    }

    public static String getRoleName(final Role role) {
        return role.getName();
    }
}