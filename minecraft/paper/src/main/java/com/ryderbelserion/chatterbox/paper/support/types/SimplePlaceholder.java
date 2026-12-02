package com.ryderbelserion.chatterbox.paper.support.types;

import com.ryderbelserion.chatterbox.paper.ChatterBox;
import com.ryderbelserion.chatterbox.paper.api.ChatterBoxPaper;
import com.ryderbelserion.chatterbox.paper.api.registry.adapters.PaperUserAdapter;
import com.ryderbelserion.chatterbox.paper.support.api.AbstractPlaceholder;
import org.jspecify.annotations.NullMarked;
import java.util.Optional;
import java.util.UUID;

@NullMarked
public final class SimplePlaceholder implements AbstractPlaceholder {

    private final ChatterBox plugin = ChatterBox.getInstance();

    private final ChatterBoxPaper platform = this.plugin.getPlatform();

    private final UUID uuid;

    public SimplePlaceholder(final UUID uuid) {
        this.uuid = uuid;
    }

    @Override
    public Optional<String> get(final String placeholder) {
        final PaperUserAdapter user = this.platform.getSenderAdapter(this.uuid);

        switch (placeholder) {
            case "user_creation_date" -> {
                return Optional.of(user.getCreationDate());
            }

            case "user_timezone" -> {
                return Optional.of(user.getTimezone().toString());
            }
        }

        final String[] index = placeholder.split("_");

        if (index.length == 0) {
            return Optional.empty();
        }

        //todo() other placeholders

        return Optional.empty();
    }
}