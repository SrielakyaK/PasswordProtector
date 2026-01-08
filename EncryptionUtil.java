package com.example.passwordprotector.util;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

/**
 * Utility for simple AES encrypt/decrypt. The AES key is read from the
 * environment variable PASSWORD_KEY or system property 'password.key'. If
 * not provided, a safe default is used (for demo only).
 */
public class EncryptionUtil {
    // Default key (16 chars). For production, set PASSWORD_KEY env var.
    private static final String DEFAULT_KEY = "MySuperSecretKey";

    private static byte[] getAesKey() {
        String key = System.getenv("PASSWORD_KEY");
        if (key == null || key.isEmpty()) {
            key = System.getProperty("password.key");
        }
        if (key == null || key.isEmpty()) {
            key = DEFAULT_KEY;
        }
        // Normalize to 16 bytes (AES-128). Truncate or pad with zeros as needed.
        byte[] keyBytes = key.getBytes(StandardCharsets.UTF_8);
        byte[] key16 = new byte[16];
        System.arraycopy(keyBytes, 0, key16, 0, Math.min(keyBytes.length, 16));
        return key16;
    }

    public static String encrypt(String text) {
        try {
            SecretKeySpec secretKey = new SecretKeySpec(getAesKey(), "AES");
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            byte[] encrypted = cipher.doFinal(text.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(encrypted);
        } catch (Exception e) {
            return null;
        }
    }

    public static String decrypt(String encryptedText) {
        try {
            SecretKeySpec secretKey = new SecretKeySpec(getAesKey(), "AES");
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            byte[] decrypted = cipher.doFinal(Base64.getDecoder().decode(encryptedText));
            return new String(decrypted, StandardCharsets.UTF_8);
        } catch (Exception e) {
            return null;
        }
    }
}
