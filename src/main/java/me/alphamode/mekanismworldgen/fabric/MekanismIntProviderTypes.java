package me.alphamode.mekanismworldgen.fabric;

import com.mojang.serialization.MapCodec;
import me.alphamode.mekanismworldgen.world.ConfigurableConstantInt;
import me.alphamode.mekanismworldgen.world.ConfigurableUniformInt;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviderType;

public interface MekanismIntProviderTypes<P extends IntProvider> {
    IntProviderType<OreExpIntProvider> ORE_XP = register("ore_xp", OreExpIntProvider.CODEC);
    IntProviderType<ConfigurableConstantInt> CONFIGURABLE_CONSTANT = register("configurable_constant", ConfigurableConstantInt.CODEC);
    IntProviderType<ConfigurableUniformInt> CONFIGURABLE_UNIFORM = register("configurable_uniform", ConfigurableUniformInt.CODEC);

    static void init() {}

    static <P extends IntProvider> IntProviderType<P> register(String string, MapCodec<P> mapCodec) {
        return Registry.register(BuiltInRegistries.INT_PROVIDER_TYPE, string, () -> mapCodec);
    }
}
