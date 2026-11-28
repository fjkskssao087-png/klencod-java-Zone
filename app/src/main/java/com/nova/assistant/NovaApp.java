package com.nova.assistant;

import android.app.Application;
import android.content.Context;
import android.content.ContentValues;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import com.nova.assistant.security.SecureDataManager;
import com.nova.assistant.security.RootManager;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Application class that captures uncaught exceptions and writes the stack trace
 * to a file so it can be retrieved without logcat access.
 * Optimized for MIUI/Xiaomi devices and all Android versions.
 * Supports root access and device control features.
 */
public class NovaApp extends Application {

    private static final String TAG = "NovaApp";
    private static final String CRASH_FILE = "nova_ai_crash.txt";
    private static volatile NovaApp instance;
    private RootManager rootManager;

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;

        try {
            // تهيئة نظام التشفير الآمن مع معالجة الأخطاء
            SecureDataManager.init(this);
        } catch (Exception e) {
            Log.e(TAG, "SecureDataManager init failed: " + e.getMessage());
        }

        try {
            // تهيئة مدير الروت والتحكم في الجهاز
            rootManager = new RootManager(this);
            rootManager.initialize();
        } catch (Exception e) {
            Log.e(TAG, "RootManager init failed: " + e.getMessage());
        }

        // معالج الكراوش العالمي مع حماية مزدوجة
        final Thread.UncaughtExceptionHandler previous = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            @Override
            public void uncaughtException(Thread thread, Throwable error) {
                try {
                    writeCrash(error);
                } catch (Throwable t) {
                    Log.e(TAG, "failed to write crash report: " + (t.getMessage() != null ? t.getMessage() : "unknown"));
                }
                // استدعاء المعالج السابق إذا وجد
                if (previous != null) {
                    try {
                        previous.uncaughtException(thread, error);
                    } catch (Exception e) {
                        Log.e(TAG, "previous handler failed: " + e.getMessage());
                    }
                }
            }
        });

        Log.i(TAG, "NOVA AI ASSISTANT v" + BuildConfig.VERSION_NAME + " initialized on " + Build.MANUFACTURER + " " + Build.MODEL);
        Log.i(TAG, "Root available: " + (rootManager != null ? rootManager.isRootAvailable() : false));
    }

    /**
     * الحصول على نسخة التطبيق الحالية
     */
    public static NovaApp getInstance() {
        return instance;
    }

    public Context getAppContext() {
        return getApplicationContext();
    }

    /**
     * الحصول على مدير الروت
     */
    public RootManager getRootManager() {
        return rootManager;
    }

    private void writeCrash(Throwable error) {
        try {
            String time = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date());
            StringBuilder text = new StringBuilder();
            text.append("NOVA AI ASSISTANT crash report\n");
            text.append("time: ").append(time).append("\n");
            text.append("device: ").append(Build.MANUFACTURER).append(" ").append(Build.MODEL).append(" (API ").append(Build.VERSION.SDK_INT).append(")\n");
            text.append("app: ").append(getPackageName()).append(" v").append(BuildConfig.VERSION_NAME).append(" (").append(BuildConfig.VERSION_CODE).append(")\n");
            text.append("abi: ").append(android.os.Build.SUPPORTED_ABIS != null ? android.text.TextUtils.join(",", android.os.Build.SUPPORTED_ABIS) : "unknown").append("\n");
            text.append("root: ").append(rootManager != null ? rootManager.isRootAvailable() : false).append("\n");
            text.append("error: ").append(error.getMessage() != null ? error.getMessage() : "unknown error").append("\n");
            text.append("\n");
            text.append(Log.getStackTraceString(error));

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                android.content.ContentResolver resolver = getContentResolver();
                android.net.Uri collection = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
                try {
                    resolver.delete(collection, MediaStore.Downloads.DISPLAY_NAME + "=?", new String[]{CRASH_FILE});
                } catch (Exception ignored) {
                }
                ContentValues values = new ContentValues();
                values.put(MediaStore.Downloads.DISPLAY_NAME, CRASH_FILE);
                values.put(MediaStore.Downloads.MIME_TYPE, "text/plain");
                values.put(MediaStore.Downloads.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS);
                values.put(MediaStore.Downloads.IS_PENDING, 1);
                android.net.Uri uri = resolver.insert(collection, values);
                if (uri != null) {
                    java.io.OutputStream os = resolver.openOutputStream(uri);
                    if (os != null) {
                        os.write(text.toString().getBytes());
                        os.close();
                    }
                    values.clear();
                    values.put(MediaStore.Downloads.IS_PENDING, 0);
                    resolver.update(uri, values, null, null);
                } else {
                    Log.e(TAG, text.toString());
                }
            } else {
                File dir = getExternalFilesDir(null);
                if (dir == null) dir = getFilesDir();
                File crashFile = new File(dir, CRASH_FILE);
                crashFile.writeText(text.toString());
            }
        } catch (Exception e) {
            Log.e(TAG, "writeCrash failed: " + e.getMessage());
        }
    }
}
