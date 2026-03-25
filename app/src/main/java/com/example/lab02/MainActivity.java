package com.example.lab02; // Chú ý: Phải giống y hệt tên package ở cột bên trái của bạn

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Nếu dòng này báo đỏ, hãy xem Bước 2

        // Cấu hình các nút bấm
        setupButton(R.id.btn1, Cau1Activity.class);
        setupButton(R.id.btn2, Cau2Activity.class);
        setupButton(R.id.btn3, Cau3Activity.class);
        setupButton(R.id.btn4, Cau4Activity.class);
    }

    private void setupButton(int id, Class<?> targetActivity) {
        Button btn = findViewById(id);
        if (btn != null) {
            btn.setOnClickListener(v -> {
                startActivity(new Intent(MainActivity.this, targetActivity));
            });
        }
    }
}