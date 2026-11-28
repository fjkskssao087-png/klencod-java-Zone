package com.nova.assistant.security;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;

/**
 * مدير الروت والتحكم الكامل في الجهاز
 * يوفر صلاحيات متقدمة للأجهزة التي تعمل بالروت
 */
public class RootManager {

    private static final String TAG = "RootManager";
    private final Context context;
    private boolean isRootAvailable = false;
    private boolean isInitialized = false;

    public RootManager(Context context) {
        this.context = context;
    }

    /**
     * تهيئة مدير الروت
     */
    public void initialize() {
        try {
            isRootAvailable = checkRootAccess();
            isInitialized = true;
            Log.i(TAG, "RootManager initialized. Root available: " + isRootAvailable);
        } catch (Exception e) {
            Log.e(TAG, "RootManager initialization failed: " + e.getMessage());
        }
    }

    /**
     * التحقق من توفر صلاحيات الروت
     */
    public boolean checkRootAccess() {
        try {
            // التحقق من وجود ملفات الروت الشائعة
            String[] rootPaths = {
                    "/system/bin/su",
                    "/system/xbin/su",
                    "/sbin/su",
                    "/system/su",
                    "/system/bin/.ext/.su",
                    "/data/local/xbin/su",
                    "/data/local/bin/su",
                    "/data/local/su",
                    "/su/bin/su"
            };

            for (String path : rootPaths) {
                if (new File(path).exists()) {
                    return true;
                }
            }

            // اختبار تنفيذ أمر su
            Process process = Runtime.getRuntime().exec("su -c id");
            java.io.BufferedReader reader = new java.io.BufferedReader(
                    new java.io.InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains("uid=0")) {
                    process.destroy();
                    return true;
                }
            }
            process.destroy();

        } catch (Exception e) {
            Log.e(TAG, "Root check failed: " + e.getMessage());
        }
        return false;
    }

    /**
     * التحقق من تهيئة المدير
     */
    public boolean isInitialized() {
        return isInitialized;
    }

    /**
     * التحقق من توفر الروت
     */
    public boolean isRootAvailable() {
        return isRootAvailable;
    }

    /**
     * تنفيذ أمر عبر الروت
     */
    public boolean executeRootCommand(String command) {
        if (!isRootAvailable) {
            Log.w(TAG, "Root not available for command: " + command);
            return false;
        }
        try {
            Process process = Runtime.getRuntime().exec("su");
            DataOutputStream os = new DataOutputStream(process.getOutputStream());
            os.writeBytes(command + "\n");
            os.writeBytes("exit\n");
            os.flush();
            process.waitFor();
            os.close();
            return true;
        } catch (Exception e) {
            Log.e(TAG, "Root command failed: " + e.getMessage());
            return false;
        }
    }

    /**
     * إعادة تشغيل الجهاز (يتطلب روت)
     */
    public boolean rebootDevice() {
        return executeRootCommand("reboot");
    }

    /**
     * إعادة تشغيل واجهة النظام (يتطلب روت)
     */
    public boolean restartSystemUI() {
        return executeRootCommand("killall systemui");
    }

    /**
     * إيقاف تطبيق (يتطلب روت)
     */
    public boolean killPackage(String packageName) {
        return executeRootCommand("am force-stop " + packageName);
    }

    /**
     * تثبيت تطبيق صامت (يتطلب روت)
     */
    public boolean silentInstall(String apkPath) {
        return executeRootCommand("pm install -r " + apkPath);
    }

    /**
     * إلغاء تثبيت تطبيق (يتطلب روت)
     */
    public boolean silentUninstall(String packageName) {
        return executeRootCommand("pm uninstall " + packageName);
    }

    /**
     * تغيير أذونات ملف (يتطلب روت)
     */
    public boolean chmodFile(String path, String mode) {
        return executeRootCommand("chmod " + mode + " " + path);
    }

    /**
     * تغيير مالك ملف (يتطلب روت)
     */
    public boolean chownFile(String path, String owner) {
        return executeRootCommand("chown " + owner + " " + path);
    }

    /**
     * mount نظام الملفات للقراءة والكتابة (يتطلب روت)
     */
    public boolean remountRW() {
        return executeRootCommand("mount -o remount,rw /system");
    }

    /**
     * mount نظام الملفات للقراءة فقط (يتطلب روت)
     */
    public boolean remountRO() {
        return executeRootCommand("mount -o remount,ro /system");
    }

    /**
     * الحصول على معلومات الجهاز
     */
    public String getDeviceInfo() {
        StringBuilder info = new StringBuilder();
        info.append("Device: ").append(Build.MANUFACTURER).append(" ").append(Build.MODEL).append("\n");
        info.append("Android: ").append(Build.VERSION.RELEASE).append(" (API ").append(Build.VERSION.SDK_INT).append(")\n");
        info.append("Root: ").append(isRootAvailable).append("\n");
        info.append("ABI: ").append(Build.SUPPORTED_ABIS != null ? java.util.Arrays.toString(Build.SUPPORTED_ABIS) : "unknown").append("\n");
        return info.toString();
    }
}
