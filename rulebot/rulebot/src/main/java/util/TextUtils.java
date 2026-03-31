package com.chatbot.rulebot.util;

import java.text.Normalizer;
import java.util.Locale;

public class TextUtils {
    public static String normalize(String s) {
        if (s == null) return "";
        return Normalizer.normalize(s, Normalizer.Form.NFD)
                .replaceAll("[^\\p{ASCII}]", "")
                .toLowerCase(Locale.ROOT)
                .trim();
    }
}
