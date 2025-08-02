package me.alphamode.mekanismworldgen.fabric;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import me.alphamode.mekanismworldgen.resource.ore.OreType;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviderType;

public class OreExpIntProvider extends IntProvider {
    public static final MapCodec<OreExpIntProvider> CODEC = RecordCodecBuilder.mapCodec(
instance -> instance.group(
            OreType.CODEC.fieldOf("ore_type").forGetter(provider -> provider.ore)
        ).apply(instance, OreExpIntProvider::new)
    );

    private final OreType ore;

    public OreExpIntProvider(OreType oreType) {
        this.ore = oreType;
    }

    @Override
    public int sample(RandomSource randomSource) {
        return Mth.nextInt(randomSource, ore.getMinExp(), ore.getMaxExp());
    }

    @Override
    public int getMinValue() {
        return this.ore.getMinExp();
    }

    @Override
    public int getMaxValue() {
        return this.ore.getMaxExp();
    }

    @Override
    public IntProviderType<?> getType() {
        return MekanismIntProviderTypes.ORE_XP;
    }
}
