package com.ryderbelserion.chatterbox.api.storage;

import org.jetbrains.annotations.ApiStatus;
import java.util.UUID;

@ApiStatus.Internal
public abstract class AbstractUserHolder {

    public abstract void removeUser(final UUID uuid);

    public abstract void addUser(final UUID uuid);

    public abstract boolean hasUser(final UUID uuid);

}