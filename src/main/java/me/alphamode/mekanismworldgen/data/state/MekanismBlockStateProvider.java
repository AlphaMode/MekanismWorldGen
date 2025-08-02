package me.alphamode.mekanismworldgen.data.state;

import java.util.Map;

import io.github.fabricators_of_create.porting_lib.data.ExistingFileHelper;
import io.github.fabricators_of_create.porting_lib.models.generators.ModelFile;
import me.alphamode.mekanismworldgen.data.model.MekanismBlockModelProvider;
import me.alphamode.mekanismworldgen.Mekanism;
import me.alphamode.mekanismworldgen.registries.MekanismBlocks;
import me.alphamode.mekanismworldgen.resource.ore.OreBlockType;
import me.alphamode.mekanismworldgen.resource.ore.OreType;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;

public class MekanismBlockStateProvider extends BaseBlockStateProvider<MekanismBlockModelProvider> {

    public MekanismBlockStateProvider(FabricDataOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Mekanism.MEKANISM_MODID, existingFileHelper, MekanismBlockModelProvider::new);
    }

    @Override
    protected void registerStatesAndModels() {
        for (var entry : MekanismBlocks.PROCESSED_RESOURCE_BLOCKS.entrySet()) {
            String registrySuffix = entry.getKey().getRegistrySuffix();
            ResourceLocation texture = modLoc("block/block_" + registrySuffix);
            ModelFile file;
            if (models().textureExists(texture)) {
                //If we have an override we can just use a basic cube that has no color tints in it
                file = models().cubeAll("block/storage/" + registrySuffix, texture);
            } else {
                //If the texture does not exist fallback to the default texture and use a colorable base model
                file = models().withExistingParent("block/storage/" + registrySuffix, modLoc("block/colored_cube"))
                        .texture("all", modLoc("block/resource_block"));
            }
            simpleBlock(entry.getValue().value(), file);

            models().withExistingParent("item/block_" + registrySuffix, modLoc("block/storage/" + registrySuffix));
        }
        for (Map.Entry<OreType, OreBlockType> entry : MekanismBlocks.ORES.entrySet()) {
            String registrySuffix = entry.getKey().getResource().getRegistrySuffix();
            OreBlockType oreBlockType = entry.getValue();
            addOreBlock(oreBlockType.stone().value(), "block/ore/" + registrySuffix);
            addOreBlock(oreBlockType.deepslate().value(), "block/deepslate_ore/" + registrySuffix);
        }
    }

    private void addOreBlock(Block oreBlock, String path) {
        ModelFile file = models().cubeAll(path, modLoc("block/" + getPath(oreBlock)));
        simpleBlock(oreBlock, file);
        simpleBlockItem(oreBlock, file);
    }
}