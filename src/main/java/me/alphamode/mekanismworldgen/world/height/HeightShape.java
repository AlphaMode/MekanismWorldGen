package me.alphamode.mekanismworldgen.world.height;

import me.alphamode.mekanismworldgen.MekanismLang;
import me.alphamode.mekanismworldgen.api.text.IHasTranslationKey.IHasEnumNameTranslationKey;
import me.alphamode.mekanismworldgen.api.text.ILangEntry;
import org.jetbrains.annotations.NotNull;

public enum HeightShape implements IHasEnumNameTranslationKey {
    TRAPEZOID(MekanismLang.HEIGHT_SHAPE_TRAPEZOID),
    UNIFORM(MekanismLang.HEIGHT_SHAPE_UNIFORM);

    private final ILangEntry langEntry;

    HeightShape(ILangEntry langEntry) {
        this.langEntry = langEntry;
    }

    @NotNull
    @Override
    public String getTranslationKey() {
        return langEntry.getTranslationKey();
    }
}