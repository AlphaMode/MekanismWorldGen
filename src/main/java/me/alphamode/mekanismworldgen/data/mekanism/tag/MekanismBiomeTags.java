package me.alphamode.mekanismworldgen.data.mekanism.tag;

import me.alphamode.mekanismworldgen.tags.MekanismTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBiomeTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;

import java.util.concurrent.CompletableFuture;

public class MekanismBiomeTags extends FabricTagProvider<Biome> {
    public MekanismBiomeTags(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, Registries.BIOME, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        getOrCreateTagBuilder(MekanismTags.Biomes.SPAWN_ORES).forceAddTag(BiomeTags.IS_OVERWORLD).forceAddTag(ConventionalBiomeTags.IS_OVERWORLD);
    }
}