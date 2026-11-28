package com.ryderbelserion.chatterbox.common.adapters.filter.types;

import com.ryderbelserion.chatterbox.common.adapters.filter.FilterAdapter;
import com.ryderbelserion.chatterbox.api.configs.types.FilterConfig;
import org.apache.logging.log4j.Level;
import org.jspecify.annotations.NonNull;

public class SimpleFilterAdapter extends FilterAdapter {

    private final String[] values;

    public SimpleFilterAdapter(@NonNull final FilterConfig config) {
        super(config.getLevel().intLevel());

        this.values = config.getMessages().toArray(new String[0]);
    }

    @Override
    protected Result execute(@NonNull final String message, @NonNull final Level level) {
        if (level.intLevel() > this.minimumLevel) {
            return Result.DENY;
        }

        for (String value : this.values) {
            if (message.contains(value)) {
                return Result.DENY;
            }
        }

        return Result.NEUTRAL;
    }
}