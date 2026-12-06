package com.ryderbelserion.chatterbox.velocity.loader;

import com.ryderbelserion.chatterbox.common.loader.LibraryManager;
import com.ryderbelserion.masher.loader.enums.PlatformType;
import java.nio.file.Path;

public class VelocityLibraryManager extends LibraryManager {

    public VelocityLibraryManager(final Path path, final Object plugin) {
        super(path, plugin);
    }

    @Override
    public PlatformType getType() {
        return PlatformType.velocity;
    }
}