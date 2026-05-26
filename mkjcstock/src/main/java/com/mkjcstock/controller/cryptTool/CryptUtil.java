package com.mkjcstock.controller.cryptTool;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class CryptUtil {
    
    private static final Logger log = LogManager.getLogger(CryptUtil.class);

    // Prevent instantiation of utility class
    private CryptUtil() {
        throw new UnsupportedOperationException("Utility class");
    }

    /**
     * Encodes a plain text string into a Base64 string.
     */
    public static String encode(String value) {
        if (value == null) {
            return null;
        }
        return Base64.getEncoder().encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * Decodes a Base64 encoded string back to plain text.
     */
    public static String decode(String encrypted) {
        if (encrypted == null) {
            return null;
        }
        try {
            byte[] decodedBytes = Base64.getDecoder().decode(encrypted);
            return new String(decodedBytes, StandardCharsets.UTF_8);
        } catch (IllegalArgumentException e) {
            log.error("Failed to decode invalid Base64 payload: {}", encrypted, e);
            throw e; // Rethrow to prevent corrupted data from corrupting application state
        }
    }
}
