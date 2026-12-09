package com.github.getchoo.smoothboot.neoforge;

import com.github.getchoo.smoothboot.SmoothBoot;
import net.neoforged.fml.common.Mod;

@Mod(SmoothBoot.MOD_ID)
public class SmoothBootNeoForge {
    public SmoothBootNeoForge() {
        SmoothBoot.ensureConfig();
        Thread.currentThread().setPriority(SmoothBoot.config.threadPriority.game);
        SmoothBoot.LOGGER.debug("Initialized NeoForge game thread priority");
    }
}
