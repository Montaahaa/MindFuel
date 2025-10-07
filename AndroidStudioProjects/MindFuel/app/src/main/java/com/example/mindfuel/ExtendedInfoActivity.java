package com.example.mindfuel;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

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

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String username = inputUsername.getText().toString().trim();
                String level = inputStudyLevel.getText().toString().trim();
                int hours = Integer.parseInt(inputHours.getText().toString());
                int subjects = Integer.parseInt(inputSubjects.getText().toString());

                Bundle data = new Bundle();
                data.putString("username", username);
                data.putString("level", level);
                data.putInt("hours", hours);
                data.putInt("subjects", subjects);

                Intent intent = new Intent(ExtendedInfoActivity.this, WelcomeUserActivity.class);
                intent.putExtras(data);
                startActivity(intent);
            }
        });
    }
}
