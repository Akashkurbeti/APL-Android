package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    String[] options = {
            "Call Phone",
            "Send SMS",
            "Network Details",
            "LinearLayout",
            "RelativeLayout",
            "FrameLayout",
            "TableLayout"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView listView = findViewById(R.id.listLayouts);

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_list_item_1,
                        options);

        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {

            switch (position) {

                case 0: // Call
                    startActivity(new Intent(this, CallActivity.class));
                    break;

                case 1: // SMS
                    startActivity(new Intent(this, SmsActivity.class));
                    break;

                case 2: // Network
                    startActivity(new Intent(Settings.ACTION_WIRELESS_SETTINGS));
                    break;

                default: // Layouts (implicit intent)
                    Intent intent = new Intent("com.example.myapplication.SHOW_LAYOUT");
                    intent.putExtra("layout_name", options[position]);
                    startActivity(intent);
                    break;
            }
        });
    }
}
