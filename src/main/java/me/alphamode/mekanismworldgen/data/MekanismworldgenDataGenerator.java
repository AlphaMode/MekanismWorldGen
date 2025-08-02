package me.alphamode.mekanismworldgen.data;

import io.github.fabricators_of_create.porting_lib.data.ExistingFileHelper;
import me.alphamode.mekanismworldgen.data.loot.table.MekanismBlockLootTables;
import me.alphamode.mekanismworldgen.data.mekanism.MekanismDatapackRegistryProvider;
import me.alphamode.mekanismworldgen.data.mekanism.MekanismTagProvider;
import me.alphamode.mekanismworldgen.data.mekanism.tag.MekanismBiomeTags;
import me.alphamode.mekanismworldgen.data.state.MekanismBlockStateProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class MekanismworldgenDataGenerator implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
        ExistingFileHelper existingFileHelper = ExistingFileHelper.withResourcesFromArg();
        pack.addProvider(MekanismBiomeTags::new);
        var blockTags = pack.addProvider(MekanismTagProvider.Blocks::new);
        pack.addProvider((output, registriesFuture) -> new MekanismTagProvider.Items(output, registriesFuture, blockTags));
        pack.addProvider(MekanismDatapackRegistryProvider::new);
        pack.addProvider((output, registriesFuture) -> new MekanismBlockStateProvider(output, existingFileHelper));
        pack.addProvider(MekanismBlockLootTables::new);
    }
}
