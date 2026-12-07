package com.ryderbelserion.chatterbox.discord.api.commands;

import com.ryderbelserion.chatterbox.discord.api.commands.interfaces.CommandFlow;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.OptionData;
import org.jspecify.annotations.NonNull;

import java.util.List;

public class CommandHandler implements CommandFlow {

    private final JDA jda;

    public CommandHandler(@NonNull final JDA jda) {
        this.jda = jda;
    }

    @Override
    public void addCommand(@NonNull final CommandEngine engine) {
        this.jda.upsertCommand(engine.getName(), engine.getDescription()).queue();
    }

    @Override
    public void addCommand(@NonNull final CommandEngine engine, @NonNull final OptionData optionData) {
        this.jda.upsertCommand(engine.getName(), engine.getDescription()).addOptions(optionData).queue();
    }

    @Override
    public void addCommand(@NonNull final CommandEngine engine, @NonNull final List<OptionData> optionDataList) {
        this.jda.upsertCommand(engine.getName(), engine.getDescription()).addOptions(optionDataList).queue();
    }

    @Override
    public void addCommand(@NonNull final CommandEngine engine, @NonNull final OptionType type, @NonNull final String name, @NonNull final String description) {
        this.jda.upsertCommand(engine.getName(), engine.getDescription()).addOption(type, name, description).queue();
    }

    @Override
    public void addGuildCommand(@NonNull final Guild guild, @NonNull final CommandEngine engine) {
        guild.upsertCommand(engine.getName(), engine.getDescription()).queue();
    }

    @Override
    public void addGuildCommand(@NonNull final Guild guild, @NonNull final CommandEngine engine, @NonNull final OptionData optionData) {
        guild.upsertCommand(engine.getName(), engine.getDescription()).addOptions(optionData).queue();
    }

    @Override
    public void addGuildCommand(@NonNull final Guild guild, @NonNull final CommandEngine engine, @NonNull final List<OptionData> optionDataList) {
        guild.upsertCommand(engine.getName(), engine.getDescription()).addOptions(optionDataList).queue();
    }

    @Override
    public void addGuildCommand(@NonNull final Guild guild, @NonNull final CommandEngine engine, @NonNull final OptionType type, @NonNull final String name, @NonNull final String description) {
        guild.upsertCommand(engine.getName(), engine.getDescription()).addOption(type, name, description).queue();
    }

    @Override
    public void addGuildCommands(@NonNull final Guild guild, @NonNull final CommandEngine... engines) {
        for (final CommandEngine engine : engines) {
            addGuildCommand(guild, engine);
        }
    }

    @Override
    public void addCommands(@NonNull final CommandEngine... engines) {
        for (final CommandEngine engine : engines) {
            addCommand(engine);
        }
    }

    @Override
    public void purgeGuildCommands(@NonNull final Guild guild) {
        guild.updateCommands().queue();
    }

    @Override
    public void purgeGlobalCommands() {
        this.jda.updateCommands().queue();
    }
}