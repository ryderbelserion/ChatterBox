package com.ryderbelserion.chatterbox.paper.loader;

import com.ryderbelserion.chatterbox.common.loader.LibraryManager;
import com.ryderbelserion.masher.loader.enums.PlatformType;
import java.nio.file.Path;

public class PaperLibraryManager extends LibraryManager {

    public PaperLibraryManager(final Path path, final Object plugin) {
        super(path, plugin);
    }

    @Override
    public PlatformType getType() {
        return PlatformType.paper;
    }
}