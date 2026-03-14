package com.narsyn.everycompxycraft;

import net.mehvahdjukaar.every_compat.api.EveryCompatAPI;
import net.mehvahdjukaar.stone_zone.modules.chipped.ChippedModule;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import tv.soaryn.xycraft.api.content.XyCraftColors;
import tv.soaryn.xycraft.core.content.BlockContent;
import tv.soaryn.xycraft.core.content.blocks.ColoredBlock;
import tv.soaryn.xycraft.core.content.builder.ContentMap;
import tv.soaryn.xycraft.core.datagen.BlockModelType;
import tv.soaryn.xycraft.override.content.OverrideCreativeTab;
import tv.soaryn.xycraft.override.content.registries.OverrideContent;

import java.util.EnumMap;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(EveryCompatXyCraft.MODID)
public class EveryCompatXyCraft {
    public static final String MODID = "everycompxycraft";
    public static final Logger LOGGER = LogUtils.getLogger();
    public EveryCompatXyCraft(IEventBus modEventBus, ModContainer modContainer) {
        EveryCompatAPI.addIfLoaded("xycraft_world", ()->EveryCompatXyCraftWorldModule.class);
    }
}
