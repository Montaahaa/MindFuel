package com.example.mindfuel;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends Activity {

    private EditText inputName, inputUsername, inputStudyLevel, inputHours, inputSubjects;
    private ProgressBar progressBar;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        inputName = findViewById(R.id.inputName);
        inputUsername = findViewById(R.id.inputUsername);
        inputStudyLevel = findViewById(R.id.inputStudyLevel);
        inputHours = findViewById(R.id.inputHours);
        inputSubjects = findViewById(R.id.inputSubjects);

        progressBar = findViewById(R.id.progressBar);
        btnSave = findViewById(R.id.btnSave);

        // Update progress bar as user types
        TextWatcher watcher = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                updateProgress();
            }
            @Override public void afterTextChanged(Editable s) {}
        };

        inputName.addTextChangedListener(watcher);
        inputUsername.addTextChangedListener(watcher);
        inputStudyLevel.addTextChangedListener(watcher);
        inputHours.addTextChangedListener(watcher);
        inputSubjects.addTextChangedListener(watcher);

        btnSave.setOnClickListener(v -> {
            if (isFormComplete()) {

                String name = inputName.getText().toString().trim();
                String username = inputUsername.getText().toString().trim();
                String level = inputStudyLevel.getText().toString().trim();
                int hours = Integer.parseInt(inputHours.getText().toString().trim());
                int subjects = Integer.parseInt(inputSubjects.getText().toString().trim());

                // Success Toast
                Toast.makeText(this, "Profile Saved Successfully!", Toast.LENGTH_SHORT).show();

                // Move to WelcomeUserActivity
                Intent intent = new Intent(ThirdActivity.this, SubjectEntryActivity.class);
                intent.putExtra("name", name);
                intent.putExtra("username", username);
                intent.putExtra("level", level);
                intent.putExtra("hours", hours);
                intent.putExtra("subjectsCount", subjects);
                startActivity(intent);

            } else {
                Toast.makeText(this, "Please fill all fields.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean isFormComplete() {
        return !inputName.getText().toString().trim().isEmpty() &&
                !inputUsername.getText().toString().trim().isEmpty() &&
                !inputStudyLevel.getText().toString().trim().isEmpty() &&
                !inputHours.getText().toString().trim().isEmpty() &&
                !inputSubjects.getText().toString().trim().isEmpty();
    }

    private void updateProgress() {
        int filled = 0;

        if (!inputName.getText().toString().trim().isEmpty()) filled++;
        if (!inputUsername.getText().toString().trim().isEmpty()) filled++;
        if (!inputStudyLevel.getText().toString().trim().isEmpty()) filled++;
        if (!inputHours.getText().toString().trim().isEmpty()) filled++;
        if (!inputSubjects.getText().toString().trim().isEmpty()) filled++;

        int progress = (filled * 100) / 5;
        progressBar.setProgress(progress);
    }
}
