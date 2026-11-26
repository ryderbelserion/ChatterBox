package com.ryderbelserion.chatterbox.common.configs.types.traffic;

import org.jspecify.annotations.NullMarked;
import org.spongepowered.configurate.CommentedConfigurationNode;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@NullMarked
public final class TrafficConfig {

    private final TrafficGroup defaultJoinGroup;

    private final TrafficGroup defaultQuitGroup;

    private final Map<String, TrafficGroup> entry = new HashMap<>();
    private final Map<String, TrafficGroup> exit = new HashMap<>();

    public TrafficConfig(final CommentedConfigurationNode configuration) {
        this.defaultJoinGroup = new TrafficGroup(
                configuration.node("join-message"),
                "<dark_gray>[<green>+</green>]</dark_gray> {player}",
                "Player has joined!",
                "{player}",
                true
        );

        this.defaultQuitGroup = new TrafficGroup(
                configuration.node("quit-message"),
                "<dark_gray>[<green>-</green>]</dark_gray> {player}",
                "Player has left!",
                "{player}",
                true
        );

        //this.defaultJoinOutput = joinConfig.node("output").getString("<dark_gray>[<green>+</green>]</dark_gray> {player}");

        //processGroups(joinConfig.node("groups"), true, "<dark_gray>[<yellow>+</yellow>]</dark_gray> {player}", "The owner has joined!", "{player}");

        //processGroups(exitConfig.node("groups"), false, "<dark_gray>[<yellow>-</yellow>]</dark_gray> {player}", "The owner has left!", "{player}");
    }

    public void processGroups(final CommentedConfigurationNode config, final boolean isEntry,
                              final String output, final String header, final String footer) {
        for (final Map.Entry<Object, CommentedConfigurationNode> index : config.childrenMap().entrySet()) {
            final CommentedConfigurationNode child = index.getValue();
            final String id = index.getKey().toString();

            if (isEntry) {
                this.entry.putIfAbsent(id, new TrafficGroup(
                        child,
                        output,
                        header,
                        footer,
                        false
                ));

                return;
            }

            this.exit.putIfAbsent(id, new TrafficGroup(
                    child,
                    output,
                    header,
                    footer,
                    false
            ));
        }
    }

    public Optional<TrafficGroup> getJoinGroup(final String id) {
        return Optional.of(this.entry.getOrDefault(id, this.defaultJoinGroup));
    }

    public Optional<TrafficGroup> getExitGroup(final String id) {
        return Optional.of(this.exit.getOrDefault(id, this.defaultQuitGroup));
    }
}