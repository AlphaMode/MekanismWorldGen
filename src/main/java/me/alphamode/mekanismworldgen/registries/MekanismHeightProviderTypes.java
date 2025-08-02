package me.alphamode.mekanismworldgen.registries;

import com.mojang.serialization.MapCodec;
import me.alphamode.mekanismworldgen.Mekanism;
import me.alphamode.mekanismworldgen.world.height.ConfigurableHeightProvider;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.heightproviders.HeightProvider;
import net.minecraft.world.level.levelgen.heightproviders.HeightProviderType;

public class MekanismHeightProviderTypes {
    public static final HeightProviderType<ConfigurableHeightProvider> CONFIGURABLE = register("configurable", ConfigurableHeightProvider.CODEC);

    public static void init() {}

    public static <PROVIDER extends HeightProvider>HeightProviderType<PROVIDER> register(String name, MapCodec<PROVIDER> provider) {
        return Registry.register(BuiltInRegistries.HEIGHT_PROVIDER_TYPE, Mekanism.rl(name), () -> provider);
    }
}
