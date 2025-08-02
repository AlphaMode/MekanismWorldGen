package me.alphamode.mekanismworldgen.block.interfaces;

import me.alphamode.mekanismworldgen.api.text.ILangEntry;
import org.jetbrains.annotations.NotNull;

public interface IHasDescription {

    @NotNull
    ILangEntry getDescription();
}
