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

        public static final TagKey<Item> SALT = tag("salt");
        public static final TagKey<Item> FLUORITE_GEM = tag("fluorite_gem");
        public static final TagKey<Item> SALT_BLOCK = tag("salt_block");
        public static final TagKey<Item> DIMENSIONAL_STABILIZER = tag("dimensional_stabilizer");
        public static final TagKey<Item> PERSONAL_BARREL = tag("personal_barrel");

        public static final TagKey<Item> GEMS = commonTag("gems");
        public static final TagKey<Item> GEMS_FLUORITE = commonTag("gems/fluorite");
        public static final TagKey<Item> SALTS = commonTag("salts");
        public static final TagKey<Item> CLUMPS = commonTag("clumps");
        public static final TagKey<Item> CRYSTALS = commonTag("crystals");
        public static final TagKey<Item> DIRTY_DUSTS = commonTag("dirty_dusts");
        public static final TagKey<Item> SHARDS = commonTag("shards");

        public static final TagKey<Item> MODULES = tag("modules");
        public static final TagKey<Item> MODULES_ATTACK = tag("modules/attack");
        public static final TagKey<Item> MODULES_UTILITY = tag("modules/utility");
        public static final TagKey<Item> MODULES_MOVEMENT = tag("modules/movement");
        public static final TagKey<Item> MODULES_VISION = tag("modules/vision");
        public static final TagKey<Item> MODULES_MINING = tag("modules/mining");
        public static final TagKey<Item> MODULES_ENERGY = tag("modules/energy");

        public static final TagKey<Item> INGOTS_LEAD = commonTag("ingots/lead");
        public static final TagKey<Item> INGOTS_OSMIUM = commonTag("ingots/osmium");
        public static final TagKey<Item> INGOTS_TIN = commonTag("ingots/tin");
        public static final TagKey<Item> INGOTS_URANIUM = commonTag("ingots/uranium");

        public static final TagKey<Item> NUGGETS_LEAD = commonTag("nuggets/lead");
        public static final TagKey<Item> NUGGETS_OSMIUM = commonTag("nuggets/osmium");
        public static final TagKey<Item> NUGGETS_TIN = commonTag("nuggets/tin");
        public static final TagKey<Item> NUGGETS_URANIUM = commonTag("nuggets/uranium");

        public static final TagKey<Item> DUSTS_COPPER = commonTag("dusts/copper");
        public static final TagKey<Item> DUSTS_GOLD = commonTag("dusts/gold");
        public static final TagKey<Item> DUSTS_IRON = commonTag("dusts/iron");
        public static final TagKey<Item> DUSTS_LEAD = commonTag("dusts/lead");
        public static final TagKey<Item> DUSTS_OSMIUM = commonTag("dusts/osmium");
        public static final TagKey<Item> DUSTS_TIN = commonTag("dusts/tin");
        public static final TagKey<Item> DUSTS_URANIUM = commonTag("dusts/uranium");

        public static final TagKey<Item> RAW_MATERIALS_LEAD = commonTag("raw_materials/lead");
        public static final TagKey<Item> RAW_MATERIALS_OSMIUM = commonTag("raw_materials/osmium");
        public static final TagKey<Item> RAW_MATERIALS_TIN = commonTag("raw_materials/tin");
        public static final TagKey<Item> RAW_MATERIALS_URANIUM = commonTag("raw_materials/uranium");

        public static final TagKey<Item> BUCKETS = commonTag("buckets");
        public static final TagKey<Item> FLUID_BUCKETS = tag("fluid_buckets");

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

        private static TagKey<Item> tag(String name) {
            return TagKey.create(Registries.ITEM, Mekanism.rl(name));
        }
    }

    public static class Blocks {

        private Blocks() {
        }

        public static final Map<IResource, TagKey<Block>> RESOURCE_STORAGE_BLOCKS = new HashMap<>();
        public static final Map<OreType, TagKey<Block>> ORES = new EnumMap<>(OreType.class);

        public static final TagKey<Block> SALT_BLOCK = tag("salt_block");
        public static final TagKey<Block> DIMENSIONAL_STABILIZER = tag("dimensional_stabilizer");
        public static final TagKey<Block> PERSONAL_BARREL = tag("personal_barrel");

        public static final TagKey<Block> STORAGE_BLOCKS = commonTag("storage_blocks");
        public static final TagKey<Block> STORAGE_BLOCKS_BIO_FUEL = commonTag("storage_blocks/bio_fuel");
        public static final TagKey<Block> STORAGE_BLOCKS_BRONZE = commonTag("storage_blocks/bronze");
        public static final TagKey<Block> STORAGE_BLOCKS_CHARCOAL = commonTag("storage_blocks/charcoal");
        public static final TagKey<Block> STORAGE_BLOCKS_FLUORITE = commonTag("storage_blocks/fluorite");
        public static final TagKey<Block> STORAGE_BLOCKS_REFINED_GLOWSTONE = commonTag("storage_blocks/refined_glowstone");
        public static final TagKey<Block> STORAGE_BLOCKS_REFINED_OBSIDIAN = commonTag("storage_blocks/refined_obsidian");
        public static final TagKey<Block> STORAGE_BLOCKS_SALT = commonTag("storage_blocks/salt");
        public static final TagKey<Block> STORAGE_BLOCKS_STEEL = commonTag("storage_blocks/steel");

        public static final TagKey<Block> MEKANISM_MACHINES = tag("machines");
        public static final TagKey<Block> CONTAINERS = tag("containers");
        public static final TagKey<Block> FLUID_BLOCKS = tag("fluid_blocks");

        public static final TagKey<Block> MINEABLE_WITH_PICKAXE = BlockTags.MINEABLE_WITH_PICKAXE;
        public static final TagKey<Block> NEEDS_IRON_TOOL = BlockTags.NEEDS_IRON_TOOL;
        public static final TagKey<Block> NEEDS_DIAMOND_TOOL = BlockTags.NEEDS_DIAMOND_TOOL;

        public static final TagKey<Block> ORES_LEAD = commonTag("ores/lead");
        public static final TagKey<Block> ORES_OSMIUM = commonTag("ores/osmium");
        public static final TagKey<Block> ORES_TIN = commonTag("ores/tin");
        public static final TagKey<Block> ORES_URANIUM = commonTag("ores/uranium");

        public static final TagKey<Block> ORES_IN_GROUND_STONE = commonTag("ores_in_ground/stone");
        public static final TagKey<Block> ORES_IN_GROUND_DEEPSLATE = commonTag("ores_in_ground/deepslate");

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

    public static class Fluids {

        private Fluids() {
        }

        public static final TagKey<net.minecraft.world.level.material.Fluid> BRINE = tag("brine");
        public static final TagKey<net.minecraft.world.level.material.Fluid> CHLORINE = tag("chlorine");
        public static final TagKey<net.minecraft.world.level.material.Fluid> ETHENE = tag("ethene");
        public static final TagKey<net.minecraft.world.level.material.Fluid> HEAVY_WATER = tag("heavy_water");
        public static final TagKey<net.minecraft.world.level.material.Fluid> HYDROFLUORIC_ACID = tag("hydrofluoric_acid");
        public static final TagKey<net.minecraft.world.level.material.Fluid> HYDROGEN = tag("hydrogen");
        public static final TagKey<net.minecraft.world.level.material.Fluid> HYDROGEN_CHLORIDE = tag("hydrogen_chloride");
        public static final TagKey<net.minecraft.world.level.material.Fluid> LITHIUM = tag("lithium");
        public static final TagKey<net.minecraft.world.level.material.Fluid> NUTRITIONAL_PASTE = tag("nutritional_paste");
        public static final TagKey<net.minecraft.world.level.material.Fluid> OXYGEN = tag("oxygen");
        public static final TagKey<net.minecraft.world.level.material.Fluid> SODIUM = tag("sodium");
        public static final TagKey<net.minecraft.world.level.material.Fluid> STEAM = tag("steam");
        public static final TagKey<net.minecraft.world.level.material.Fluid> SULFURIC_ACID = tag("sulfuric_acid");
        public static final TagKey<net.minecraft.world.level.material.Fluid> SULFUR_DIOXIDE = tag("sulfur_dioxide");
        public static final TagKey<net.minecraft.world.level.material.Fluid> SULFUR_TRIOXIDE = tag("sulfur_trioxide");
        public static final TagKey<net.minecraft.world.level.material.Fluid> SUPERHEATED_SODIUM = tag("superheated_sodium");
        public static final TagKey<net.minecraft.world.level.material.Fluid> URANIUM_HEXAFLUORIDE = tag("uranium_hexafluoride");
        public static final TagKey<net.minecraft.world.level.material.Fluid> URANIUM_OXIDE = tag("uranium_oxide");

        public static final TagKey<net.minecraft.world.level.material.Fluid> GASES = tag("gases");
        public static final TagKey<net.minecraft.world.level.material.Fluid> LIQUIDS = tag("liquids");
        public static final TagKey<net.minecraft.world.level.material.Fluid> ACIDS = tag("acids");
        public static final TagKey<net.minecraft.world.level.material.Fluid> RADIOACTIVE = tag("radioactive");

        private static TagKey<net.minecraft.world.level.material.Fluid> tag(String name) {
            return TagKey.create(Registries.FLUID, Mekanism.rl(name));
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