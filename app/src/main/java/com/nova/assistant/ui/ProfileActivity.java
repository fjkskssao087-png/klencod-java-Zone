package com.nova.assistant.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;
import com.nova.assistant.R;

/**
 * شاشة الملف الشخصي بتصميم أسود مع ذهبي
 */
public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        setupListeners();
    }

    private void setupListeners() {
        Button btnEditProfile = findViewById(R.id.btn_edit_profile);
        if (btnEditProfile != null) {
            btnEditProfile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // يمكن إضافة تعديل الملف الشخصي هنا
                }
            });
        }

        Button btnChangePassword = findViewById(R.id.btn_change_password);
        if (btnChangePassword != null) {
            btnChangePassword.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // يمكن إضافة تغيير كلمة المرور هنا
                }
            });
        }

        Button btnPrivacySettings = findViewById(R.id.btn_privacy_settings);
        if (btnPrivacySettings != null) {
            btnPrivacySettings.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // يمكن إضافة إعدادات الخصوصية هنا
                }
            });
        }

        Button btnExportData = findViewById(R.id.btn_export_data);
        if (btnExportData != null) {
            btnExportData.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // يمكن إضافة تصدير البيانات هنا
                }
            });
        }

        // تعيين اسم التطبيق في الشاشة
        TextView tvAppName = findViewById(R.id.tv_app_name);
        if (tvAppName != null) {
            tvAppName.setText(getString(R.string.app_name));
        }

        TextView tvVersion = findViewById(R.id.tv_version);
        if (tvVersion != null) {
            tvVersion.setText(getString(R.string.version));
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}
