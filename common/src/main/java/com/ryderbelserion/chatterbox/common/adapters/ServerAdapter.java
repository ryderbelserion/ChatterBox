package com.ryderbelserion.chatterbox.common.adapters;

import com.ryderbelserion.chatterbox.api.adapters.AbstractServerAdapter;
import com.ryderbelserion.chatterbox.api.enums.server.ServerState;
import org.jspecify.annotations.NullMarked;
import java.util.ArrayList;
import java.util.List;

@NullMarked
public final class ServerAdapter extends AbstractServerAdapter {

    private final List<ServerState> states = new ArrayList<>(ServerState.values().length);

    private final String serverName;
    private int isMuted;

    public ServerAdapter(final String serverName, final int isMuted) {
        this.serverName = serverName;
        this.isMuted = isMuted;
    }

    @Override
    public boolean hasState(final ServerState state) {
        return this.states.contains(state);
    }

    @Override
    public void removeState(final ServerState state) {
        this.states.remove(state);
    }

    @Override
    public void addState(final ServerState state) {
        this.states.add(state);
    }

    @Override
    public String getServerName() { // good for placeholders.
        return this.serverName;
    }

    @Override
    public boolean isMuted() { // 1 is muted, 0 is not.
        return this.isMuted == 1;
    }

    @Override
    public void setMuted(int isMuted) {
        this.isMuted = isMuted;

        if (isMuted()) {
            addState(ServerState.chat_muted);
        } else {
            removeState(ServerState.chat_muted);
        }
    }
}