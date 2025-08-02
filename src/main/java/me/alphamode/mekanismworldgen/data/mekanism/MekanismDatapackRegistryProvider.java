package me.alphamode.mekanismworldgen.data.mekanism;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import me.alphamode.mekanismworldgen.Mekanism;
import me.alphamode.mekanismworldgen.registries.MekanismBlocks;
import me.alphamode.mekanismworldgen.config.MekanismConfig;
import me.alphamode.mekanismworldgen.config.WorldConfig.OreVeinConfig;
import me.alphamode.mekanismworldgen.data.BaseDatapackRegistryProvider;
import me.alphamode.mekanismworldgen.registries.MekanismFeatures;
import me.alphamode.mekanismworldgen.resource.ore.OreBlockType;
import me.alphamode.mekanismworldgen.resource.ore.OreType;
import me.alphamode.mekanismworldgen.resource.ore.OreType.OreVeinType;
import me.alphamode.mekanismworldgen.util.EnumUtils;
import me.alphamode.mekanismworldgen.world.*;
import me.alphamode.mekanismworldgen.world.height.ConfigurableHeightProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration.TargetBlockState;
import net.minecraft.world.level.levelgen.feature.stateproviders.RuleBasedBlockStateProvider;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.minecraft.world.level.material.Fluids;

public class MekanismDatapackRegistryProvider extends BaseDatapackRegistryProvider {

    public MekanismDatapackRegistryProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, BUILDER, Mekanism.MEKANISM_MODID);
    }

    private static final Map<OreType, List<TargetBlockState>> ORE_STONE_TARGETS = new EnumMap<>(OreType.class);
    private static final RuleTest STONE_ORE_REPLACEABLES = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
    private static final RuleTest DEEPSLATE_ORE_REPLACEABLES = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

    private static ConfiguredFeature<ResizableOreFeatureConfig, ResizableOreFeature> configureOreFeature(OreVeinType oreVeinType,
                                                                                                         ResizableOreFeature featureRO) {
        OreVeinConfig oreVeinConfig = MekanismConfig.world.getVeinConfig(oreVeinType);
        List<TargetBlockState> targetStates = ORE_STONE_TARGETS.computeIfAbsent(oreVeinType.type(), oreType -> {
            OreBlockType oreBlockType = MekanismBlocks.ORES.get(oreType);
            return List.of(
                    OreConfiguration.target(STONE_ORE_REPLACEABLES, oreBlockType.stone().defaultState()),
                    OreConfiguration.target(DEEPSLATE_ORE_REPLACEABLES, oreBlockType.deepslate().defaultState())
            );
        });
        return new ConfiguredFeature<>(featureRO, new ResizableOreFeatureConfig(targetStates, oreVeinType, oreVeinConfig.maxVeinSize(),
                oreVeinConfig.discardChanceOnAirExposure()));
    }

    private static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, context -> {
                for (OreType type : EnumUtils.ORE_TYPES) {
                    int features = type.getBaseConfigs().size();
                    for (int vein = 0; vein < features; vein++) {
                        OreVeinType oreVeinType = new OreVeinType(type, vein);
                        ResourceLocation name = Mekanism.rl(oreVeinType.name());
                        context.register(configuredFeature(name), configureOreFeature(oreVeinType, MekanismFeatures.ORE));
                        context.register(configuredFeature(name.withSuffix("_retrogen")), configureOreFeature(oreVeinType, MekanismFeatures.ORE_RETROGEN));
                    }
                }
                context.register(configuredFeature(Mekanism.rl("salt")), new ConfiguredFeature<>(MekanismFeatures.DISK, new ResizableDiskConfig(
                        RuleBasedBlockStateProvider.simple(MekanismBlocks.SALT_BLOCK.value()),
                        BlockPredicate.matchesBlocks(Blocks.DIRT, Blocks.CLAY),
                        ConfigurableUniformInt.SALT
                )));
            })
            .add(Registries.PLACED_FEATURE, context -> {
                for (OreType type : EnumUtils.ORE_TYPES) {
                    int features = type.getBaseConfigs().size();
                    for (int vein = 0; vein < features; vein++) {
                        OreVeinType oreVeinType = new OreVeinType(type, vein);
                        OreVeinConfig oreVeinConfig = MekanismConfig.world.getVeinConfig(oreVeinType);
                        ResourceLocation name = Mekanism.rl(oreVeinType.name());
                        registerPlacedFeature(context, name, name.withSuffix("_retrogen"), retrogen -> List.of(
                                new DisableableFeaturePlacement(oreVeinType, oreVeinConfig.shouldGenerate(), retrogen),
                                CountPlacement.of(new ConfigurableConstantInt(oreVeinType, oreVeinConfig.perChunk())),
                                InSquarePlacement.spread(),
                                HeightRangePlacement.of(ConfigurableHeightProvider.of(oreVeinType, oreVeinConfig)),
                                BiomeFilter.biome()
                        ));
                    }
                }
                registerPlacedFeature(context, Mekanism.rl("salt"), retrogen -> List.of(
                        new DisableableFeaturePlacement(null, MekanismConfig.world.salt.shouldGenerate, retrogen),
                        CountPlacement.of(new ConfigurableConstantInt(null, MekanismConfig.world.salt.perChunk)),
                        InSquarePlacement.spread(),
                        retrogen ? PlacementUtils.HEIGHTMAP_OCEAN_FLOOR : PlacementUtils.HEIGHTMAP_TOP_SOLID,
                        BlockPredicateFilter.forPredicate(BlockPredicate.matchesFluids(Fluids.WATER)),
                        BiomeFilter.biome()
                ));
            });
}
