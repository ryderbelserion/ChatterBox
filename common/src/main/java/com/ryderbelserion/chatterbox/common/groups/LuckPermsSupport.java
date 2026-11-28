package com.ryderbelserion.chatterbox.common.groups;

import com.ryderbelserion.chatterbox.api.constants.Support;
import com.ryderbelserion.chatterbox.api.enums.server.ServerPlatform;
import com.ryderbelserion.fusion.kyori.api.mods.objects.Mod;
import org.jspecify.annotations.NonNull;

public class LuckPermsSupport extends Mod {

    public LuckPermsSupport(@NonNull final ServerPlatform platform) {
        super(platform == ServerPlatform.HYTALE ? Support.luckperms_hytale : Support.luckperms_minecraft);
    }
}