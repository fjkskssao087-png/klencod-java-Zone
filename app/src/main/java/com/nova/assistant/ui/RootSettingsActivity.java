package com.nova.assistant.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.nova.assistant.R;
import com.nova.assistant.NovaApp;
import com.nova.assistant.security.RootManager;

/**
 * نشاط إعدادات الروت المتقدمة - التحكم الكامل في صلاحيات الجهاز
 */
public class RootSettingsActivity extends AppCompatActivity {

    private static final String TAG = "RootSettingsActivity";
    private RootManager rootManager;
    private TextView tvRootStatus, tvDeviceInfo, tvRootMessage;
    private Switch switchRootAccess, switchSystemWrite, switchSuperuser;
    private Button btnTestRoot, btnMountRW, btnMountRO, btnCheckRoot;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_root_settings);

        rootManager = ((NovaApp) getApplication()).getRootManager();
        initViews();
        setupListeners();
        updateUI();
    }

    private void initViews() {
        tvRootStatus = findViewById(R.id.tv_root_status);
        tvDeviceInfo = findViewById(R.id.tv_device_info);
        tvRootMessage = findViewById(R.id.tv_root_message);
        switchRootAccess = findViewById(R.id.switch_root_access);
        switchSystemWrite = findViewById(R.id.switch_system_write);
        switchSuperuser = findViewById(R.id.switch_superuser);
        btnTestRoot = findViewById(R.id.btn_test_root);
        btnMountRW = findViewById(R.id.btn_mount_rw);
        btnMountRO = findViewById(R.id.btn_mount_ro);
        btnCheckRoot = findViewById(R.id.btn_check_root);
    }

    private void setupListeners() {
        switchRootAccess.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked && rootManager != null && rootManager.isRootAvailable()) {
                Toast.makeText(this, "تم تفعيل صلاحيات الروت", Toast.LENGTH_SHORT).show();
            } else if (isChecked) {
                switchRootAccess.setChecked(false);
                Toast.makeText(this, "صلاحية الروت غير متوفرة", Toast.LENGTH_LONG).show();
            }
        });

        switchSystemWrite.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked && rootManager != null && rootManager.isRootAvailable()) {
                if (rootManager.remountRW()) {
                    Toast.makeText(this, "تم تعيين نظام الملفات للقراءة والكتابة", Toast.LENGTH_SHORT).show();
                } else {
                    switchSystemWrite.setChecked(false);
                    Toast.makeText(this, "فشل في تعيين نظام الملفات", Toast.LENGTH_SHORT).show();
                }
            } else if (isChecked) {
                switchSystemWrite.setChecked(false);
            }
        });

        switchSuperuser.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked && rootManager != null && rootManager.isRootAvailable()) {
                Toast.makeText(this, "تم تفعيل وضع المستخدم الفائق", Toast.LENGTH_SHORT).show();
            } else if (isChecked) {
                switchSuperuser.setChecked(false);
            }
        });

        btnTestRoot.setOnClickListener(v -> {
            if (rootManager != null) {
                boolean isRoot = rootManager.checkRootAccess();
                if (isRoot) {
                    Toast.makeText(this, "✅ صلاحيات الروت متوفرة وتعمل بنجاح", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(this, "❌ صلاحيات الروت غير متوفرة", Toast.LENGTH_LONG).show();
                }
                updateUI();
            }
        });

        btnMountRW.setOnClickListener(v -> {
            if (rootManager != null && rootManager.isRootAvailable()) {
                if (rootManager.remountRW()) {
                    Toast.makeText(this, "✅ تم mount نظام الملفات للقراءة والكتابة", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "❌ فشل في mount نظام الملفات", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "هذه الميزة تتطلب صلاحيات الروت", Toast.LENGTH_LONG).show();
            }
        });

        btnMountRO.setOnClickListener(v -> {
            if (rootManager != null && rootManager.isRootAvailable()) {
                if (rootManager.remountRO()) {
                    Toast.makeText(this, "✅ تم mount نظام الملفات للقراءة فقط", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "❌ فشل في mount نظام الملفات", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "هذه الميزة تتطلب صلاحيات الروت", Toast.LENGTH_LONG).show();
            }
        });

        btnCheckRoot.setOnClickListener(v -> {
            String info = rootManager != null ? rootManager.getDeviceInfo() : "غير متوفر";
            tvDeviceInfo.setText(info);
            Toast.makeText(this, "تم تحديث معلومات الجهاز", Toast.LENGTH_SHORT).show();
        });
    }

    private void updateUI() {
        if (rootManager != null) {
            boolean isRoot = rootManager.isRootAvailable();
            tvRootStatus.setText(isRoot ? "متوفر ✅" : "غير متوفر ❌");
            tvRootStatus.setTextColor(getResources().getColor(isRoot ? R.color.success_green : R.color.error_red, null));

            if (isRoot) {
                tvRootMessage.setText("الجهاز يعمل بصلاحيات الروت - يمكنك التحكم الكامل في الجهاز");
                tvRootMessage.setTextColor(getResources().getColor(R.color.success_green, null));
            } else {
                tvRootMessage.setText("الجهاز لا يحتوي على صلاحيات الروت - بعض الميزات غير متاحة");
                tvRootMessage.setTextColor(getResources().getColor(R.color.warning_amber, null));
            }

            switchRootAccess.setChecked(isRoot);
            switchRootAccess.setEnabled(isRoot);
            switchSystemWrite.setEnabled(isRoot);
            switchSuperuser.setEnabled(isRoot);
            btnTestRoot.setEnabled(isRoot);
            btnMountRW.setEnabled(isRoot);
            btnMountRO.setEnabled(isRoot);
            btnCheckRoot.setEnabled(true);

            if (rootManager.isInitialized()) {
                tvDeviceInfo.setText(rootManager.getDeviceInfo());
            }
        } else {
            tvRootStatus.setText("غير متوفر ❌");
            tvRootStatus.setTextColor(getResources().getColor(R.color.error_red, null));
            tvRootMessage.setText("مدير الروت غير مهيأ");
            switchRootAccess.setEnabled(false);
            switchSystemWrite.setEnabled(false);
            switchSuperuser.setEnabled(false);
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}
