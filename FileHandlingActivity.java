package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class FileHandlingActivity extends AppCompatActivity {

    Button b1, b2;
    TextView tv;
    EditText ed1;

    String data;
    private String file = "mydata.txt";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_filehandling);

        b1 = findViewById(R.id.button);
        b2 = findViewById(R.id.button2);
        ed1 = findViewById(R.id.editText);
        tv = findViewById(R.id.textview2);

        // SAVE BUTTON
        b1.setOnClickListener(v -> {

            data = ed1.getText().toString();

            try {
                FileOutputStream fOut = openFileOutput(file, MODE_APPEND);
                fOut.write(data.getBytes());
                fOut.close();

                Toast.makeText(getBaseContext(),
                        "File Saved",
                        Toast.LENGTH_SHORT).show();

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        // LOAD BUTTON
        b2.setOnClickListener(v -> {

            try {

                FileInputStream fin = openFileInput(file);
                int c;
                String temp = "";

                while ((c = fin.read()) != -1) {
                    temp = temp + Character.toString((char) c);
                }

                tv.setText(temp);
                fin.close();

                Toast.makeText(getBaseContext(),
                        "File Read",
                        Toast.LENGTH_SHORT).show();

            } catch (Exception e) {
                e.printStackTrace();
            }

        });

    }
}