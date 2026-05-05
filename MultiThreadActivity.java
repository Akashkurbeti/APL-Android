package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

public class MultiThreadActivity extends AppCompatActivity {

    ImageView img;
    Button bt1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_multithreading);

        bt1 = findViewById(R.id.button);
        img = findViewById(R.id.imageView);

        bt1.setOnClickListener(v -> {

            new Thread(() -> {

                try {
                    Thread.sleep(5000); // simulate background work
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                img.post(() -> img.setImageResource(R.drawable.java));

            }).start();

        });
    }
}