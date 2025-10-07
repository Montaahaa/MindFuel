package com.example.mindfuel;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends AppCompatActivity {

    private EditText inputName, inputLevel, inputHours;
    private ProgressBar progressBar;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        inputName = findViewById(R.id.inputName);
        inputLevel = findViewById(R.id.inputLevel);
        inputHours = findViewById(R.id.inputHours);
        progressBar = findViewById(R.id.progressBar);
        btnSubmit = findViewById(R.id.btnSubmit);

        TextWatcher watcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                updateProgress();
            }
            @Override
            public void afterTextChanged(Editable s) {}
        };

        inputName.addTextChangedListener(watcher);
        inputLevel.addTextChangedListener(watcher);
        inputHours.addTextChangedListener(watcher);

        btnSubmit.setOnClickListener(v -> {
            if (isFormComplete()) {
                Toast.makeText(this, "Profile Saved Successfully!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Please fill all fields.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateProgress() {
        int filled = 0;
        if (!inputName.getText().toString().trim().isEmpty()) filled++;
        if (!inputLevel.getText().toString().trim().isEmpty()) filled++;
        if (!inputHours.getText().toString().trim().isEmpty()) filled++;

        int progress = (filled * 100) / 3;
        progressBar.setProgress(progress);
    }

    private boolean isFormComplete() {
        return !inputName.getText().toString().trim().isEmpty()
                && !inputLevel.getText().toString().trim().isEmpty()
                && !inputHours.getText().toString().trim().isEmpty();
    }
}

