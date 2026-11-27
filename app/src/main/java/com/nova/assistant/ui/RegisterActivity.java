package com.nova.assistant.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.nova.assistant.R;

/**
 * شاشة إنشاء حساب بتصميم أسود مع ذهبي
 */
public class RegisterActivity extends AppCompatActivity {

    private TextInputLayout tilName, tilEmail, tilPassword, tilConfirmPassword;
    private TextInputEditText etName, etEmail, etPassword, etConfirmPassword;
    private Button btnRegister;
    private TextView tvLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        initViews();
        setupListeners();
    }

    private void initViews() {
        tilName = findViewById(R.id.til_name);
        tilEmail = findViewById(R.id.til_email);
        tilPassword = findViewById(R.id.til_password);
        tilConfirmPassword = findViewById(R.id.til_confirm_password);
        etName = findViewById(R.id.et_name);
        etEmail = findViewById(R.id.et_email);
        etPassword = findViewById(R.id.et_password);
        etConfirmPassword = findViewById(R.id.et_confirm_password);
        btnRegister = findViewById(R.id.btn_register);
        tvLogin = findViewById(R.id.tv_login);
    }

    private void setupListeners() {
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                attemptRegister();
            }
        });

        tvLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            }
        });
    }

    private void attemptRegister() {
        String name = etName != null ? etName.getText() != null ? etName.getText().toString().trim() : "" : "";
        String email = etEmail != null ? etEmail.getText() != null ? etEmail.getText().toString().trim() : "" : "";
        String password = etPassword != null ? etPassword.getText() != null ? etPassword.getText().toString().trim() : "" : "";
        String confirmPassword = etConfirmPassword != null ? etConfirmPassword.getText() != null ? etConfirmPassword.getText().toString().trim() : "" : "";

        if (name.isEmpty()) {
            tilName.setError("يرجى إدخال الاسم الكامل");
            return;
        }
        tilName.setError(null);

        if (email.isEmpty()) {
            tilEmail.setError("يرجى إدخال البريد الإلكتروني");
            return;
        }
        tilEmail.setError(null);

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.setError("البريد الإلكتروني غير صالح");
            return;
        }
        tilEmail.setError(null);

        if (password.isEmpty()) {
            tilPassword.setError("يرجى إدخال كلمة المرور");
            return;
        }
        tilPassword.setError(null);

        if (password.length() < 6) {
            tilPassword.setError("كلمة المرور يجب أن تكون 6 أحرف على الأقل");
            return;
        }
        tilPassword.setError(null);

        if (!password.equals(confirmPassword)) {
            tilConfirmPassword.setError("كلمة المرور غير متطابقة");
            return;
        }
        tilConfirmPassword.setError(null);

        // محاولة إنشاء الحساب (محاكاة)
        btnRegister.setEnabled(false);
        btnRegister.setText("جاري إنشاء الحساب...");

        new android.os.Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                btnRegister.setEnabled(true);
                btnRegister.setText(getString(R.string.register));
                Toast.makeText(RegisterActivity.this, "تم إنشاء الحساب بنجاح!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(RegisterActivity.this, MainActivity.class));
                finish();
            }
        }, 1500);
    }
}
