package com.ryderbelserion.chatterbox.api.storage;

import com.ryderbelserion.chatterbox.api.adapters.AbstractServerAdapter;
import com.ryderbelserion.chatterbox.api.enums.ResultKey;
import java.util.Optional;

public interface AbstractServerHolder {

    <T extends AbstractServerAdapter> Optional<T> getServerData(final String serverName);
    
    <T extends AbstractServerAdapter> T getServerData();

    ResultKey updateServerMuteStatus(final String serverName, final int isMuted);

    boolean hasServerData(final String serverName);

    void addServerData(final String serverName);

}