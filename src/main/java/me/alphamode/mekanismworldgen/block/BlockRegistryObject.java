package me.alphamode.mekanismworldgen.block;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

public class BlockRegistryObject<BLOCK extends Block, ITEM extends Item> implements ItemLike {
    private final BLOCK block;
    private final ITEM item;

    public BlockRegistryObject(BLOCK blockRegistryObject, ITEM itemRegistryObject) {
        this.block = blockRegistryObject;
        this.item = itemRegistryObject;
    }

    public BLOCK value() {
        return block;
    }

    @NotNull
    public BlockState defaultState() {
        return block.defaultBlockState();
    }

    @NotNull
    @Override
    public ITEM asItem() {
        return item;
    }
}
