package com.qst.itoffer.util;

import java.nio.charset.StandardCharsets;

public class TextEncodingUtil {

    private TextEncodingUtil() {
    }

    public static String fixMojibake(String value) {
        if (value == null || value.isEmpty()) {
            return value;
        }

        String repaired = repairIso88591Utf8(value);
        if (!repaired.equals(value)) {
            return repaired;
        }

        return fixKnownValue(value);
    }

    public static String normalizeGender(String value) {
        String fixedValue = fixMojibake(value);
        if ("鐢�".equals(fixedValue) || "鐢?".equals(fixedValue)) {
            return "男";
        }
        if ("濂�".equals(fixedValue) || "濂?".equals(fixedValue)) {
            return "女";
        }
        return fixedValue;
    }

    public static String normalizeJobExperience(String value) {
        String fixedValue = fixMojibake(value);
        if ("0".equals(fixedValue)) {
            return "";
        }
        return fixedValue;
    }

    private static String repairIso88591Utf8(String value) {
        if (!looksLikeMojibake(value)) {
            return value;
        }
        String repaired = new String(value.getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);
        return containsCjk(repaired) ? fixKnownValue(repaired) : value;
    }

    private static boolean looksLikeMojibake(String value) {
        return value.indexOf('Ã') >= 0 || value.indexOf('Â') >= 0
                || value.indexOf('å') >= 0 || value.indexOf('æ') >= 0
                || value.indexOf('ç') >= 0 || value.indexOf('ä') >= 0;
    }

    private static boolean containsCjk(String value) {
        for (int i = 0; i < value.length(); i++) {
            Character.UnicodeBlock block = Character.UnicodeBlock.of(value.charAt(i));
            if (block == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS
                    || block == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A
                    || block == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS) {
                return true;
            }
        }
        return false;
    }

    private static String fixKnownValue(String value) {
        if ("鍒氬垰鍙傚姞宸ヤ綔".equals(value)) {
            return "刚刚参加工作";
        }
        if ("宸插伐浣滀竴骞�".equals(value) || "宸插伐浣滀竴骞?".equals(value)) {
            return "已工作一年";
        }
        if ("宸插伐浣滀簩骞�".equals(value) || "宸插伐浣滀簩骞?".equals(value)) {
            return "已工作二年";
        }
        if ("宸插伐浣滀笁骞�".equals(value) || "宸插伐浣滀笁骞?".equals(value)) {
            return "已工作三年";
        }
        if ("宸插伐浣滀笁骞翠互涓�".equals(value) || "宸插伐浣滀笁骞翠互涓?".equals(value)) {
            return "已工作三年以上";
        }
        return value;
    }
}
