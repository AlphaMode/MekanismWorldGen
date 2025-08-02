package me.alphamode.mekanismworldgen.util.text;

import java.util.Locale;

public class TextUtils {
    public static String formatAndCapitalize(String s) {
        boolean isFirst = true;
        StringBuilder ret = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c == '_' || c == ' ') {
                isFirst = true;
                ret.append(' ');
            } else {
                ret.append(isFirst ? Character.toString(c).toUpperCase(Locale.ROOT) : c);
                isFirst = false;
            }
        }
        return ret.toString();
    }
}
