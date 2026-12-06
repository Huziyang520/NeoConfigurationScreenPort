/*
 * Copyright (c) 2026 Huziyang520
 * SPDX-License-Identifier: MPL-2.0
 */

package com.huziyang.neoconfigurationscreenport.forge;

import com.huziyang.neoconfigurationscreenport.ConfigScreenPort;
import com.huziyang.neoconfigurationscreenport.ConfigScreenPortConfig;
import com.huziyang.neoconfigurationscreenport.internal.ModLists;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(ConfigScreenPort.MOD_ID)
public final class ConfigScreenPortForge {

    public ConfigScreenPortForge() {
        ModLists.install(new ForgeModLists());
        ModLoadingContext.get().registerConfig(ModConfig.Type.CLIENT, ConfigScreenPortConfig.CLIENT_SPEC);
        // Neo Configuration Screen Port: the screen is client only, and 1.20.1 cannot declare that in mods.toml,
        // so a dedicated server must not touch the client screen factory
        if (FMLEnvironment.dist == Dist.CLIENT) {
            ConfigScreenRegistration.register(ConfigScreenPort.MOD_ID);
        }
    }
}
