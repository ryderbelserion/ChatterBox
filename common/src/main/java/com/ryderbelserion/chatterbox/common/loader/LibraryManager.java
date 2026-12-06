package com.ryderbelserion.chatterbox.common.loader;

import com.ryderbelserion.chatterbox.common.loader.enums.LibraryEnum;
import com.ryderbelserion.masher.loader.MasherLoader;
import com.ryderbelserion.masher.loader.enums.PlatformType;
import com.ryderbelserion.masher.loader.interfaces.AbstractMasherLoader;
import com.ryderbelserion.masher.loader.objects.RemoteRepository;
import com.ryderbelserion.masher.loader.objects.reflection.CustomPathAppender;
import com.ryderbelserion.masher.loader.objects.reflection.types.ClassPathAppender;
import java.nio.file.Path;
import java.util.List;

public abstract class LibraryManager implements AbstractMasherLoader {

    private final ClassPathAppender appender;
    private final Object plugin;
    private final Path cache;
    private final Path path;

    public LibraryManager(final Path path, final Object plugin) {
        this.appender = switch (getType()) {
            case velocity -> null;
            case generic, paper -> new CustomPathAppender(getClass().getClassLoader());
        };

        this.path = path;
        this.cache = this.path.resolve(".libs");

        this.plugin = plugin;
    }

    public void init() {
        final MasherLoader loader = new MasherLoader(this, this.plugin);

        loader.init();

        loader.addRepository(RemoteRepository.builder("default", "https://repo.crazycrew.us/releases/", "crazycrew-releases").build());
        loader.addRepository(RemoteRepository.builder("lucko", "https://libraries.luckperms.net/", "luckperms").build());

        final PlatformType type = getType();

        for (final LibraryEnum index : LibraryEnum.values()) {
            final List<PlatformType> types = index.getTypes();

            if (!types.contains(type)) { // do not load dependencies not meant for a specific platform.
                continue;
            }

            loader.addDependency(index.getDependency());
        }

        loader.load();
    }

    @Override
    public ClassPathAppender getAppender() {
        return this.appender;
    }

    @Override
    public Path getParent() {
        return this.path;
    }

    @Override
    public Path getCache() {
        return this.cache;
    }

    @Override
    public String getUserAgent() {
        return "chatterbox";
    }
}