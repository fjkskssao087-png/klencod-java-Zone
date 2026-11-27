package com.nova.assistant.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.nova.assistant.R;

/**
 * الشاشة الرئيسية بتصميم أسود مع ذهبي (أسلوب Claude)
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceString) {
        super.onCreate(savedInstanceString);
        setContentView(R.layout.activity_main);

        setupQuickActions();
        setupFAB();
    }

    private void setupQuickActions() {
        // دردشة الذكاء الاصطناعي
        MaterialCardView cardAIChat = findViewById(R.id.card_ai_chat);
        if (cardAIChat != null) {
            cardAIChat.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    startActivity(new Intent(MainActivity.this, ChatActivity.class));
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                }
            });
        }

        // البحث الذكي
        MaterialCardView cardWebSearch = findViewById(R.id.card_web_search);
        if (cardWebSearch != null) {
            cardWebSearch.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // يمكن إضافة نشاط البحث هنا
                }
            });
        }

        // المساعد البرمجي
        MaterialCardView cardCodeAssistant = findViewById(R.id.card_code_assistant);
        if (cardCodeAssistant != null) {
            cardCodeAssistant.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // يمكن إضافة نشاط المساعد البرمجي هنا
                }
            });
        }

        // فهم الصور
        MaterialCardView cardImageUnderstanding = findViewById(R.id.card_image_understanding);
        if (cardImageUnderstanding != null) {
            cardImageUnderstanding.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // يمكن إضافة نشاط فهم الصور هنا
                }
            });
        }

        // تحليل المستندات
        MaterialCardView cardDocumentAnalysis = findViewById(R.id.card_document_analysis);
        if (cardDocumentAnalysis != null) {
            cardDocumentAnalysis.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // يمكن إضافة نشاط تحليل المستندات هنا
                }
            });
        }

        // الكتابة الذكية
        MaterialCardView cardSmartWriting = findViewById(R.id.card_smart_writing);
        if (cardSmartWriting != null) {
            cardSmartWriting.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // يمكن إضافة نشاط الكتابة الذكية هنا
                }
            });
        }
    }

    private void setupFAB() {
        FloatingActionButton fabNewChat = findViewById(R.id.fab_new_chat);
        if (fabNewChat != null) {
            fabNewChat.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    startActivity(new Intent(MainActivity.this, ChatActivity.class));
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                }
            });
        }
    }

    @Override
    public void onBackPressed() {
        // خروج مزدوج يمكن إضافته هنا
        super.onBackPressed();
    }
}