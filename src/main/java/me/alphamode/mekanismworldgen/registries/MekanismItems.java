package me.alphamode.mekanismworldgen.registries;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.Table;
import me.alphamode.mekanismworldgen.Mekanism;
import me.alphamode.mekanismworldgen.resource.IResource;
import me.alphamode.mekanismworldgen.resource.PrimaryResource;
import me.alphamode.mekanismworldgen.resource.ResourceType;
import me.alphamode.mekanismworldgen.util.EnumUtils;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

import java.util.function.Function;
import java.util.function.Supplier;

public class MekanismItems {

    private MekanismItems() {
    }

    public static final Table<ResourceType, PrimaryResource, Item> PROCESSED_RESOURCES = HashBasedTable.create();

    public static final Item SALT = register("salt");

    public static final Item FLUORITE_GEM = register("fluorite_gem");

    public static void init() {}

    static {
        for (ResourceType type : EnumUtils.RESOURCE_TYPES) {
            for (PrimaryResource resource : EnumUtils.PRIMARY_RESOURCES) {
                if (resource.has(type)) {
                    PROCESSED_RESOURCES.put(type, resource, registerResource(type, resource));
                }
            }
        }
    }

    private static Item registerResource(ResourceType type, IResource resource) {
        return register(type.getRegistryPrefix() + "_" + resource.getRegistrySuffix());
    }

    public static Item register(String name) {
        return registerItem(name, Item::new);
    }

    public static <ITEM extends Item> ITEM registerItem(String name, Function<Item.Properties, ITEM> sup) {
        return register(name, () -> sup.apply(new Item.Properties()));
    }

    public static  <ITEM extends Item> ITEM register(String name, Supplier<? extends ITEM> sup) {
        return Registry.register(BuiltInRegistries.ITEM, Mekanism.rl(name), sup.get());
    }
}
