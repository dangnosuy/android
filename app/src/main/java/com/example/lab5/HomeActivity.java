package com.example.lab5; // Giữ nguyên package của bạn

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    TextView tvWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        tvWelcome = findViewById(R.id.tvWelcome);

        String username = getIntent().getStringExtra("TEN_USER");
        if (username != null) {
            tvWelcome.setText("Xin chào, " + username + "!");
        }
    }
}