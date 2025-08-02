package me.alphamode.mekanismworldgen.data.model;

import io.github.fabricators_of_create.porting_lib.data.ExistingFileHelper;
import me.alphamode.mekanismworldgen.Mekanism;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;

public class MekanismBlockModelProvider extends BaseBlockModelProvider {

    public MekanismBlockModelProvider(FabricDataOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Mekanism.MEKANISM_MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {

    }
}