package me.alphamode.mekanismworldgen.registries;

import me.alphamode.mekanismworldgen.Mekanism;
import me.alphamode.mekanismworldgen.block.BlockOre;
import me.alphamode.mekanismworldgen.block.BlockRegistryObject;
import me.alphamode.mekanismworldgen.block.BlockResource;
import me.alphamode.mekanismworldgen.item.block.ItemBlockMekanism;
import me.alphamode.mekanismworldgen.item.block.ItemBlockTooltip;
import me.alphamode.mekanismworldgen.resource.BlockResourceInfo;
import me.alphamode.mekanismworldgen.resource.IResource;
import me.alphamode.mekanismworldgen.resource.PrimaryResource;
import me.alphamode.mekanismworldgen.resource.ore.OreBlockType;
import me.alphamode.mekanismworldgen.resource.ore.OreType;
import me.alphamode.mekanismworldgen.util.EnumUtils;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;

public class MekanismBlocks {

    public static final Map<IResource, BlockRegistryObject<?, ?>> PROCESSED_RESOURCE_BLOCKS = new LinkedHashMap<>();
    public static final Map<OreType, OreBlockType> ORES = new LinkedHashMap<>();

    public static void init() {}

    public static final BlockRegistryObject<Block, BlockItem> SALT_BLOCK = register("block_salt", BlockBehaviour.Properties.of().strength(0.5F).sound(SoundType.SAND).instrument(NoteBlockInstrument.SNARE));

    static {
        // resource blocks
        for (PrimaryResource resource : EnumUtils.PRIMARY_RESOURCES) {
            if (resource.getResourceBlockInfo() != null) {
                PROCESSED_RESOURCE_BLOCKS.put(resource, registerResourceBlock(resource.getResourceBlockInfo()));
            }
            BlockResourceInfo rawResource = resource.getRawResourceBlockInfo();
            if (rawResource != null) {
                PROCESSED_RESOURCE_BLOCKS.put(rawResource, registerResourceBlock(rawResource));
            }
        }
        // ores
        for (OreType ore : EnumUtils.ORE_TYPES) {
            ORES.put(ore, registerOre(ore));
        }
    }

    private static BlockRegistryObject<BlockResource, ItemBlockMekanism<BlockResource>> registerResourceBlock(BlockResourceInfo resource) {
        return register("block_" + resource.getRegistrySuffix(), () -> new BlockResource(resource), (block, properties) -> {
            if (!block.getResourceInfo().burnsInFire()) {
                properties = properties.fireResistant();
            }
            return new ItemBlockMekanism<>(block, properties);
        });
    }

    private static OreBlockType registerOre(OreType ore) {
        String name = ore.getResource().getRegistrySuffix() + "_ore";
        BlockRegistryObject<BlockOre, ItemBlockTooltip<BlockOre>> stoneOre = registerBlock(name, () -> new BlockOre(ore));
        BlockRegistryObject<BlockOre, ItemBlockTooltip<BlockOre>> deepslateOre = register("deepslate_" + name,
                () -> new BlockOre(ore, BlockBehaviour.Properties.ofLegacyCopy(stoneOre.value()).mapColor(MapColor.DEEPSLATE)
                        .strength(4.5F, 3).sound(SoundType.DEEPSLATE)), ItemBlockTooltip::new);
        return new OreBlockType(stoneOre, deepslateOre);
    }

    public static BlockRegistryObject<Block, BlockItem> register(String name, BlockBehaviour.Properties properties) {
        return register(name, () -> new Block(/*BlockStateHelper.applyLightLevelAdjustments(*/properties/*)*/), BlockItem::new);
    }

    private static <BLOCK extends Block> BlockRegistryObject<BLOCK, ItemBlockTooltip<BLOCK>> registerBlock(String name,
                                                                                                                             Supplier<? extends BLOCK> blockSupplier) {
        return register(name, blockSupplier, ItemBlockTooltip::new);
    }

    public static <BLOCK extends Block> BlockRegistryObject<BLOCK, ItemBlockTooltip<BLOCK>> registerDetails(String name, Supplier<? extends BLOCK> blockSupplier) {
        return register(name, blockSupplier, (block, properties) -> new ItemBlockTooltip<>(block, true, properties));
    }

    public static <BLOCK extends Block, ITEM extends BlockItem> BlockRegistryObject<BLOCK, ITEM> register(String name, Supplier<? extends BLOCK> blockSupplier,
                                                                                                   BiFunction<BLOCK, Item.Properties, ITEM> itemCreator) {
        return registerAdvanced(name, blockSupplier, block -> {
            Item.Properties properties = new Item.Properties();
            return itemCreator.apply(block, properties);
        }, BlockRegistryObject::new);
    }

    public static <BLOCK extends Block, ITEM extends BlockItem> BlockRegistryObject<BLOCK, ITEM> registerAdvanced(String name,
                                                                                                                                        Supplier<? extends BLOCK> primarySupplier, Function<BLOCK, ITEM> secondarySupplier, BiFunction<BLOCK,
                    ITEM, BlockRegistryObject<BLOCK, ITEM>> objectWrapper) {
        BLOCK primaryObject = Registry.register(BuiltInRegistries.BLOCK, Mekanism.rl(name), primarySupplier.get());
        return objectWrapper.apply(primaryObject, Registry.register(BuiltInRegistries.ITEM, Mekanism.rl(name), secondarySupplier.apply(primaryObject)));
    }
}
