package com.narsyn.everycompxycraft;

import net.mehvahdjukaar.every_compat.api.PaletteStrategy;
import net.mehvahdjukaar.every_compat.api.SimpleEntrySet;
import net.mehvahdjukaar.every_compat.api.SimpleModule;
import net.mehvahdjukaar.every_compat.api.TabAddMode;
import net.mehvahdjukaar.every_compat.misc.ExtraModelConfiguration;
import net.mehvahdjukaar.moonlight.api.platform.ClientHelper;
import net.mehvahdjukaar.moonlight.api.resources.BlockTypeResTransformer;
import net.mehvahdjukaar.moonlight.api.set.BlockType;
import net.mehvahdjukaar.stone_zone.api.StoneZoneEntrySet;
import net.mehvahdjukaar.stone_zone.misc.CompatSpritesHelper;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import org.apache.commons.lang3.function.TriFunction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.*;

import static net.mehvahdjukaar.stone_zone.api.set.VanillaRockChildKeys.*;
import static net.mehvahdjukaar.stone_zone.api.set.stone.VanillaStoneChildKeys.STONE;
import static net.mehvahdjukaar.stone_zone.misc.ResourcesUtils.getChildModelId;

public class XyCloudMaskEntrySet<T extends BlockType, B extends Block> extends StoneZoneEntrySet<T, B> {
    protected XyCloudMaskEntrySet(Class<T> type, String name, @Nullable String prefix, Function<T, B> blockSupplier, Supplier<B> baseBlock, Supplier<T> baseType, @NotNull Supplier<ResourceKey<CreativeModeTab>> tab, TabAddMode tabMode, SimpleEntrySet.LootTableMode lootMode, @Nullable TriFunction<T, B, Item.Properties, Item> itemFactory, @Nullable SimpleEntrySet.@Nullable ITileHolder tileFactory, @Nullable Object renderType, @Nullable BiFunction<T, ResourceManager, PaletteStrategy.PaletteAndAnimation> paletteSupplier, @Nullable Consumer<BlockTypeResTransformer<T>> extraTransform, boolean mergedPalette, boolean copyTint, Predicate<T> condition, ExtraModelConfiguration extraModelConfig) {
        super(type, name, prefix, blockSupplier, baseBlock, baseType, tab, tabMode, lootMode, itemFactory, tileFactory, renderType, paletteSupplier, extraTransform, mergedPalette, copyTint, condition, extraModelConfig);
    }

    @Override
    protected BlockTypeResTransformer<T> makeModelTransformer(SimpleModule module, ResourceManager manager) {
        String oldTypeName = baseType.get().getTypeName();
        BlockTypeResTransformer<T> modelTransformer = BlockTypeResTransformer.<T>create(module.getModId(), manager)
                .setIDModifier((s, blockId, blockType) -> {
                            ECXyCraft.LOGGER.info("Model Transformer running for {}",blockId.toString());
                            return BlockTypeResTransformer.replaceFullGenericType(s, blockType, blockId, oldTypeName, null, 2);
                        }
                )
                .addModifier((s, blockId, blockType) -> {
                    ECXyCraft.LOGGER.info(s);
                    return s;
                });

        return modelTransformer;
    }

    @Override
    protected BlockTypeResTransformer<T> makeBlockStateTransformer(SimpleModule module, ResourceManager manager) {
        String oldTypeName = baseType.get().getTypeName();
        return BlockTypeResTransformer.<T>create(module.getModId(), manager)
                .addModifier((s, blockId, blockType) -> {
                    BlockTypeResTransformer.replaceFullGenericType(s, blockType, blockId, oldTypeName, module.getModId(), "block");
                    return s;
                })
                .replaceWithTextureFromChild("minecraft:block/"+oldTypeName, STONE)
                .replaceWithTextureFromChild("minecraft:block/polished_"+oldTypeName, POLISHED)
                .addModifier((s, blockId, stoneType) ->
                        s.replace("minecraft:block/" + oldTypeName, getChildModelId(STONE, stoneType, blockId)))
                .addModifier((s, blockId, stoneType) ->
                        s.replace("minecraft:block/" + oldTypeName + "_bricks", getChildModelId(BRICKS, stoneType, blockId)))
                .addModifier((s, blockId, stoneType) ->
                        s.replace("minecraft:block/smooth_" + oldTypeName, getChildModelId(SMOOTH, stoneType, blockId)))
                .replaceBlockType(oldTypeName)
                .IDReplaceType(oldTypeName);
    }

    public static <T extends BlockType, B extends Block> Builder<T, B> of(
            Class<T> type,
            String name,
            Supplier<B> baseBlock, Supplier<T> baseType,
            Function<T, B> factory) {
        return new Builder<>(type, name, null, baseType, baseBlock, factory);
    }
    public static <T extends BlockType, B extends Block> Builder<T, B> of(
            Class<T> type,
            String name, String prefix,
            Supplier<B> baseBlock, Supplier<T> baseType,
            Function<T, B> factory) {
        return new Builder<>(type, name, prefix, baseType, baseBlock, factory);
    }
    public static class Builder<T extends BlockType, B extends Block> extends StoneZoneEntrySet.Builder<T,B>{
        private final Function<T, B> blockSupplier;
        protected Builder(Class<T> type, String name, @Nullable String prefix, Supplier<T> baseType, Supplier<B> baseBlock, Function<T, B> blockFactory) {
            super(type, name, prefix, baseType, baseBlock, blockFactory);
            this.blockSupplier=blockFactory;
        }
        @Override
        public XyCloudMaskEntrySet<T, B> build() {
            var e = new XyCloudMaskEntrySet<>(this.type, this.name,this.prefix,this.blockSupplier,
                    this.baseBlock, this.baseType,this.tab, this.tabMode, this.lootMode, this.itemFactory,
                    this.tileHolder,this.renderType, this.palette, this.extraModelTransform,
                    this.useMergedPalette, this.copyTint, this.condition, this.extraModelConfig);

            e.recipeLocations.addAll(this.recipes);
            e.tags.putAll(this.tags);
            e.textures.addAll(textures);
            return e;
        }
    }
}
