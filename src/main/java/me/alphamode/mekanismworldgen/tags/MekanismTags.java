package me.alphamode.mekanismworldgen.tags;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;
import me.alphamode.mekanismworldgen.Mekanism;
import me.alphamode.mekanismworldgen.resource.BlockResourceInfo;
import me.alphamode.mekanismworldgen.resource.IResource;
import me.alphamode.mekanismworldgen.resource.PrimaryResource;
import me.alphamode.mekanismworldgen.resource.ResourceType;
import me.alphamode.mekanismworldgen.resource.ore.OreType;
import me.alphamode.mekanismworldgen.util.EnumUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class MekanismTags {

    private MekanismTags() {
    }

    public static class Items {

        private Items() {
        }

        public static final Table<ResourceType, PrimaryResource, TagKey<Item>> PROCESSED_RESOURCES = HashBasedTable.create();
        public static final Map<IResource, TagKey<Item>> PROCESSED_RESOURCE_BLOCKS = new HashMap<>();
        public static final Map<OreType, TagKey<Item>> ORES = new EnumMap<>(OreType.class);

        static {
            for (PrimaryResource resource : EnumUtils.PRIMARY_RESOURCES) {
                for (ResourceType type : EnumUtils.RESOURCE_TYPES) {
                    if (type.usedByPrimary(resource)) {
                        if (type.isVanilla() || type == ResourceType.DUST) {
                            PROCESSED_RESOURCES.put(type, resource, commonTag(type.getBaseTagPath() + "/" + resource.getRegistrySuffix()));
                        } else {
                            PROCESSED_RESOURCES.put(type, resource, commonTag(type.getBaseTagPath() + "/" + resource.getRegistrySuffix()));
                        }
                    }
                }
                if (!resource.isVanilla()) {
                    PROCESSED_RESOURCE_BLOCKS.put(resource, commonTag("storage_blocks/" + resource.getRegistrySuffix()));
                    BlockResourceInfo rawResource = resource.getRawResourceBlockInfo();
                    if (rawResource != null) {
                        PROCESSED_RESOURCE_BLOCKS.put(rawResource, commonTag("storage_blocks/" + rawResource.getRegistrySuffix()));
                    }
                }
            }
            for (OreType ore : EnumUtils.ORE_TYPES) {
                ORES.put(ore, commonTag("ores/" + ore.getResource().getRegistrySuffix()));
            }
        }

        private static TagKey<Item> commonTag(String name) {
            return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", name));
        }

    }

    public static class Blocks {

        private Blocks() {
        }

        public static final Map<IResource, TagKey<Block>> RESOURCE_STORAGE_BLOCKS = new HashMap<>();
        public static final Map<OreType, TagKey<Block>> ORES = new EnumMap<>(OreType.class);

        static {
            for (PrimaryResource resource : EnumUtils.PRIMARY_RESOURCES) {
                if (!resource.isVanilla()) {
                    RESOURCE_STORAGE_BLOCKS.put(resource, commonTag("storage_blocks/" + resource.getRegistrySuffix()));
                    BlockResourceInfo rawResource = resource.getRawResourceBlockInfo();
                    if (rawResource != null) {
                        RESOURCE_STORAGE_BLOCKS.put(rawResource, commonTag("storage_blocks/" + rawResource.getRegistrySuffix()));
                    }
                }
            }
            for (OreType ore : EnumUtils.ORE_TYPES) {
                ORES.put(ore, commonTag("ores/" + ore.getResource().getRegistrySuffix()));
            }
        }

        private static TagKey<Block> commonTag(String name) {
            return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", name));
        }

        private static TagKey<Block> tag(String name) {
            return TagKey.create(Registries.BLOCK, Mekanism.rl(name));
        }
    }

    public static class Biomes {

        private Biomes() {
        }

        public static final TagKey<Biome> SPAWN_ORES = tag("spawn_ores");

        private static TagKey<Biome> tag(String name) {
            return TagKey.create(Registries.BIOME, Mekanism.rl(name));
        }
    }
}