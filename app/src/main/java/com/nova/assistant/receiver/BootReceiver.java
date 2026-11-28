package com.nova.assistant.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.nova.assistant.service.DeviceControlService;

/**
 * مستقبل الإقلاع لتشغيل خدمة التحكم في الجهاز عند بدء التشغيل
 */
public class BootReceiver extends BroadcastReceiver {

    private static final String TAG = "BootReceiver";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent != null && intent.getAction() != null) {
            if (intent.getAction().equals("android.intent.action.BOOT_COMPLETED") ||
                intent.getAction().equals("android.intent.action.MY_PACKAGE_REPLACED")) {
                Log.i(TAG, "Device boot completed, starting DeviceControlService");
                try {
                    Intent serviceIntent = new Intent(context, DeviceControlService.class);
                    context.startService(serviceIntent);
                } catch (Exception e) {
                    Log.e(TAG, "Failed to start DeviceControlService: " + e.getMessage());
                }
            }
        }
    }
}
