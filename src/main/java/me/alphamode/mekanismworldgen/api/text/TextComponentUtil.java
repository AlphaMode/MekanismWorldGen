package me.alphamode.mekanismworldgen.api.text;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;

public class TextComponentUtil {

    private static final Component TEXT_NULL = getString("null");

    private TextComponentUtil() {
    }

    /**
     * Helper to apply an integer color style to a given text component.
     *
     * @param component Component to color.
     * @param color     RGB color to apply.
     *
     * @return Colored component.
     */
    public static MutableComponent color(MutableComponent component, int color) {
        return component.setStyle(component.getStyle()
                .withColor(TextColor.fromRgb(color)));
    }

    /**
     * Helper to call the constructor for string text components and also convert any non-breaking spaces to spaces so that they render properly.
     *
     * @param component String
     *
     * @return String Text Component.
     */
    public static MutableComponent getString(String component) {
        return Component.literal(cleanString(component));
    }

    /**
     * Helper to clean up strings and convert any non-breaking spaces to spaces so that they render properly.
     *
     * @param component String
     *
     * @return Cleaned string
     */
    private static String cleanString(String component) {
        return component.replace("\u00A0", " ")//non-breaking space
                .replace("\u202f", " ");//narrow non-breaking space
    }

    /**
     * Helper to call the constructor for translation text components in case we end up ever needing to do any extra processing.
     *
     * @param key  Translation Key.
     *
     * @return Translation Text Component.
     */
    public static MutableComponent translate(String key) {
        return Component.translatable(key);
    }

    /**
     * Helper to call the constructor for translation text components in case we end up ever needing to do any extra processing.
     *
     * @param key  Translation Key.
     * @param args Arguments.
     *
     * @return Translation Text Component.
     */
    public static MutableComponent translate(String key, Object... args) {
        return Component.translatable(key, args);
    }

    private static boolean hasStyleType(Style current, ChatFormatting formatting) {
        return switch (formatting) {
            case OBFUSCATED -> current.isObfuscated();
            case BOLD -> current.isBold();
            case STRIKETHROUGH -> current.isStrikethrough();
            case UNDERLINE -> current.isUnderlined();
            case ITALIC -> current.isItalic();
            case RESET -> current.isEmpty();
            default -> current.getColor() != null;
        };
    }
}