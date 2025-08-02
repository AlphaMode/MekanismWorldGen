package me.alphamode.mekanismworldgen.util;

import me.alphamode.mekanismworldgen.resource.PrimaryResource;
import me.alphamode.mekanismworldgen.resource.ResourceType;
import me.alphamode.mekanismworldgen.resource.ore.OreType;

public class EnumUtils {
    /**
     * Cached value of {@link OreType#values()}. DO NOT MODIFY THIS LIST.
     */
    public static final OreType[] ORE_TYPES = OreType.values();

    /**
     * Cached value of {@link PrimaryResource#values()}. DO NOT MODIFY THIS LIST.
     */
    public static final PrimaryResource[] PRIMARY_RESOURCES = PrimaryResource.values();

    /**
     * Cached value of {@link ResourceType#values()}. DO NOT MODIFY THIS LIST.
     */
    public static final ResourceType[] RESOURCE_TYPES = ResourceType.values();
}