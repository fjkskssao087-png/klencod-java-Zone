package com.nova.assistant.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.nova.assistant.R;

/**
 * شاشة الإعدادات بتصميم أسود مع ذهبي
 */
public class SettingsActivity extends AppCompatActivity {

    private SwitchMaterial switchDarkMode;
    private Button btnAddProvider, btnTestAll, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        initViews();
        setupListeners();
    }

    private void initViews() {
        switchDarkMode = findViewById(R.id.switch_dark_mode);
        btnAddProvider = findViewById(R.id.btn_add_provider);
        btnTestAll = findViewById(R.id.btn_test_all_connections);
        btnLogout = findViewById(R.id.btn_logout);
    }

    private void setupListeners() {
        switchDarkMode.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                // يمكن حفظ الإعداد في DataStore هنا
                Toast.makeText(SettingsActivity.this,
                        isChecked ? "تم تفعيل الوضع الداكن" : "تم تعطيل الوضع الداكن",
                        Toast.LENGTH_SHORT).show();
            }
        });

        btnAddProvider.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(SettingsActivity.this, AIModelsActivity.class));
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            }
        });

        btnTestAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(SettingsActivity.this, "جاري اختبار جميع الاتصالات...", Toast.LENGTH_SHORT).show();
            }
        });

        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // تسجيل الخروج والعودة إلى شاشة تسجيل الدخول
                startActivity(new Intent(SettingsActivity.this, LoginActivity.class));
                finishAffinity();
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            }
        });
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}
