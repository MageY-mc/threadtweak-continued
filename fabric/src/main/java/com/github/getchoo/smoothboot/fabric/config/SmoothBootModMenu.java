package com.github.getchoo.smoothboot.fabric.config;

import com.github.getchoo.smoothboot.config.ConfigHandler;
import com.mojang.blaze3d.Blaze3D;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class SmoothBootModMenu implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> new Screen(Component.empty()) {
            @Override
            protected void init() {
                Blaze3D.openPath(ConfigHandler.getConfigPath());
                if (this.minecraft != null) {
                    this.minecraft.gui.setScreen(parent);
                }
            }
        };
    }
}
