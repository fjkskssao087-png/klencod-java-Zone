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
 * شاشة تسجيل الدخول بتصميم أسود مع ذهبي
 */
public class LoginActivity extends AppCompatActivity {

    private TextInputLayout tilEmail, tilPassword;
    private TextInputEditText etEmail, etPassword;
    private Button btnLogin;
    private TextView tvRegister, tvForgotPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initViews();
        setupListeners();
    }

    private void initViews() {
        tilEmail = findViewById(R.id.til_email);
        tilPassword = findViewById(R.id.til_password);
        etEmail = findViewById(R.id.et_email);
        etPassword = findViewById(R.id.et_password);
        btnLogin = findViewById(R.id.btn_login);
        tvRegister = findViewById(R.id.tv_register);
        tvForgotPassword = findViewById(R.id.tv_forgot_password);
    }

    private void setupListeners() {
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                attemptLogin();
            }
        });

        tvRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            }
        });

        tvForgotPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(LoginActivity.this, "سيتم إرسال رابط إعادة تعيين كلمة المرور إلى بريدك الإلكتروني", Toast.LENGTH_LONG).show();
            }
        });
    }

    private void attemptLogin() {
        String email = etEmail != null ? etEmail.getText() != null ? etEmail.getText().toString().trim() : "" : "";
        String password = etPassword != null ? etPassword.getText() != null ? etPassword.getText().toString().trim() : "" : "";

        if (email.isEmpty()) {
            tilEmail.setError("يرجى إدخال البريد الإلكتروني");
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

        // محاولة تسجيل الدخول (محاكاة)
        btnLogin.setEnabled(false);
        btnLogin.setText("جاري تسجيل الدخول...");

        new android.os.Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                btnLogin.setEnabled(true);
                btnLogin.setText(getString(R.string.login));
                // الانتقال إلى الشاشة الرئيسية
                startActivity(new Intent(LoginActivity.this, MainActivity.class));
                finish();
            }
        }, 1500);
    }
}
