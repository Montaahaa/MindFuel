package com.example.mindfuel;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class WelcomeUserActivity extends Activity {

    TextView welcomeText, motivationText, readyText;
    Button btnStart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome_user);

        welcomeText = findViewById(R.id.welcomeText);
        motivationText = findViewById(R.id.motivationText);
        readyText = findViewById(R.id.readyText);
        btnStart = findViewById(R.id.btnStart);

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            String username = bundle.getString("username");
            welcomeText.setText("Hello, " + username + "!");
        }

        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent summaryIntent = new Intent(WelcomeUserActivity.this, UserSummaryActivity.class);

                summaryIntent.putExtra("name", getIntent().getStringExtra("name"));
                summaryIntent.putExtra("username", getIntent().getStringExtra("username"));
                summaryIntent.putExtra("level", getIntent().getStringExtra("level"));
                summaryIntent.putExtra("hours", getIntent().getIntExtra("hours", 0));
                summaryIntent.putExtra("subjectsCount", getIntent().getIntExtra("subjectsCount", 0));

                summaryIntent.putParcelableArrayListExtra(
                        "subjectsList",
                        getIntent().getParcelableArrayListExtra("subjectsList")
                );

                startActivity(summaryIntent);
                finish();
            }
        });
    }
}
