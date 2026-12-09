package com.github.getchoo.smoothboot.fabric;

import com.github.getchoo.smoothboot.SmoothBoot;
import net.fabricmc.api.ModInitializer;

public class SmoothBootFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        SmoothBoot.ensureConfig();
    }
}
