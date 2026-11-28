package com.ryderbelserion.chatterbox.common.storage.impl;

import com.ryderbelserion.chatterbox.api.storage.AbstractServerHolder;
import com.ryderbelserion.chatterbox.api.storage.AbstractUserHolder;
import org.jspecify.annotations.NullMarked;
import java.sql.Connection;
import java.sql.SQLException;

@NullMarked
public abstract class ConnectionFactory extends AbstractUserHolder implements AbstractServerHolder {

    public abstract Connection getConnection() throws SQLException;

    public abstract String getServerName();

    public abstract String getImpl();

    public abstract void init();

    public abstract void stop();

    public abstract void save();

    public abstract int queryTimeout();

    public abstract int timeout();

    public boolean tableExists(final String table) {
        return true;
    }
}