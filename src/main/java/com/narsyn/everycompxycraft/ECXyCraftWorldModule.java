package com.narsyn.everycompxycraft;

import net.mehvahdjukaar.every_compat.api.RenderLayer;
import net.mehvahdjukaar.every_compat.api.SimpleEntrySet;
import net.mehvahdjukaar.moonlight.api.resources.pack.ResourceGenTask;
import net.mehvahdjukaar.moonlight.api.set.BlockType;
import net.mehvahdjukaar.moonlight.api.util.Utils;
import net.mehvahdjukaar.stone_zone.api.StoneZoneEntrySet;
import net.mehvahdjukaar.stone_zone.api.StoneZoneModule;
import net.mehvahdjukaar.stone_zone.api.set.stone.StoneType;
import net.mehvahdjukaar.stone_zone.api.set.stone.StoneTypeRegistry;
import net.mehvahdjukaar.stone_zone.api.set.stone.VanillaStoneTypes;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;
import tv.soaryn.xycraft.api.content.XyCraftColors;
import tv.soaryn.xycraft.core.content.blocks.ColoredBlock;
import tv.soaryn.xycraft.core.content.blocks.IColoredBlock;
import tv.soaryn.xycraft.core.content.blocks.ImmortalStoneBlock;
import tv.soaryn.xycraft.core.content.blocks.PillarColoredBlock;

import java.util.List;
import java.util.function.Consumer;

public class ECXyCraftWorldModule extends StoneZoneModule {
    ResourceLocation tab = modRes("xycraft_world_tab");
    public final SimpleEntrySet<StoneType, Block> tiles;
    public final SimpleEntrySet<StoneType, Block> tiles_cloud_blue;
    public final SimpleEntrySet<StoneType, Block> tiles_cloud_green;
    public final SimpleEntrySet<StoneType, Block> tiles_cloud_red;
    public final SimpleEntrySet<StoneType, Block> tiles_cloud_light;
    public final SimpleEntrySet<StoneType, Block> tiles_cloud_dark;
    public final SimpleEntrySet<StoneType, Block> pillar_blue;
    public final SimpleEntrySet<StoneType, Block> pillar_green;
    public final SimpleEntrySet<StoneType, Block> pillar_red;
    public final SimpleEntrySet<StoneType, Block> pillar_light;
    public final SimpleEntrySet<StoneType, Block> pillar_dark;
    public final SimpleEntrySet<StoneType, Block> trim_blue;
    public final SimpleEntrySet<StoneType, Block> trim_green;
    public final SimpleEntrySet<StoneType, Block> trim_red;
    public final SimpleEntrySet<StoneType, Block> trim_dark;
    public final SimpleEntrySet<StoneType, Block> trim_light;
    public final SimpleEntrySet<StoneType, Block> immortal_blue;
    public final SimpleEntrySet<StoneType, Block> immortal_green;
    public final SimpleEntrySet<StoneType, Block> immortal_red;
    public final SimpleEntrySet<StoneType, Block> immortal_dark;
    public final SimpleEntrySet<StoneType, Block> immortal_light;
    public final SimpleEntrySet<StoneType, Block> rajan;

