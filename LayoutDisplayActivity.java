package com.example.myapplication;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class LayoutDisplayActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        String layoutName = getIntent().getStringExtra("layout_name");

        if ("LinearLayout".equals(layoutName)) {
            setContentView(R.layout.linear_layout);
        } else if ("RelativeLayout".equals(layoutName)) {
            setContentView(R.layout.relative_layout);
        } else if ("FrameLayout".equals(layoutName)) {
            setContentView(R.layout.frame_layout);
        } else if ("TableLayout".equals(layoutName)) {
            setContentView(R.layout.table_layout);
        }
    }
}
