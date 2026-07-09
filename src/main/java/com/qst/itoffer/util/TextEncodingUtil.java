package com.qst.itoffer.util;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.charset.Charset;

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
        if (isUsefulRepair(repaired)) {
            return fixKnownValue(repaired);
        }

        repaired = new String(value.getBytes(Charset.forName("windows-1252")), StandardCharsets.UTF_8);
        if (isUsefulRepair(repaired)) {
            return fixKnownValue(repaired);
        }

        repaired = repairMixedSingleByteUtf8(value);
        return isUsefulRepair(repaired) ? fixKnownValue(repaired) : value;
    }

    private static boolean looksLikeMojibake(String value) {
        for (int i = 0; i < value.length(); i++) {
            int ch = value.charAt(i);
            if ((ch >= 0x00C0 && ch <= 0x00FF)
                    || (ch >= 0x0080 && ch <= 0x009F)
                    || ch == 0x20AC || ch == 0x2018 || ch == 0x2019
                    || ch == 0x201C || ch == 0x201D || ch == 0x2030
                    || ch == 0x017D || ch == 0x017E) {
                return true;
            }
        }
        return false;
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

    private static boolean isUsefulRepair(String value) {
        return containsCjk(value) && value.indexOf('\uFFFD') < 0;
    }

    private static String repairMixedSingleByteUtf8(String value) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        for (int i = 0; i < value.length(); i++) {
            int mapped = singleByteValue(value.charAt(i));
            if (mapped < 0) {
                return value;
            }
            bytes.write(mapped);
        }
        return new String(bytes.toByteArray(), StandardCharsets.UTF_8);
    }

    private static int singleByteValue(char ch) {
        if (ch <= 0xFF) {
            return ch;
        }
        switch (ch) {
            case '\u20AC':
                return 0x80;
            case '\u201A':
                return 0x82;
            case '\u0192':
                return 0x83;
            case '\u201E':
                return 0x84;
            case '\u2026':
                return 0x85;
            case '\u2020':
                return 0x86;
            case '\u2021':
                return 0x87;
            case '\u02C6':
                return 0x88;
            case '\u2030':
                return 0x89;
            case '\u0160':
                return 0x8A;
            case '\u2039':
                return 0x8B;
            case '\u0152':
                return 0x8C;
            case '\u017D':
                return 0x8E;
            case '\u2018':
                return 0x91;
            case '\u2019':
                return 0x92;
            case '\u201C':
                return 0x93;
            case '\u201D':
                return 0x94;
            case '\u2022':
                return 0x95;
            case '\u2013':
                return 0x96;
            case '\u2014':
                return 0x97;
            case '\u02DC':
                return 0x98;
            case '\u2122':
                return 0x99;
            case '\u0161':
                return 0x9A;
            case '\u203A':
                return 0x9B;
            case '\u0153':
                return 0x9C;
            case '\u017E':
                return 0x9E;
            case '\u0178':
                return 0x9F;
            default:
                return -1;
        }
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
