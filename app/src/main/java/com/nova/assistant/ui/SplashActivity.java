package com.nova.assistant.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import com.nova.assistant.R;

/**
 * شاشة البداية (Splash Screen) بتصميم فخم أسود مع ذهبي
 */
public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DURATION = 2500; // 2.5 ثانية

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // تأخير ثم الانتقال إلى الشاشة التالية
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                // التحقق من وجود مستخدم مسجل دخول
                boolean isLoggedIn = false; // يمكن التحقق من DataStore هنا

                Intent intent;
                if (isLoggedIn) {
                    intent = new Intent(SplashActivity.this, MainActivity.class);
                } else {
                    intent = new Intent(SplashActivity.this, LoginActivity.class);
                }
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }
        }, SPLASH_DURATION);
    }
}
