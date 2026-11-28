package com.ryderbelserion.chatterbox.api.registry;

import com.ryderbelserion.chatterbox.api.adapters.AbstractSenderAdapter;
import com.ryderbelserion.fusion.kyori.FusionKyori;
import org.jspecify.annotations.NonNull;
import java.util.Optional;
import java.util.UUID;

public interface AbstractUserRegistry<C, S, A extends AbstractSenderAdapter<C, S, F>, F extends FusionKyori<S>> {

    Optional<A> getUser(@NonNull final UUID uuid);

    A removeUser(@NonNull final UUID uuid);

    A addUser(@NonNull final S player);

    A getConsole();

    void init();

}