package me.alphamode.mekanismworldgen.data.mekanism;

import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import me.alphamode.mekanismworldgen.block.BlockRegistryObject;
import me.alphamode.mekanismworldgen.registries.MekanismBlocks;
import me.alphamode.mekanismworldgen.resource.BlockResourceInfo;
import me.alphamode.mekanismworldgen.resource.MiscResource;
import me.alphamode.mekanismworldgen.resource.PrimaryResource;
import me.alphamode.mekanismworldgen.resource.ore.OreBlockType;
import me.alphamode.mekanismworldgen.resource.ore.OreType;
import me.alphamode.mekanismworldgen.tags.MekanismTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class MekanismTagProvider {

    public static class Blocks extends FabricTagProvider.BlockTagProvider {

        private final Set<Block> knownHarvestRequirements = new ReferenceOpenHashSet<>();

        public Blocks(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
            super(output, registriesFuture);
        }

        @Override
        protected void addTags(HolderLookup.Provider wrapperLookup) {
            for (Map.Entry<OreType, OreBlockType> entry : MekanismBlocks.ORES.entrySet()) {
                OreType type = entry.getKey();
                OreBlockType oreBlockType = entry.getValue();
                TagKey<Block> blockTag = MekanismTags.Blocks.ORES.get(type);
                getOrCreateTagBuilder(blockTag).add(oreBlockType.stone().value(), oreBlockType.deepslate().value());
                getOrCreateTagBuilder(ConventionalBlockTags.ORES).addTag(blockTag);
                if (type.getResource() == MiscResource.FLUORITE) {
                    getOrCreateTagBuilder(ConventionalBlockTags.ORE_RATES_DENSE).add(oreBlockType.stone().value(), oreBlockType.deepslate().value());
                } else {
                    getOrCreateTagBuilder(ConventionalBlockTags.ORE_RATES_SINGULAR).add(oreBlockType.stone().value(), oreBlockType.deepslate().value());
                }
                getOrCreateTagBuilder(ConventionalBlockTags.ORES_IN_GROUND_DEEPSLATE).add(oreBlockType.deepslate().value());
                getOrCreateTagBuilder(ConventionalBlockTags.ORES_IN_GROUND_STONE).add(oreBlockType.stone().value());
                getOrCreateTagBuilder(BlockTags.OVERWORLD_CARVER_REPLACEABLES).add(oreBlockType.stone().value(), oreBlockType.deepslate().value());
                getOrCreateTagBuilder(BlockTags.SNAPS_GOAT_HORN).add(oreBlockType.stone().value(), oreBlockType.deepslate().value());
            }

            // Harvest
            addToHarvestTag(BlockTags.MINEABLE_WITH_PICKAXE,
                    MekanismBlocks.PROCESSED_RESOURCE_BLOCKS
            );

            var needsStoneToolBuilder = getOrCreateTagBuilder(BlockTags.NEEDS_STONE_TOOL);
            for (OreBlockType ore : MekanismBlocks.ORES.values()) {
                Block stone = ore.stone().value();
                Block deepslate = ore.deepslate().value();
                addToHarvestTag(BlockTags.MINEABLE_WITH_PICKAXE, stone, deepslate);
                needsStoneToolBuilder.add(stone, deepslate);
            }
            addToHarvestTag(BlockTags.MINEABLE_WITH_SHOVEL, MekanismBlocks.SALT_BLOCK.value());
            getOrCreateTagBuilder(BlockTags.NEEDS_STONE_TOOL).add(
                    MekanismBlocks.PROCESSED_RESOURCE_BLOCKS.get(PrimaryResource.OSMIUM).value(),
                    MekanismBlocks.PROCESSED_RESOURCE_BLOCKS.get(BlockResourceInfo.RAW_OSMIUM).value(),
                    MekanismBlocks.PROCESSED_RESOURCE_BLOCKS.get(PrimaryResource.TIN).value(),
                    MekanismBlocks.PROCESSED_RESOURCE_BLOCKS.get(BlockResourceInfo.RAW_TIN).value(),
                    MekanismBlocks.PROCESSED_RESOURCE_BLOCKS.get(PrimaryResource.LEAD).value(),
                    MekanismBlocks.PROCESSED_RESOURCE_BLOCKS.get(BlockResourceInfo.RAW_LEAD).value(),
                    MekanismBlocks.PROCESSED_RESOURCE_BLOCKS.get(PrimaryResource.URANIUM).value(),
                    MekanismBlocks.PROCESSED_RESOURCE_BLOCKS.get(BlockResourceInfo.RAW_URANIUM).value()
            );
        }

        @SafeVarargs
        protected final void addToHarvestTag(TagKey<Block> tag, Block... blockProviders) {
            getOrCreateTagBuilder(tag).add(blockProviders);
            for (Block block : blockProviders) {
                knownHarvestRequirements.add(block);
            }
        }

        @SafeVarargs
        protected final void addToHarvestTag(TagKey<Block> blockTag, Map<?, BlockRegistryObject<?, ?>>... blockProviders) {
            var tagBuilder = getOrCreateTagBuilder(blockTag);
            for (Map<?, BlockRegistryObject<?, ?>> blockProvider : blockProviders) {
                tagBuilder.add(blockProvider.values().stream().map(BlockRegistryObject::value).toArray(Block[]::new));
                for (BlockRegistryObject<?, ?> block : blockProvider.values()) {
                    knownHarvestRequirements.add(block.value());
                }
            }
        }
    }

    public static class Items extends FabricTagProvider.ItemTagProvider {

        public Items(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> completableFuture, BlockTagProvider blockTagProvider) {
            super(output, completableFuture, blockTagProvider);
        }

        @Override
        protected void addTags(HolderLookup.Provider wrapperLookup) {
            for (Map.Entry<OreType, OreBlockType> entry : MekanismBlocks.ORES.entrySet()) {
                OreType type = entry.getKey();
                OreBlockType oreBlockType = entry.getValue();
                TagKey<Item> itemTag = MekanismTags.Items.ORES.get(type);
                getOrCreateTagBuilder(itemTag).add(oreBlockType.stone().asItem(), oreBlockType.deepslate().asItem());
                getOrCreateTagBuilder(ConventionalItemTags.ORES).addTag(itemTag);
                if (type.getResource() == MiscResource.FLUORITE) {
                    getOrCreateTagBuilder(ConventionalItemTags.ORE_RATES_DENSE).add(oreBlockType.stone().asItem(), oreBlockType.deepslate().asItem());
                } else {
                    getOrCreateTagBuilder(ConventionalItemTags.ORE_RATES_SINGULAR).add(oreBlockType.stone().asItem(), oreBlockType.deepslate().asItem());
                }
                getOrCreateTagBuilder(ConventionalItemTags.ORES_IN_GROUND_DEEPSLATE).add(oreBlockType.deepslate().asItem());
                getOrCreateTagBuilder(ConventionalItemTags.ORES_IN_GROUND_STONE).add(oreBlockType.stone().asItem());
            }
        }
    }
}
