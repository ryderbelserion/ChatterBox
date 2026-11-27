package com.ryderbelserion.chatterbox.api.configs.types.traffic;

import org.jspecify.annotations.NullMarked;
import org.spongepowered.configurate.CommentedConfigurationNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@NullMarked
public final class TrafficConfig {

    private final TrafficGroup defaultJoinGroup;
    private final boolean isJoinModuleEnabled;

    private final TrafficGroup defaultQuitGroup;
    private final boolean isQuitModuleEnabled;

    private final Map<String, TrafficGroup> entry = new HashMap<>();
    private final Map<String, TrafficGroup> exit = new HashMap<>();

    public TrafficConfig(final CommentedConfigurationNode configuration) {
        this.isJoinModuleEnabled = configuration.node("join-message", "toggle").getBoolean(false);

        this.defaultJoinGroup = new TrafficGroup(
                configuration.node("join-message"),
                "<dark_gray>[<green>+</green>]</dark_gray> {player}",
                "Player has joined!",
                "{player}",
                true
        );

        this.isQuitModuleEnabled = configuration.node("join-message", "toggle").getBoolean(false);

        this.defaultQuitGroup = new TrafficGroup(
                configuration.node("quit-message"),
                "<dark_gray>[<green>-</green>]</dark_gray> {player}",
                "Player has left!",
                "{player}",
                true
        );

        processGroups(configuration.node("quit-message").node("groups"), false,
                "<dark_gray>[<yellow>-</yellow>]</dark_gray> {player}", "The owner has left!", "{player}");
        processGroups(configuration.node("join-message").node("groups"), true,
                "<dark_gray>[<yellow>+</yellow>]</dark_gray> {player}", "<dark_gray>[<yellow>+</yellow>]</dark_gray> {player}", "{player}");
    }

    public void processGroups(final CommentedConfigurationNode config, final boolean isEntry,
                              final String output, final String header, final String footer) {
        for (final Map.Entry<Object, CommentedConfigurationNode> index : config.childrenMap().entrySet()) {
            final CommentedConfigurationNode child = index.getValue();
            final String id = index.getKey().toString();

            System.out.println("Id: %s".formatted(id));

            System.out.println("Child: %s".formatted(child.path()));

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

    public boolean hasJoinGroup(final String id) {
        return this.entry.containsKey(id);
    }

    public Optional<TrafficGroup> getExitGroup(final String id) {
        return Optional.of(this.exit.getOrDefault(id, this.defaultQuitGroup));
    }

    public boolean hasExitGroup(final String id) {
        return this.exit.containsKey(id);
    }

    public boolean isJoinModuleEnabled() {
        return this.isJoinModuleEnabled;
    }

    public boolean isQuitModuleEnabled() {
        return this.isQuitModuleEnabled;
    }
}