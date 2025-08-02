package me.alphamode.mekanismworldgen.registries;

import me.alphamode.mekanismworldgen.Mekanism;
import me.alphamode.mekanismworldgen.world.OreRetrogenFeature;
import me.alphamode.mekanismworldgen.world.ResizableDiskConfig;
import me.alphamode.mekanismworldgen.world.ResizableDiskReplaceFeature;
import me.alphamode.mekanismworldgen.world.ResizableOreFeature;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;

import java.util.function.Supplier;

public class MekanismFeatures {
    public static final ResizableDiskReplaceFeature DISK = register("disk", () -> new ResizableDiskReplaceFeature(ResizableDiskConfig.CODEC));
    public static final ResizableOreFeature ORE = register("ore", ResizableOreFeature::new);
    public static final OreRetrogenFeature ORE_RETROGEN = register("ore_retrogen", OreRetrogenFeature::new);

    public static void init() {}

    public static <FEATURE extends Feature<?>> FEATURE register(String name, Supplier<FEATURE> feature) {
        return Registry.register(BuiltInRegistries.FEATURE, Mekanism.rl(name), feature.get());
    }
}
