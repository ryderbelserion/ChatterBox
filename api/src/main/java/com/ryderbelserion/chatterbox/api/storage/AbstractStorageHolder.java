package com.ryderbelserion.chatterbox.api.storage;

import org.jetbrains.annotations.ApiStatus;
import java.sql.Connection;

public abstract class AbstractStorageHolder extends AbstractUserHolder implements AbstractServerHolder {

    @ApiStatus.Internal
    protected abstract Connection getConnection();

    public abstract AbstractStorageHolder init();

    public abstract AbstractStorageHolder save();

    public abstract AbstractStorageHolder stop();
}