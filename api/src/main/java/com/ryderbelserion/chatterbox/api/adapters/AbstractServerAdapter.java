package com.ryderbelserion.chatterbox.api.adapters;

import com.ryderbelserion.chatterbox.api.enums.server.ServerState;
import org.jspecify.annotations.NullMarked;

@NullMarked
public abstract class AbstractServerAdapter {

    public abstract boolean hasState(final ServerState state);

    public abstract void removeState(final ServerState state);

    public abstract void addState(final ServerState state);

    public abstract String getServerName();

    public abstract boolean isMuted();

    public abstract void setMuted(final int isMuted);

}