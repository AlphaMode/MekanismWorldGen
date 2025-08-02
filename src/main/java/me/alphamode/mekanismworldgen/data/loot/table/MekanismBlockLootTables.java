package me.alphamode.mekanismworldgen.data.loot.table;

import me.alphamode.mekanismworldgen.registries.MekanismBlocks;
import me.alphamode.mekanismworldgen.registries.MekanismItems;
import me.alphamode.mekanismworldgen.resource.PrimaryResource;
import me.alphamode.mekanismworldgen.resource.ResourceType;
import me.alphamode.mekanismworldgen.resource.ore.OreBlockType;
import me.alphamode.mekanismworldgen.resource.ore.OreType;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

public class MekanismBlockLootTables extends FabricBlockLootTableProvider {
    public MekanismBlockLootTables(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        add(block -> createSingleItemTableWithSilkTouch(block, MekanismItems.SALT, ConstantValue.exactly(4)), MekanismBlocks.SALT_BLOCK.value());
        add(block -> droppingWithFortuneOrRandomly(block, MekanismItems.FLUORITE_GEM, UniformGenerator.between(2, 4)), MekanismBlocks.ORES.get(OreType.FLUORITE));
        add(block -> createOreDrop(block, MekanismItems.PROCESSED_RESOURCES.get(ResourceType.RAW, PrimaryResource.OSMIUM)), MekanismBlocks.ORES.get(OreType.OSMIUM));
        add(block -> createOreDrop(block, MekanismItems.PROCESSED_RESOURCES.get(ResourceType.RAW, PrimaryResource.TIN)), MekanismBlocks.ORES.get(OreType.TIN));
        add(block -> createOreDrop(block, MekanismItems.PROCESSED_RESOURCES.get(ResourceType.RAW, PrimaryResource.LEAD)), MekanismBlocks.ORES.get(OreType.LEAD));
        add(block -> createOreDrop(block, MekanismItems.PROCESSED_RESOURCES.get(ResourceType.RAW, PrimaryResource.URANIUM)), MekanismBlocks.ORES.get(OreType.URANIUM));
    }

    protected LootTable.Builder droppingWithFortuneOrRandomly(Block block, Item item, UniformGenerator range) {
        return createSilkTouchDispatchTable(block, applyExplosionDecay(block, LootItem.lootTableItem(item)
                .apply(SetItemCountFunction.setCount(range))
                .apply(ApplyBonusCount.addOreBonusCount(this.registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE)))
        ));
    }

    @SafeVarargs
    protected final void add(Function<Block, LootTable.Builder> factory, Block... blockProviders) {
        for (Block blockProvider : blockProviders) {
            add(blockProvider, factory);
        }
    }

    protected void add(Function<Block, LootTable.Builder> factory, OreBlockType... oreTypes) {
        for (OreBlockType oreType : oreTypes) {
            add(oreType.stone().value(), factory);
            add(oreType.deepslate().value(), factory);
        }
    }
}
