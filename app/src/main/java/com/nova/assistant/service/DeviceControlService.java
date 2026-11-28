package com.nova.assistant.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.nova.assistant.R;
import com.nova.assistant.NovaApp;
import com.nova.assistant.security.RootManager;

/**
 * خدمة التحكم في الجهاز في الخلفية
 * تعمل على مراقبة وتحكم الجهاز حتى عند إغلاق التطبيق
 */
public class DeviceControlService extends Service {

    private static final String TAG = "DeviceControlService";
    private static final int NOTIFICATION_ID = 1001;
    private RootManager rootManager;
    private boolean isRunning = false;

    @Override
    public void onCreate() {
        super.onCreate();
        rootManager = ((NovaApp) getApplication()).getRootManager();
        startForeground(NOTIFICATION_ID, createNotification());
        Log.i(TAG, "DeviceControlService created");
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        isRunning = true;
        Log.i(TAG, "DeviceControlService started");
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        isRunning = false;
        super.onDestroy();
        Log.i(TAG, "DeviceControlService destroyed");
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    /**
     * إنشاء إشعار الخدمة في الخلفية
     */
    private android.app.Notification createNotification() {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "device_control_channel")
                .setSmallIcon(R.drawable.ic_launcher_foreground)
                .setContentTitle("NOVA AI - التحكم في الجهاز")
                .setContentText("الخدمة تعمل في الخلفية لمراقبة وتحكم الجهاز")
                .setOngoing(true)
                .setPriority(NotificationCompat.PRIORITY_LOW);

        return builder.build();
    }

    /**
     * تنفيذ أمر التحكم في الجهاز
     */
    public boolean executeDeviceCommand(String command) {
        if (rootManager != null && rootManager.isRootAvailable()) {
            return rootManager.executeRootCommand(command);
        }
        return false;
    }

    public boolean isServiceRunning() {
        return isRunning;
    }
}
