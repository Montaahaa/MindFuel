package com.example.mindfuel;


import android.app.Activity;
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
        if(bundle != null){
            String username = bundle.getString("username");
            welcomeText.setText("Hello, " + username + "!");
        }

        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Proceed to main app/dashboard or close welcome
                finish();
            }
        });
    }
}

