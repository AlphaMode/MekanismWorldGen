package me.alphamode.mekanismworldgen.api.text;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.network.chat.MutableComponent;

/**
 * Helper interface for creating formatted translations in our lang enums
 */
@MethodsReturnNonnullByDefault
public interface ILangEntry extends IHasTranslationKey {

    /**
     * Translates this {@link ILangEntry} using a "smart" replacement scheme to allow for automatic replacements, and coloring to take place.
     */
    default MutableComponent translate() {
        return TextComponentUtil.translate(getTranslationKey());
    }
}