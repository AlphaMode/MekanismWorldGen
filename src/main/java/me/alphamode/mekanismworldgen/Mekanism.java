package me.alphamode.mekanismworldgen;

import com.mojang.logging.LogUtils;
import io.github.fabricators_of_create.porting_lib.config.ModConfigEvent;
import me.alphamode.mekanismworldgen.config.MekanismConfig;
import me.alphamode.mekanismworldgen.fabric.MekanismIntProviderTypes;
import me.alphamode.mekanismworldgen.registries.*;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;

public class Mekanism implements ModInitializer {
    public static final String MEKANISM_MODID = "mekanism";
    public static final String MOD_NAME = "Mekanism";

    /**
     * Mekanism logger instance
     */
    public static final Logger logger = LogUtils.getLogger();

    @Override
    public void onInitialize() {
        MekanismConfig.registerConfigs(MEKANISM_MODID);
        ModConfigEvent.Loading.EVENT.register(MekanismConfig::onConfigLoad);
        ModConfigEvent.Unloading.EVENT.register(MekanismConfig::onConfigLoad);
        ModConfigEvent.Reloading.EVENT.register(MekanismConfig::onConfigLoad);

        MekanismBlocks.init();
        MekanismItems.init();
        MekanismFeatures.init();
        MekanismIntProviderTypes.init();
        MekanismPlacementModifiers.init();
        MekanismHeightProviderTypes.init();
        MekanismBiomeModifiers.init();
    }

    public static ResourceLocation rl(String path) {
        return ResourceLocation.fromNamespaceAndPath(MEKANISM_MODID, path);
    }

    public static String prefixNamespace(ResourceLocation registryKey) {
        return registryKey.getNamespace().equals("minecraft") ? registryKey.getPath() : registryKey.getNamespace() + "/" + registryKey.getPath();
    }
}
