package com.nova.assistant.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.nova.assistant.R;

/**
 * شاشة نماذج الذكاء الاصطناعي بتصميم أسود مع ذهبي
 */
public class AIModelsActivity extends AppCompatActivity {

    private Button btnAddProvider, btnTestAll;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai_models);

        initViews();
        setupListeners();
    }

    private void initViews() {
        btnAddProvider = findViewById(R.id.btn_add_provider);
        btnTestAll = findViewById(R.id.btn_test_all);
    }

    private void setupListeners() {
        btnAddProvider.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AIModelsActivity.this, "سيتم إضافة مزود جديد قريباً", Toast.LENGTH_SHORT).show();
            }
        });

        btnTestAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(AIModelsActivity.this, "جاري اختبار جميع الاتصالات...", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}
