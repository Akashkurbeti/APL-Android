package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class InputControlsActivity extends AppCompatActivity {

    EditText etName;
    RadioGroup radioGroup;
    CheckBox cbAgree;
    Switch switch1;
    ToggleButton toggleButton;
    Spinner spinner;
    DatePicker datePicker;
    TimePicker timePicker;
    SeekBar seekBar;
    TextView tvProgress;
    Button btnSubmit, btnCamera;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input_controls);

        // Initialize Views
        etName = findViewById(R.id.etName);
        radioGroup = findViewById(R.id.radioGroup);
        cbAgree = findViewById(R.id.cbAgree);
        switch1 = findViewById(R.id.switch1);
        toggleButton = findViewById(R.id.toggleButton);
        spinner = findViewById(R.id.spinner);
        datePicker = findViewById(R.id.datePicker);
        timePicker = findViewById(R.id.timePicker);
        seekBar = findViewById(R.id.seekBar);
        tvProgress = findViewById(R.id.tvProgress);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnCamera = findViewById(R.id.btnCamera);

        // Spinner Setup
        String[] courses = {"CSE", "ECE", "MECH", "CIVIL"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                courses);
        spinner.setAdapter(adapter);

        // SeekBar Listener
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvProgress.setText("Progress: " + progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                Toast.makeText(InputControlsActivity.this,
                        "SeekBar Value: " + seekBar.getProgress(),
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Camera Button
        btnCamera.setOnClickListener(v -> {
            Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivity(cameraIntent);
        });
        btnCamera.setOnClickListener(v -> {
            try {
                Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivity(cameraIntent);
            } catch (Exception e) {
                Toast.makeText(this, "Camera Error", Toast.LENGTH_SHORT).show();
            }
        });
        // Submit Button
        btnSubmit.setOnClickListener(v -> {

            String name = etName.getText().toString();

            int selectedId = radioGroup.getCheckedRadioButtonId();
            String gender = "Not Selected";
            if (selectedId != -1) {
                RadioButton rb = findViewById(selectedId);
                gender = rb.getText().toString();
            }

            boolean agreed = cbAgree.isChecked();
            boolean switchStatus = switch1.isChecked();
            boolean toggleStatus = toggleButton.isChecked();
            String course = spinner.getSelectedItem().toString();

            int day = datePicker.getDayOfMonth();
            int month = datePicker.getMonth() + 1;
            int year = datePicker.getYear();

            int hour = timePicker.getHour();
            int minute = timePicker.getMinute();

            int progressValue = seekBar.getProgress();

            String result =
                    "Name: " + name +
                            "\nGender: " + gender +
                            "\nAgree: " + agreed +
                            "\nSwitch: " + switchStatus +
                            "\nToggle: " + toggleStatus +
                            "\nCourse: " + course +
                            "\nDate: " + day + "/" + month + "/" + year +
                            "\nTime: " + hour + ":" + minute +
                            "\nSeekBar: " + progressValue;

            Toast.makeText(this, result, Toast.LENGTH_LONG).show();
        });
    }
}