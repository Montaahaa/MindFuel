package com.example.mindfuel;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends AppCompatActivity {

    private EditText inputName, inputUsername;
    private ProgressBar progressBar;
    private Button btnSubmit;

    private static final int REQUEST_CODE_EXTENDED_INFO = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        inputName = findViewById(R.id.inputName);
        inputUsername = findViewById(R.id.inputLevel); // assuming this field is for username
        progressBar = findViewById(R.id.progressBar);
        btnSubmit = findViewById(R.id.btnSubmit);

        TextWatcher watcher = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { updateProgress(); }
            @Override public void afterTextChanged(Editable s) {}
        };

        inputName.addTextChangedListener(watcher);
        inputUsername.addTextChangedListener(watcher);

        btnSubmit.setOnClickListener(v -> {
            if (isFormComplete()) {
                Toast.makeText(this, "Profile Saved Successfully!", Toast.LENGTH_SHORT).show();

                // Pass name and username to ExtendedInfoActivity
                Intent intent = new Intent(ThirdActivity.this, ExtendedInfoActivity.class);
                intent.putExtra("name", inputName.getText().toString().trim());
                intent.putExtra("username", inputUsername.getText().toString().trim());

                // Use startActivityForResult to get back updated info later
                startActivityForResult(intent, REQUEST_CODE_EXTENDED_INFO);

            } else {
                Toast.makeText(this, "Please fill all fields.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateProgress() {
        int filled = 0;
        if (!inputName.getText().toString().trim().isEmpty()) filled++;
        if (!inputUsername.getText().toString().trim().isEmpty()) filled++;

        int progress = (filled * 100) / 2;
        progressBar.setProgress(progress);
    }

    private boolean isFormComplete() {
        return !inputName.getText().toString().trim().isEmpty()
                && !inputUsername.getText().toString().trim().isEmpty();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CODE_EXTENDED_INFO && resultCode == RESULT_OK) {
            // Optional: receive back the final data if needed
            String username = data.getStringExtra("username");
            Toast.makeText(this, "Welcome back, " + username + "!", Toast.LENGTH_LONG).show();
        }
    }
}
