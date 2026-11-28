package com.nova.assistant.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.nova.assistant.R;
import com.nova.assistant.NovaApp;
import com.nova.assistant.security.RootManager;

/**
 * نشاط التحكم في الجهاز - يوفر صلاحيات متقدمة للتحكم في الجهاز
 */
public class DeviceControlActivity extends AppCompatActivity {

    private static final String TAG = "DeviceControlActivity";
    private RootManager rootManager;
    private TextView tvRootStatus, tvDeviceInfo;
    private Switch switchRootMode;
    private Button btnReboot, btnRestartUI, btnKillProcesses, btnClearCache;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_device_control);

        rootManager = ((NovaApp) getApplication()).getRootManager();
        initViews();
        setupListeners();
        updateUI();
    }

    private void initViews() {
        tvRootStatus = findViewById(R.id.tv_root_status);
        tvDeviceInfo = findViewById(R.id.tv_device_info);
        switchRootMode = findViewById(R.id.switch_root_mode);
        btnReboot = findViewById(R.id.btn_reboot);
        btnRestartUI = findViewById(R.id.btn_restart_ui);
        btnKillProcesses = findViewById(R.id.btn_kill_processes);
        btnClearCache = findViewById(R.id.btn_clear_cache);
    }

    private void setupListeners() {
        switchRootMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked && rootManager != null && rootManager.isRootAvailable()) {
                Toast.makeText(this, "تم تفعيل وضع الروت المتقدم", Toast.LENGTH_SHORT).show();
            } else if (isChecked) {
                switchRootMode.setChecked(false);
                Toast.makeText(this, "صلاحية الروت غير متوفرة على هذا الجهاز", Toast.LENGTH_LONG).show();
            }
        });

        btnReboot.setOnClickListener(v -> {
            if (rootManager != null && rootManager.isRootAvailable()) {
                Toast.makeText(this, "جاري إعادة تشغيل الجهاز...", Toast.LENGTH_SHORT).show();
                rootManager.rebootDevice();
            } else {
                Toast.makeText(this, "هذه الميزة تتطلب صلاحيات الروت", Toast.LENGTH_LONG).show();
            }
        });

        btnRestartUI.setOnClickListener(v -> {
            if (rootManager != null && rootManager.isRootAvailable()) {
                Toast.makeText(this, "جاري إعادة تشغيل واجهة النظام...", Toast.LENGTH_SHORT).show();
                rootManager.restartSystemUI();
            } else {
                Toast.makeText(this, "هذه الميزة تتطلب صلاحيات الروت", Toast.LENGTH_LONG).show();
            }
        });

        btnKillProcesses.setOnClickListener(v -> {
            if (rootManager != null && rootManager.isRootAvailable()) {
                Toast.makeText(this, "جاري إيقاف العمليات في الخلفية...", Toast.LENGTH_SHORT).show();
                rootManager.executeRootCommand("am kill-all");
            } else {
                Toast.makeText(this, "هذه الميزة تتطلب صلاحيات الروت", Toast.LENGTH_LONG).show();
            }
        });

        btnClearCache.setOnClickListener(v -> {
            Toast.makeText(this, "جاري مسح ذاكرة التخزين المؤقت...", Toast.LENGTH_SHORT).show();
            // مسح ذاكرة التخزين المؤقت للتطبيق
            deleteCache();
        });
    }

    private void updateUI() {
        if (rootManager != null) {
            boolean isRoot = rootManager.isRootAvailable();
            tvRootStatus.setText(isRoot ? "متوفر ✅" : "غير متوفر ❌");
            tvRootStatus.setTextColor(getResources().getColor(isRoot ? R.color.success_green : R.color.error_red, null));
            switchRootMode.setChecked(isRoot);
            switchRootMode.setEnabled(isRoot);

            tvDeviceInfo.setText(rootManager.getDeviceInfo());
        } else {
            tvRootStatus.setText("غير متوفر ❌");
            tvRootStatus.setTextColor(getResources().getColor(R.color.error_red, null));
            switchRootMode.setEnabled(false);
        }

        // تعطيل الأزرار التي تتطلب روت إذا لم يكن متوفراً
        boolean rootAvailable = rootManager != null && rootManager.isRootAvailable();
        btnReboot.setEnabled(rootAvailable);
        btnRestartUI.setEnabled(rootAvailable);
        btnKillProcesses.setEnabled(rootAvailable);
    }

    private void deleteCache() {
        try {
            File cacheDir = getCacheDir();
            deleteDirectory(cacheDir);
            Toast.makeText(this, "تم مسح ذاكرة التخزين المؤقت بنجاح", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "فشل في مسح ذاكرة التخزين المؤقت", Toast.LENGTH_SHORT).show();
        }
    }

    private boolean deleteDirectory(File directory) {
        if (directory.exists()) {
            File[] files = directory.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isDirectory()) {
                        deleteDirectory(file);
                    } else {
                        file.delete();
                    }
                }
            }
        }
        return directory.delete();
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}
