package com.nova.assistant.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.nova.assistant.R;
import com.nova.assistant.model.ChatMessage;

import java.util.ArrayList;
import java.util.List;

/**
 * شاشة الدردشة بتصميم أسود مع ذهبي
 */
public class ChatActivity extends AppCompatActivity {

    private RecyclerView messagesRecyclerView;
    private TextInputLayout inputLayout;
    private TextInputEditText messageEditText;
    private Button btnSend;
    private Button btnStopGeneration;
    private ImageButton btnAttach;

    private List<ChatMessage> messages = new ArrayList<>();
    private ChatAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        initViews();
        setupRecyclerView();
        setupListeners();
    }

    private void initViews() {
        messagesRecyclerView = findViewById(R.id.messages_list);
        inputLayout = findViewById(R.id.input_message_layout);
        messageEditText = findViewById(R.id.et_message);
        btnSend = findViewById(R.id.btn_send);
        btnStopGeneration = findViewById(R.id.btn_stop_generation);
        btnAttach = findViewById(R.id.btn_attach);
    }

    private void setupRecyclerView() {
        adapter = new ChatAdapter(this, messages);
        messagesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        messagesRecyclerView.setAdapter(adapter);
    }

    private void setupListeners() {
        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendMessage();
            }
        });

        btnAttach.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // يمكن إضافة إرفاق ملف هنا
            }
        });
    }

    private void sendMessage() {
        String text = messageEditText != null ? messageEditText.getText() != null ? messageEditText.getText().toString().trim() : "" : "";
        if (text.isEmpty()) return;

        // إضافة رسالة المستخدم
        ChatMessage userMessage = new ChatMessage("chat_1", text, true);
        messages.add(userMessage);
        adapter.notifyItemInserted(messages.size() - 1);
        messagesRecyclerView.scrollToPosition(messages.size() - 1);

        // مسح حقل الإدخال
        if (messageEditText != null) messageEditText.setText("");

        // إضافة رد الذكاء الاصطناعي (محاكاة)
        btnSend.setEnabled(false);
        btnSend.setText("جاري الرد...");

        new android.os.Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                ChatMessage aiMessage = new ChatMessage("chat_1", "شكراً على رسالتك! أنا NOVA AI، مساعدك الذكي. كيف يمكنني مساعدتك اليوم؟", false);
                messages.add(aiMessage);
                adapter.notifyItemInserted(messages.size() - 1);
                messagesRecyclerView.scrollToPosition(messages.size() - 1);

                btnSend.setEnabled(true);
                btnSend.setText(getString(R.string.send));
            }
        }, 1500);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}