    private final List<String> allowVanillaTypes = List.of("_tiles",
            "_tiles_cloud_blue","_tiles_cloud_green","tiles_cloud_red","tiles_cloud_dark", "_tiles_cloud_light",
            "_pillar_blue","_pilar_green","_pillar_red","_pillar_dark","_pillar_light",
            "_trim_blue","_trim_green","_trim_red","_trim_dark","_trim_light",
            "_rajan");
    private final List<String> colorEndings=List.of("_blue","_green","_red","_dark","_light");
    public ECXyCraftWorldModule(String modId) {
        super(modId, "xcw");
        tiles = StoneZoneEntrySet.of(StoneType.class,"tiles",
                        getModBlock("kivi_tiles"), () -> StoneTypeRegistry.INSTANCE.get(modRes("kivi")),
                        stoneType -> new Block(Utils.copyPropertySafe(stoneType.stone))
                )
                .addTexture(modRes("block/kivi_tiles"))
                .setTabKey(tab)
                .build();
        tiles_cloud_blue = StoneZoneEntrySet.of(StoneType.class,"tiles_cloud_blue",
                getModBlock("kivi_tiles_cloud_blue"), () -> StoneTypeRegistry.INSTANCE.get(modRes("kivi")),
                stoneType -> new ColoredBlock(XyCraftColors.Blue,Utils.copyPropertySafe(stoneType.stone))
        )
                .setRenderType(RenderLayer.CUTOUT)
                .addTexture(modRes("block/kivi_tiles_cloud"))
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .build();
        tiles_cloud_green = StoneZoneEntrySet.of(StoneType.class,"tiles_cloud_green",
                        getModBlock("kivi_tiles_cloud_green"), () -> StoneTypeRegistry.INSTANCE.get(modRes("kivi")),
                        stoneType -> new ColoredBlock(XyCraftColors.Green,Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .build();
        tiles_cloud_red = StoneZoneEntrySet.of(StoneType.class,"tiles_cloud_red",
                        getModBlock("kivi_tiles_cloud_red"), () -> StoneTypeRegistry.INSTANCE.get(modRes("kivi")),
                        stoneType -> new ColoredBlock(XyCraftColors.Red,Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .build();
        tiles_cloud_dark = StoneZoneEntrySet.of(StoneType.class,"tiles_cloud_dark",
                        getModBlock("kivi_tiles_cloud_dark"), () -> StoneTypeRegistry.INSTANCE.get(modRes("kivi")),
                        stoneType -> new ColoredBlock(XyCraftColors.Dark,Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .build();
        tiles_cloud_light = StoneZoneEntrySet.of(StoneType.class,
                        "tiles_cloud_light",
                        getModBlock("kivi_tiles_cloud_light"),
                        () -> StoneTypeRegistry.INSTANCE.get(modRes("kivi")),
                        stoneType -> new ColoredBlock(XyCraftColors.Light,Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .build();
        pillar_blue = StoneZoneEntrySet.of(StoneType.class,"pillar_blue",
                        getModBlock("kivi_pillar_blue"), () -> StoneTypeRegistry.INSTANCE.get(modRes("kivi")),
                        stoneType -> new PillarColoredBlock(XyCraftColors.Blue,Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTexture(modRes("block/kivi_pillar"))
                .addTexture(modRes("block/kivi_pillar_top"))
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .build();
        pillar_green = StoneZoneEntrySet.of(StoneType.class,"pillar_green",
                        getModBlock("kivi_pillar_green"), () -> StoneTypeRegistry.INSTANCE.get(modRes("kivi")),
                        stoneType -> new PillarColoredBlock(XyCraftColors.Green,Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .build();
        pillar_red = StoneZoneEntrySet.of(StoneType.class,"pillar_red",
                        getModBlock("kivi_pillar_red"), () -> StoneTypeRegistry.INSTANCE.get(modRes("kivi")),
                        stoneType -> new PillarColoredBlock(XyCraftColors.Red,Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .build();
        pillar_dark = StoneZoneEntrySet.of(StoneType.class,"pillar_dark",
                        getModBlock("kivi_pillar_dark"), () -> StoneTypeRegistry.INSTANCE.get(modRes("kivi")),
                        stoneType -> new PillarColoredBlock(XyCraftColors.Dark,Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .build();
        pillar_light = StoneZoneEntrySet.of(StoneType.class,
                        "pillar_light",
                        getModBlock("kivi_pillar_light"),
                        () -> StoneTypeRegistry.INSTANCE.get(modRes("kivi")),
                        stoneType -> new PillarColoredBlock(XyCraftColors.Light,Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .build();
        trim_blue = StoneZoneEntrySet.of(StoneType.class,"trim_blue",
                        getModBlock("kivi_trim_blue"), () -> StoneTypeRegistry.INSTANCE.get(modRes("kivi")),
                        stoneType -> new ColoredBlock(XyCraftColors.Blue,Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTexture(modRes("block/connected/kivi_trim"))
                .addTexture(modRes("block/connected/kivi_trim_single"))
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .build();
        trim_green = StoneZoneEntrySet.of(StoneType.class,"trim_green",
                        getModBlock("kivi_trim_green"), () -> StoneTypeRegistry.INSTANCE.get(modRes("kivi")),
                        stoneType -> new ColoredBlock(XyCraftColors.Green,Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .build();
        trim_red = StoneZoneEntrySet.of(StoneType.class,"trim_red",
                        getModBlock("kivi_trim_red"), () -> StoneTypeRegistry.INSTANCE.get(modRes("kivi")),
                        stoneType -> new ColoredBlock(XyCraftColors.Red,Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .build();
        trim_dark = StoneZoneEntrySet.of(StoneType.class,"trim_dark",
                        getModBlock("kivi_trim_dark"), () -> StoneTypeRegistry.INSTANCE.get(modRes("kivi")),
                        stoneType -> new ColoredBlock(XyCraftColors.Dark,Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .build();
        trim_light = StoneZoneEntrySet.of(StoneType.class,
                        "trim_light",
                        getModBlock("kivi_trim_light"), () -> StoneTypeRegistry.INSTANCE.get(modRes("kivi")),
                        stoneType -> new ColoredBlock(XyCraftColors.Light,Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .build();
        rajan = StoneZoneEntrySet.of(StoneType.class,"rajan",
                        getModBlock("kivi_rajan"), () -> StoneTypeRegistry.INSTANCE.get(modRes("kivi")),
                        stoneType -> new Block(Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTexture(modRes("block/connected/kivi_rajan"))
                .addTexture(modRes("block/connected/kivi_rajan_single"))
                .setTabKey(tab)
                .build();
        immortal_blue = StoneZoneEntrySet.of(StoneType.class,"blue","immortal",
                        getModBlock("immortal_stone_blue"), () -> VanillaStoneTypes.STONE,
                        stoneType -> new ImmortalStone(XyCraftColors.Blue, Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTexture(modRes("block/connected/immortal_stone"))
                .addTexture(modRes("block/connected/immortal_stone_single"))
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .copyParentDrop()
                .build();
        immortal_green = StoneZoneEntrySet.of(StoneType.class,"green","immortal",
                        getModBlock("immortal_stone_green"), () -> VanillaStoneTypes.STONE,
                        stoneType -> new ImmortalStone(XyCraftColors.Green, Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .copyParentDrop()
                .build();
        immortal_red = StoneZoneEntrySet.of(StoneType.class,"red","immortal",
                        getModBlock("immortal_stone_red"), () -> VanillaStoneTypes.STONE,
                        stoneType -> new ImmortalStone(XyCraftColors.Red, Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .copyParentDrop()
                .build();
        immortal_dark = StoneZoneEntrySet.of(StoneType.class,
                        "dark","immortal",
                        getModBlock("immortal_stone_dark"), () -> VanillaStoneTypes.STONE,
                        stoneType -> new ImmortalStone(XyCraftColors.Dark, Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .copyParentDrop()
                .build();
        immortal_light = StoneZoneEntrySet.of(StoneType.class,
                        "light","immortal",
                        getModBlock("immortal_stone_light"),
                        () -> VanillaStoneTypes.STONE,
                        stoneType -> new ImmortalStone(XyCraftColors.Light, Utils.copyPropertySafe(stoneType.stone))
                )
                .setRenderType(RenderLayer.CUTOUT)
                .addTag(modRes("colored_clouds"), Registries.BLOCK)
                .setTabKey(tab)
                .copyParentDrop()
                .build();
        this.addEntry(tiles);
        this.addEntry(tiles_cloud_blue);
        this.addEntry(tiles_cloud_green);
        this.addEntry(tiles_cloud_red);
        this.addEntry(tiles_cloud_dark);
        this.addEntry(tiles_cloud_light);
        this.addEntry(pillar_blue);
        this.addEntry(pillar_green);
        this.addEntry(pillar_red);
        this.addEntry(pillar_dark);
        this.addEntry(pillar_light);
        this.addEntry(trim_blue);
        this.addEntry(trim_green);
        this.addEntry(trim_red);
        this.addEntry(trim_dark);
        this.addEntry(trim_light);
        this.addEntry(immortal_blue);
        this.addEntry(immortal_green);
        this.addEntry(immortal_red);
        this.addEntry(immortal_dark);
        this.addEntry(immortal_light);
        this.addEntry(rajan);
    }
    @Override
    public void addDynamicClientResources(Consumer<ResourceGenTask> executor) {
        super.addDynamicClientResources(executor);
        xyColors(tiles_cloud_blue);
        xyColors(tiles_cloud_red);
        xyColors(tiles_cloud_green);
        xyColors(tiles_cloud_light);
        xyColors(tiles_cloud_dark);
        xyColors(pillar_blue);
        xyColors(pillar_red);
        xyColors(pillar_green);
        xyColors(pillar_light);
        xyColors(pillar_dark);
        xyColors(trim_blue);
        xyColors(trim_green);
        xyColors(trim_red);
        xyColors(trim_dark);
        xyColors(trim_light);
        xyColors(immortal_blue);
        xyColors(immortal_green);
        xyColors(immortal_red);
        xyColors(immortal_dark);
        xyColors(immortal_light);
    }
    public void xyColors(@NotNull SimpleEntrySet<StoneType, Block> entrySet){
        entrySet.blocks.forEach((stoneType,block)->{
            Minecraft.getInstance().getBlockColors().register(
                    (state, level, pos, tintIndex)->
                            ((IColoredBlock)state.getBlock()).getColorOfBlock(state, level, pos, tintIndex),block);
            Minecraft.getInstance().getItemColors().register(
                    (stack, tintIndex) -> ((IColoredBlock)((BlockItem)stack.getItem()).getBlock()).getColorOfItem(stack, tintIndex), block.asItem());
        });
    }
    private static class ImmortalStone extends ImmortalStoneBlock{
        protected ImmortalStone(XyCraftColors color, Properties props) {
            super(color, props.strength(Blocks.OBSIDIAN.defaultDestroyTime() / 3.0F, 9001.0F));
        }
    }
    @Override
    public boolean isEntryAlreadyRegistered(String entrySetId, ResourceLocation blockId, BlockType blockType, Registry<?> registry) {
        String blockName = blockId.toString();
        blockName=blockName.substring(blockName.lastIndexOf("/")+1);
        ECXyCraft.LOGGER.info("{} type is {}",blockName, blockType.toString());
        if(blockType.getId().toString().endsWith("kivi")) return true;
        else if((blockName.startsWith("immortal_") && colorEndings.stream().anyMatch(blockName::endsWith)) || allowVanillaTypes.stream().anyMatch(blockName::endsWith)){
            return false;
        }else{
            return super.isEntryAlreadyRegistered(entrySetId,blockId,blockType,registry);
        }
    }
}
