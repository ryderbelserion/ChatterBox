package com.ryderbelserion.chatterbox.velocity.loader;

import com.ryderbelserion.chatterbox.common.loader.LibraryManager;
import com.ryderbelserion.chatterbox.velocity.ChatterBox;
import com.ryderbelserion.masher.loader.enums.PlatformType;
import java.nio.file.Path;

public class VelocityLibraryManager extends LibraryManager {

    public VelocityLibraryManager(final Path path, final ChatterBox plugin) {
        super(path, plugin);
    }

    @Override
    public PlatformType getType() {
        return PlatformType.velocity;
    }
}