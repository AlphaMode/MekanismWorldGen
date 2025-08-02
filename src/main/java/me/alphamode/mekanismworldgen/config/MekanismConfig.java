package me.alphamode.mekanismworldgen.config;

import io.github.fabricators_of_create.porting_lib.config.IConfigSpec;
import io.github.fabricators_of_create.porting_lib.config.ModConfigEvent;
import me.alphamode.mekanismworldgen.Mekanism;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class MekanismConfig {

    private MekanismConfig() {
    }

    private static final Map<IConfigSpec, IMekanismConfig> KNOWN_CONFIGS = new HashMap<>();
    public static final WorldConfig world = new WorldConfig();

    public static void registerConfigs(String modid) {
        MekanismConfigHelper.registerConfig(KNOWN_CONFIGS, modid, world);
    }

    public static void onConfigLoad(ModConfigEvent configEvent) {
        MekanismConfigHelper.onConfigLoad(configEvent, Mekanism.MEKANISM_MODID, KNOWN_CONFIGS);
    }

    public static Collection<IMekanismConfig> getConfigs() {
        return Collections.unmodifiableCollection(KNOWN_CONFIGS.values());
    }
}
