/*package com.example.mindfuel;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class ExtendedInfoActivity extends Activity {

    EditText inputUsername, inputStudyLevel, inputHours, inputSubjects;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_extended_info);

        inputUsername = findViewById(R.id.inputUsername);
        inputStudyLevel = findViewById(R.id.inputStudyLevel);
        inputHours = findViewById(R.id.inputHours);
        inputSubjects = findViewById(R.id.inputSubjects);
        btnSave = findViewById(R.id.btnSave);

        // ✅ Get the data passed from ThirdActivity
        Intent receivedIntent = getIntent();
        String name = receivedIntent.getStringExtra("name");
        String username = receivedIntent.getStringExtra("username");

        // Pre-fill the username field
        if (username != null) {
            inputUsername.setText(username);
        }

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String updatedUsername = inputUsername.getText().toString().trim();
                String level = inputStudyLevel.getText().toString().trim();
                String hoursText = inputHours.getText().toString().trim();
                String subjectsText = inputSubjects.getText().toString().trim();

                if (updatedUsername.isEmpty() || level.isEmpty() || hoursText.isEmpty() || subjectsText.isEmpty()) {
                    Toast.makeText(ExtendedInfoActivity.this, "Please fill all fields.", Toast.LENGTH_SHORT).show();
                    return;
                }

                int hours = Integer.parseInt(hoursText);
                int subjects = Integer.parseInt(subjectsText);

                // Send data back to ThirdActivity
                Intent resultIntent = new Intent();
                resultIntent.putExtra("username", updatedUsername);
                resultIntent.putExtra("level", level);
                resultIntent.putExtra("hours", hours);
                resultIntent.putExtra("subjects", subjects);
                setResult(RESULT_OK, resultIntent);

                // ✅ Move to WelcomeUserActivity
                Intent welcomeIntent = new Intent(ExtendedInfoActivity.this, WelcomeUserActivity.class);
                welcomeIntent.putExtra("username", updatedUsername);
                startActivity(welcomeIntent);

                finish(); // Finish this activity
            }
        });
    }
}*/
