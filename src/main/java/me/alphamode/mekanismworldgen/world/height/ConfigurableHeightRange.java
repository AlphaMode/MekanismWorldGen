package me.alphamode.mekanismworldgen.world.height;

import io.github.fabricators_of_create.porting_lib.config.ModConfigSpec;
import me.alphamode.mekanismworldgen.config.IMekanismConfig;
import me.alphamode.mekanismworldgen.config.MekanismConfigTranslations;
import me.alphamode.mekanismworldgen.config.MekanismConfigTranslations.OreVeinConfigTranslations;
import me.alphamode.mekanismworldgen.config.value.CachedEnumValue;
import me.alphamode.mekanismworldgen.config.value.CachedIntValue;
import me.alphamode.mekanismworldgen.resource.ore.BaseOreConfig;

import java.util.function.IntSupplier;
import java.util.function.Supplier;

public record ConfigurableHeightRange(Supplier<HeightShape> shape, ConfigurableVerticalAnchor minInclusive, ConfigurableVerticalAnchor maxInclusive,
                                      IntSupplier plateau) {

    public static ConfigurableHeightRange create(IMekanismConfig config, ModConfigSpec.Builder builder, OreVeinConfigTranslations translations, BaseOreConfig baseConfig) {
        CachedEnumValue<HeightShape> shape = CachedEnumValue.wrap(config, translations.distributionShape().applyToBuilder(builder)
                .defineEnum("shape", baseConfig.shape()));
        CachedIntValue plateau = CachedIntValue.wrap(config, MekanismConfigTranslations.WORLD_HEIGHT_RANGE_PLATEAU.applyToBuilder(builder)
                .define("plateau", baseConfig.plateau(), o -> {
                    if (o instanceof Integer value) {
                        if (value == 0) {
                            return true;
                        }
                        return value > 0 && shape.getOrDefault() == HeightShape.TRAPEZOID;
                    }
                    return false;
                }));
        ConfigurableVerticalAnchor minInclusive = ConfigurableVerticalAnchor.create(config, builder, "minInclusive", translations.minInclusive(), baseConfig.min(), null);
        ConfigurableVerticalAnchor maxInclusive = ConfigurableVerticalAnchor.create(config, builder, "maxInclusive", translations.maxInclusive(), baseConfig.max(), minInclusive);
        return new ConfigurableHeightRange(shape, minInclusive, maxInclusive, plateau);
    }
}