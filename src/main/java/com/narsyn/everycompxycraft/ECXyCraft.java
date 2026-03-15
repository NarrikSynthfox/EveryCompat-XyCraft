package com.narsyn.everycompxycraft;

import net.mehvahdjukaar.every_compat.api.EveryCompatAPI;
import net.neoforged.fml.ModList;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(ECXyCraft.MODID)
public class ECXyCraft {
    public static final String MODID = "everycompxycraft";
    public static final Logger LOGGER = LogUtils.getLogger();
    public ECXyCraft(IEventBus modEventBus, ModContainer modContainer) {
        EveryCompatAPI.addIfLoaded("xycraft_world", ()-> ECXyCraftWorldModule.class);
        EveryCompatAPI.addIfLoaded("chipped", ()-> ECXyCraftChippedModule.class);
    }
}
