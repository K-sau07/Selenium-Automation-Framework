package com.automation.utils;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

/**
 * CryptoUtil - AES-128 encryption/decryption for test credentials.
 *
 * Extra Credit: Passwords are stored encrypted in TestData.xlsx.
 * This utility decrypts them at runtime so no plaintext passwords
 * are visible in the spreadsheet.
 *
 * Algorithm : AES/CBC/PKCS5Padding (128-bit key)
 * Key        : 16-char secret (defined below)
 * IV         : 16-char initialization vector (defined below)
 *
 * To re-generate encrypted values: put credentials in main()
 * and run it once, then paste output into TestData.xlsx.
 */
public class CryptoUtil {

    // 16-character AES-128 key (do NOT change after encrypting)
    private static final String SECRET_KEY  = "NEU@Info6255!2026";
    // 16-character initialization vector
    private static final String INIT_VECTOR = "RandomIV@INFO625";

    /**
     * Encrypt plaintext → Base64 ciphertext.
     * Use once to generate values for TestData.xlsx.
     */
    public static String encrypt(String plainText) throws Exception {
        IvParameterSpec iv  = new IvParameterSpec(INIT_VECTOR.getBytes("UTF-8"));
        SecretKeySpec key   = new SecretKeySpec(SECRET_KEY.substring(0, 16).getBytes("UTF-8"), "AES");
        Cipher cipher       = Cipher.getInstance("AES/CBC/PKCS5PADDING");
        cipher.init(Cipher.ENCRYPT_MODE, key, iv);
        byte[] encrypted    = cipher.doFinal(plainText.getBytes("UTF-8"));
        return Base64.getEncoder().encodeToString(encrypted);
    }

    /**
     * Decrypt Base64 ciphertext → plaintext.
     * Called at runtime by ExcelUtil when reading credentials.
     * Safe fallback: if value is not encrypted, returns as-is.
     */
    public static String decrypt(String cipherText) {
        try {
            IvParameterSpec iv  = new IvParameterSpec(INIT_VECTOR.getBytes("UTF-8"));
            SecretKeySpec key   = new SecretKeySpec(SECRET_KEY.substring(0, 16).getBytes("UTF-8"), "AES");
            Cipher cipher       = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(Cipher.DECRYPT_MODE, key, iv);
            byte[] decoded      = Base64.getDecoder().decode(cipherText);
            return new String(cipher.doFinal(decoded), "UTF-8");
        } catch (Exception e) {
            return cipherText; // Not encrypted — return as-is
        }
    }

    /**
     * Run this once to generate encrypted values for TestData.xlsx.
     * Right-click → Run 'CryptoUtil.main()'
     */
    public static void main(String[] args) throws Exception {
        // Replace with actual credentials, run once, then reset back
        String username    = "your_username@northeastern.edu";
        String password    = "your_password";
        String neuUsername = "your_neu_username";
        String neuPassword = "your_neu_password";

        System.out.println("=== Encrypted Values for TestData.xlsx ===");
        System.out.println("username    : " + encrypt(username));
        System.out.println("password    : " + encrypt(password));
        System.out.println("neuUsername : " + encrypt(neuUsername));
        System.out.println("neuPassword : " + encrypt(neuPassword));
        System.out.println("==========================================");
    }
}
