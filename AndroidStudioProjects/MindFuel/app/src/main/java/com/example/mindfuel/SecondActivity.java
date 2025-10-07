package com.example.mindfuel;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class SecondActivity extends AppCompatActivity {

    String[] quotes = {
            "“The future depends on what you do today.” – Mahatma Gandhi",
            "“Push yourself, because no one else is going to do it for you.”",
            "“Success doesn’t come to you, you go to it.”",
            "“Don’t watch the clock; do what it does. Keep going.”",
            "“Small steps every day lead to big results.”"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView quoteText = findViewById(R.id.quoteText);
        Button btnNext = findViewById(R.id.btnNextQuote);


        Random random = new Random();
        int index = random.nextInt(quotes.length);
        quoteText.setText(quotes[index]);

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SecondActivity.this, ThirdActivity.class);
                startActivity(intent);
            }
        });
    }
}
