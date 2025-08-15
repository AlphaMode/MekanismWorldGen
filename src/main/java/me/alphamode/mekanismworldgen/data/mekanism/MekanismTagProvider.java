package me.alphamode.mekanismworldgen.data.mekanism;

import it.unimi.dsi.fastutil.objects.ReferenceOpenHashSet;
import me.alphamode.mekanismworldgen.block.BlockRegistryObject;
import me.alphamode.mekanismworldgen.registries.MekanismBlocks;
import me.alphamode.mekanismworldgen.registries.MekanismItems;
import me.alphamode.mekanismworldgen.resource.BlockResourceInfo;
import me.alphamode.mekanismworldgen.resource.MiscResource;
import me.alphamode.mekanismworldgen.resource.PrimaryResource;
import me.alphamode.mekanismworldgen.resource.ResourceType;
import me.alphamode.mekanismworldgen.resource.ore.OreBlockType;
import me.alphamode.mekanismworldgen.resource.ore.OreType;
import me.alphamode.mekanismworldgen.tags.MekanismTags;
import me.alphamode.mekanismworldgen.util.EnumUtils;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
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

                switch (type.getResource().getRegistrySuffix()) {
                    case "lead" -> getOrCreateTagBuilder(MekanismTags.Blocks.ORES_LEAD).add(oreBlockType.stone().value(), oreBlockType.deepslate().value());
                    case "osmium" -> getOrCreateTagBuilder(MekanismTags.Blocks.ORES_OSMIUM).add(oreBlockType.stone().value(), oreBlockType.deepslate().value());
                    case "tin" -> getOrCreateTagBuilder(MekanismTags.Blocks.ORES_TIN).add(oreBlockType.stone().value(), oreBlockType.deepslate().value());
                    case "uranium" -> getOrCreateTagBuilder(MekanismTags.Blocks.ORES_URANIUM).add(oreBlockType.stone().value(), oreBlockType.deepslate().value());
                }

                if (type.getResource() == MiscResource.FLUORITE) {
                    getOrCreateTagBuilder(ConventionalBlockTags.ORE_RATES_DENSE).add(oreBlockType.stone().value(), oreBlockType.deepslate().value());
                } else {
                    getOrCreateTagBuilder(ConventionalBlockTags.ORE_RATES_SINGULAR).add(oreBlockType.stone().value(), oreBlockType.deepslate().value());
                }
                getOrCreateTagBuilder(MekanismTags.Blocks.ORES_IN_GROUND_STONE).add(oreBlockType.stone().value());
                getOrCreateTagBuilder(MekanismTags.Blocks.ORES_IN_GROUND_DEEPSLATE).add(oreBlockType.deepslate().value());
                getOrCreateTagBuilder(ConventionalBlockTags.ORES_IN_GROUND_DEEPSLATE).add(oreBlockType.deepslate().value());
                getOrCreateTagBuilder(ConventionalBlockTags.ORES_IN_GROUND_STONE).add(oreBlockType.stone().value());
                getOrCreateTagBuilder(BlockTags.OVERWORLD_CARVER_REPLACEABLES).add(oreBlockType.stone().value(), oreBlockType.deepslate().value());
                getOrCreateTagBuilder(BlockTags.SNAPS_GOAT_HORN).add(oreBlockType.stone().value(), oreBlockType.deepslate().value());
            }

            for (Map.Entry<?, BlockRegistryObject<?, ?>> entry : MekanismBlocks.PROCESSED_RESOURCE_BLOCKS.entrySet()) {
                Block block = entry.getValue().value();
                getOrCreateTagBuilder(MekanismTags.Blocks.STORAGE_BLOCKS).add(block);
                getOrCreateTagBuilder(ConventionalBlockTags.STORAGE_BLOCKS).add(block);
            }

            getOrCreateTagBuilder(MekanismTags.Blocks.SALT_BLOCK).add(MekanismBlocks.SALT_BLOCK.value());

            addToHarvestTag(BlockTags.MINEABLE_WITH_PICKAXE, MekanismBlocks.PROCESSED_RESOURCE_BLOCKS);
            addToHarvestTag(BlockTags.MINEABLE_WITH_SHOVEL, MekanismBlocks.SALT_BLOCK.value());

            var needsStoneToolBuilder = getOrCreateTagBuilder(BlockTags.NEEDS_STONE_TOOL);
            for (OreBlockType ore : MekanismBlocks.ORES.values()) {
                Block stone = ore.stone().value();
                Block deepslate = ore.deepslate().value();
                addToHarvestTag(BlockTags.MINEABLE_WITH_PICKAXE, stone, deepslate);
                needsStoneToolBuilder.add(stone, deepslate);
            }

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

        protected final void addToHarvestTag(TagKey<Block> tag, Block... blockProviders) {
            getOrCreateTagBuilder(tag).add(blockProviders);
            knownHarvestRequirements.addAll(java.util.Arrays.asList(blockProviders));
        }

        protected final void addToHarvestTag(TagKey<Block> blockTag, Map<?, BlockRegistryObject<?, ?>> blockProvider) {
            var tagBuilder = getOrCreateTagBuilder(blockTag);
            Block[] blocks = blockProvider.values().stream().map(BlockRegistryObject::value).toArray(Block[]::new);
            tagBuilder.add(blocks);
            knownHarvestRequirements.addAll(java.util.Arrays.asList(blocks));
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

            getOrCreateTagBuilder(MekanismTags.Items.SALT).add(MekanismItems.SALT);
            getOrCreateTagBuilder(MekanismTags.Items.FLUORITE_GEM).add(MekanismItems.FLUORITE_GEM);
            getOrCreateTagBuilder(MekanismTags.Items.SALT_BLOCK).add(MekanismBlocks.SALT_BLOCK.asItem());

            // Category tags
            getOrCreateTagBuilder(MekanismTags.Items.GEMS).add(MekanismItems.FLUORITE_GEM);
            getOrCreateTagBuilder(MekanismTags.Items.GEMS_FLUORITE).add(MekanismItems.FLUORITE_GEM);
            getOrCreateTagBuilder(MekanismTags.Items.SALTS).add(MekanismItems.SALT);
            getOrCreateTagBuilder(ConventionalItemTags.GEMS).addTag(MekanismTags.Items.GEMS);

            for (PrimaryResource resource : EnumUtils.PRIMARY_RESOURCES) {
                for (ResourceType type : EnumUtils.RESOURCE_TYPES) {
                    if (resource.has(type)) {
                        Item item = MekanismItems.PROCESSED_RESOURCES.get(type, resource);
                        if (item != null) {
                            TagKey<Item> tag = MekanismTags.Items.PROCESSED_RESOURCES.get(type, resource);
                            if (tag != null) {
                                getOrCreateTagBuilder(tag).add(item);

                                switch (type) {
                                    case INGOT -> {
                                        getOrCreateTagBuilder(ConventionalItemTags.INGOTS).add(item);
                                        switch (resource.getRegistrySuffix()) {
                                            case "lead" -> getOrCreateTagBuilder(MekanismTags.Items.INGOTS_LEAD).add(item);
                                            case "osmium" -> getOrCreateTagBuilder(MekanismTags.Items.INGOTS_OSMIUM).add(item);
                                            case "tin" -> getOrCreateTagBuilder(MekanismTags.Items.INGOTS_TIN).add(item);
                                            case "uranium" -> getOrCreateTagBuilder(MekanismTags.Items.INGOTS_URANIUM).add(item);
                                        }
                                    }
                                    case NUGGET -> {
                                        getOrCreateTagBuilder(ConventionalItemTags.NUGGETS).add(item);
                                        switch (resource.getRegistrySuffix()) {
                                            case "lead" -> getOrCreateTagBuilder(MekanismTags.Items.NUGGETS_LEAD).add(item);
                                            case "osmium" -> getOrCreateTagBuilder(MekanismTags.Items.NUGGETS_OSMIUM).add(item);
                                            case "tin" -> getOrCreateTagBuilder(MekanismTags.Items.NUGGETS_TIN).add(item);
                                            case "uranium" -> getOrCreateTagBuilder(MekanismTags.Items.NUGGETS_URANIUM).add(item);
                                        }
                                    }
                                    case DUST -> {
                                        getOrCreateTagBuilder(ConventionalItemTags.DUSTS).add(item);
                                        switch (resource.getRegistrySuffix()) {
                                            case "copper" -> getOrCreateTagBuilder(MekanismTags.Items.DUSTS_COPPER).add(item);
                                            case "gold" -> getOrCreateTagBuilder(MekanismTags.Items.DUSTS_GOLD).add(item);
                                            case "iron" -> getOrCreateTagBuilder(MekanismTags.Items.DUSTS_IRON).add(item);
                                            case "lead" -> getOrCreateTagBuilder(MekanismTags.Items.DUSTS_LEAD).add(item);
                                            case "osmium" -> getOrCreateTagBuilder(MekanismTags.Items.DUSTS_OSMIUM).add(item);
                                            case "tin" -> getOrCreateTagBuilder(MekanismTags.Items.DUSTS_TIN).add(item);
                                            case "uranium" -> getOrCreateTagBuilder(MekanismTags.Items.DUSTS_URANIUM).add(item);
                                        }
                                    }
                                    case RAW -> {
                                        getOrCreateTagBuilder(ConventionalItemTags.RAW_MATERIALS).add(item);
                                        switch (resource.getRegistrySuffix()) {
                                            case "lead" -> getOrCreateTagBuilder(MekanismTags.Items.RAW_MATERIALS_LEAD).add(item);
                                            case "osmium" -> getOrCreateTagBuilder(MekanismTags.Items.RAW_MATERIALS_OSMIUM).add(item);
                                            case "tin" -> getOrCreateTagBuilder(MekanismTags.Items.RAW_MATERIALS_TIN).add(item);
                                            case "uranium" -> getOrCreateTagBuilder(MekanismTags.Items.RAW_MATERIALS_URANIUM).add(item);
                                        }
                                    }
                                    case CLUMP -> getOrCreateTagBuilder(MekanismTags.Items.CLUMPS).add(item);
                                    case SHARD -> getOrCreateTagBuilder(MekanismTags.Items.SHARDS).add(item);
                                    case CRYSTAL -> getOrCreateTagBuilder(MekanismTags.Items.CRYSTALS).add(item);
                                    case DIRTY_DUST -> getOrCreateTagBuilder(MekanismTags.Items.DIRTY_DUSTS).add(item);
                                }
                            }
                        }
                    }
                }
            }

            for (Map.Entry<?, BlockRegistryObject<?, ?>> entry : MekanismBlocks.PROCESSED_RESOURCE_BLOCKS.entrySet()) {
                Item item = entry.getValue().asItem();
                getOrCreateTagBuilder(ConventionalItemTags.STORAGE_BLOCKS).add(item);
            }
        }
    }
}
