package me.alphamode.mekanismworldgen.registries;

import com.mojang.serialization.MapCodec;
import me.alphamode.mekanismworldgen.Mekanism;
import me.alphamode.mekanismworldgen.world.DisableableFeaturePlacement;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;

public interface MekanismPlacementModifiers {
    PlacementModifierType<DisableableFeaturePlacement> DISABLEABLE = register("disableable", DisableableFeaturePlacement.CODEC);

    static void init() {}

    static <FILTER extends PlacementFilter> PlacementModifierType<FILTER> register(String name, MapCodec<FILTER> filter) {
        return Registry.register(BuiltInRegistries.PLACEMENT_MODIFIER_TYPE, Mekanism.rl(name), () -> filter);
    }
}
