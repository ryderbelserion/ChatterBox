package com.ryderbelserion.chatterbox.discord.api.commands.interfaces;

import com.ryderbelserion.chatterbox.discord.api.commands.CommandEngine;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;
import org.jspecify.annotations.NonNull;

import java.util.List;

public interface CommandFlow {

    void addCommand(@NonNull final CommandEngine engine);

    void addCommand(@NonNull final CommandEngine engine, @NonNull final OptionData optionData);

    void addCommand(@NonNull final CommandEngine engine, @NonNull final List<OptionData> optionDataList);

    void addCommand(@NonNull final CommandEngine engine, @NonNull final OptionType type, @NonNull final String name, @NonNull final String description);

    void addGuildCommand(@NonNull final Guild guild, @NonNull final CommandEngine engine);

    void addGuildCommand(@NonNull final Guild guild, @NonNull final CommandEngine engine, @NonNull final OptionData optionData);

    void addGuildCommand(@NonNull final Guild guild, @NonNull final CommandEngine engine, @NonNull final List<OptionData> optionDataList);

    void addGuildCommand(@NonNull final Guild guild, @NonNull final CommandEngine engine, @NonNull final OptionType type, @NonNull final String name, @NonNull final String description);

    void addGuildCommands(@NonNull final Guild guild, @NonNull final CommandEngine... engines);

    void addCommands(@NonNull final CommandEngine... engines);

    void purgeGuildCommands(@NonNull final Guild guild);

    void purgeGlobalCommands();
}