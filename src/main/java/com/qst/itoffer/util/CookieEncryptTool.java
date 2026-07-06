package com.qst.itoffer.util;

import org.apache.commons.codec.binary.Base64;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;

public class CookieEncryptTool {
    public static String encodeBase64(String cleartext) {
        return new String(Base64.encodeBase64(cleartext.getBytes(StandardCharsets.UTF_8)));
    }

    public static String decodeBase64(String ciphertext) {
        try {
            return new String(Base64.decodeBase64(ciphertext.getBytes()), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return "";
    }
}
