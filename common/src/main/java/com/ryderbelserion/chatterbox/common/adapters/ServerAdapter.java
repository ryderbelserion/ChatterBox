package com.ryderbelserion.chatterbox.common.adapters;

import com.ryderbelserion.chatterbox.api.adapters.AbstractServerAdapter;
import com.ryderbelserion.chatterbox.api.enums.server.ServerState;
import org.jspecify.annotations.NonNull;
import java.util.ArrayList;
import java.util.List;

public class ServerAdapter implements AbstractServerAdapter {

    private final List<ServerState> states = new ArrayList<>();

    @Override
    public boolean hasState(@NonNull final ServerState state) {
        return this.states.contains(state);
    }

    @Override
    public void removeState(@NonNull final ServerState state) {
        this.states.remove(state);
    }

    @Override
    public void addState(@NonNull final ServerState state) {
        this.states.add(state);
    }
}