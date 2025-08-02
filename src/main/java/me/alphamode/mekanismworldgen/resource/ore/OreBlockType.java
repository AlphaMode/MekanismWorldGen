package me.alphamode.mekanismworldgen.resource.ore;

import me.alphamode.mekanismworldgen.block.BlockOre;
import me.alphamode.mekanismworldgen.block.BlockRegistryObject;
import me.alphamode.mekanismworldgen.item.block.ItemBlockTooltip;

public record OreBlockType(BlockRegistryObject<BlockOre, ItemBlockTooltip<BlockOre>> stone,
                           BlockRegistryObject<BlockOre, ItemBlockTooltip<BlockOre>> deepslate) {
}