package com.nova.assistant.security;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyProperties;
import android.util.Base64;
import android.util.Log;
import java.security.KeyStore;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/**
 * مدير التشفير الآمن للبيانات الحساسة
 * يستخدم AES-256-GCM عبر Android Keystore لحماية مفاتيح API وبيانات المستخدم
 */
public class SecureDataManager {

    private static final String TAG = "SecureDataManager";
    private static final String KEYSTORE_ALIAS = "nova_ai_secure_key";
    private static final String TRANSFORMATION = "AES/GCM/NoPadding";

    private static volatile SecureDataManager instance;
    private KeyStore keyStore;
    private boolean isInitialized = false;

    private SecureDataManager() {
    }

    public static SecureDataManager getInstance() {
        if (instance == null) {
            synchronized (SecureDataManager.class) {
                if (instance == null) {
                    instance = new SecureDataManager();
                }
            }
        }
        return instance;
    }

    /**
     * تهيئة نظام التشفير مع مخزن المفاتيح الآمن (Android Keystore)
     */
    public boolean init(Context context) {
        try {
            keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);

            if (!keyStore.containsAlias(KEYSTORE_ALIAS)) {
                generateKey();
            }
            isInitialized = true;
            Log.i(TAG, "Security engine initialized with Android Keystore (AES-256-GCM)");
            return true;
        } catch (Exception e) {
            Log.e(TAG, "Security initialization failed: " + e.getMessage());
            return false;
        }
    }

    /**
     * إنشاء مفتاح تشفير آمن في Android Keystore
     */
    private void generateKey() throws Exception {
        KeyGenerator keyGen = KeyGenerator.getInstance(
                KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore");
        keyGen.init(new KeyGenParameterSpec.Builder(
                KEYSTORE_ALIAS,
                KeyProperties.PURPOSE_ENCRYPT | KeyProperties.PURPOSE_DECRYPT)
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setKeySize(256)
                .build());
        keyGen.generateKey();
    }

    /**
     * تشفير البيانات الحساسة باستخدام AES-256-GCM
     */
    public String encryptData(String data) {
        if (!isInitialized || data == null) return data;
        try {
            SecretKey secretKey = (SecretKey) keyStore.getKey(KEYSTORE_ALIAS, null);
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            byte[] iv = new byte[12];
            new java.security.SecureRandom().nextBytes(iv);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey, new GCMParameterSpec(128, iv));
            byte[] encrypted = cipher.doFinal(data.getBytes("UTF-8"));
            byte[] result = new byte[iv.length + encrypted.length];
            System.arraycopy(iv, 0, result, 0, iv.length);
            System.arraycopy(encrypted, 0, result, iv.length, encrypted.length);
            return Base64.encodeToString(result, Base64.NO_WRAP);
        } catch (Exception e) {
            Log.e(TAG, "encryptData failed: " + e.getMessage());
            return data;
        }
    }

    /**
     * فك تشفير البيانات
     */
    public String decryptData(String encryptedData) {
        if (!isInitialized || encryptedData == null) return encryptedData;
        try {
            byte[] combined = Base64.decode(encryptedData, Base64.NO_WRAP);
            byte[] iv = new byte[12];
            System.arraycopy(combined, 0, iv, 0, 12);
            byte[] encrypted = new byte[combined.length - 12];
            System.arraycopy(combined, 12, encrypted, 0, encrypted.length);
            SecretKey secretKey = (SecretKey) keyStore.getKey(KEYSTORE_ALIAS, null);
            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            cipher.init(Cipher.DECRYPT_MODE, secretKey, new GCMParameterSpec(128, iv));
            byte[] decrypted = cipher.doFinal(encrypted);
            return new String(decrypted, "UTF-8");
        } catch (Exception e) {
            Log.e(TAG, "decryptData failed: " + e.getMessage());
            return "";
        }
    }

    /**
     * تشفير SHA-256 للبصمات الرقمية
     */
    public String sha256Hash(String data) {
        try {
            java.security.MessageDigest digest = java.security.MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(data.getBytes("UTF-8"));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception e) {
            Log.e(TAG, "sha256Hash failed: " + e.getMessage());
            return "";
        }
    }

    /**
     * تشفير مفتاح API قبل تخزينه
     */
    public String encryptApiKey(String apiKey) {
        return encryptData(apiKey);
    }

    /**
     * فك تشفير مفتاح API
     */
    public String decryptApiKey(String encryptedApiKey) {
        return decryptData(encryptedApiKey);
    }

    /**
     * تشفير بيانات المستخدم الحساسة
     */
    public String encryptUserData(String data) {
        return encryptData(data);
    }

    /**
     * فك تشفير بيانات المستخدم
     */
    public String decryptUserData(String encryptedData) {
        return decryptData(encryptedData);
    }

    /**
     * إنشاء بصمة تشفيرية للبيانات
     */
    public String createDataFingerprint(String data) {
        return sha256Hash(data);
    }

    /**
     * التحقق من توفر المحرك
     */
    public boolean isNativeEngineAvailable() {
        return isInitialized;
    }

    public boolean isInitialized() {
        return isInitialized;
    }
}
