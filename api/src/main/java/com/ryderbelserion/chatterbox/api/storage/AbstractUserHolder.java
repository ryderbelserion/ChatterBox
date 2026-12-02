package com.ryderbelserion.chatterbox.api.storage;

import com.ryderbelserion.chatterbox.api.adapters.AbstractSenderAdapter;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public abstract class AbstractUserHolder {

    public abstract void populate(final AbstractSenderAdapter user);

    public abstract void removeUser(final AbstractSenderAdapter user);

    public abstract void addUser(final AbstractSenderAdapter user);

    public abstract boolean hasUser(final AbstractSenderAdapter user);

}