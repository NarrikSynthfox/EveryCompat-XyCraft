package com.narsyn.everycompxycraft;

import net.mehvahdjukaar.every_compat.api.SimpleEntrySet;
import net.mehvahdjukaar.moonlight.api.util.Utils;
import net.mehvahdjukaar.stone_zone.api.StonePaletteStrategies;
import net.mehvahdjukaar.stone_zone.api.StoneZoneModule;
import net.mehvahdjukaar.stone_zone.api.set.stone.StoneType;
import net.mehvahdjukaar.stone_zone.api.set.stone.VanillaStoneTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;

public class ECXyCraftChippedModule extends StoneZoneModule {
    public final SimpleEntrySet<StoneType, Block> bricks;
    public ECXyCraftChippedModule(String modId) {
        super(modId, "xcch");
        ResourceLocation tab = modRes("main");
        bricks = XyCloudMaskEntrySet.of(StoneType.class, "bricks",
                        getModBlock("andesite_bricks"), () -> VanillaStoneTypes.ANDESITE,
                        stoneType -> new Block(Utils.copyPropertySafe(stoneType.stone))
                )
                .addTexture(modRes("block/andesite/andesite_bricks"), StonePaletteStrategies.BRICKS_STANDARD)
                .addTag(BlockTags.MINEABLE_WITH_PICKAXE, Registries.BLOCK)
                .setTabKey(tab)
                .build();
        this.addEntry(bricks);
    }
}
