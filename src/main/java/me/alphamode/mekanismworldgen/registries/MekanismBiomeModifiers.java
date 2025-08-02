package me.alphamode.mekanismworldgen.registries;

import me.alphamode.mekanismworldgen.Mekanism;
import me.alphamode.mekanismworldgen.resource.ore.OreType;
import me.alphamode.mekanismworldgen.tags.MekanismTags;
import me.alphamode.mekanismworldgen.util.EnumUtils;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.biome.v1.ModificationPhase;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.ArrayList;
import java.util.List;

public class MekanismBiomeModifiers {
    public static void init() {
        for (OreType type : EnumUtils.ORE_TYPES) {
            int features = type.getBaseConfigs().size();
            List<ResourceKey<PlacedFeature>> placedVeins = new ArrayList<>(features);
            for (int vein = 0; vein < features; vein++) {
                OreType.OreVeinType oreVeinType = new OreType.OreVeinType(type, vein);
                ResourceLocation name = Mekanism.rl(oreVeinType.name());
                placedVeins.add(placedFeature(name));
            }

            BiomeModifications.create(Mekanism.rl(type.getSerializedName())).add(ModificationPhase.ADDITIONS, BiomeSelectors.tag(MekanismTags.Biomes.SPAWN_ORES), context -> {
                for (ResourceKey<PlacedFeature> placedFeature : placedVeins) {
                    context.getGenerationSettings().addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, placedFeature);
                }
            });
        }
        BiomeModifications.create(Mekanism.rl("salt")).add(ModificationPhase.ADDITIONS, BiomeSelectors.tag(MekanismTags.Biomes.SPAWN_ORES), context -> {
            context.getGenerationSettings().addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, placedFeature(Mekanism.rl("salt")));
        });
    }

    protected static ResourceKey<PlacedFeature> placedFeature(ResourceLocation name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, name);
    }
}
