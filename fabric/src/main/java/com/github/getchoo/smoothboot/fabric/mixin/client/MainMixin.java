package com.github.getchoo.smoothboot.fabric.mixin.client;

import com.github.getchoo.smoothboot.SmoothBoot;
import net.minecraft.client.main.Main;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Main.class)
public abstract class MainMixin {
    @Inject(method = "main", at = @At("HEAD"), remap = false)
    private static void onMain(CallbackInfo ci) {
        SmoothBoot.ensureConfig();
        Thread.currentThread().setPriority(SmoothBoot.config.threadPriority.game);
        SmoothBoot.LOGGER.debug("Initialized client game thread");
    }
}
