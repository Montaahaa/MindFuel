package com.example.mindfuel;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class UserSummaryActivity extends AppCompatActivity {

    private TextView tvName, tvUsername, tvLevel, tvHours, tvSubjectsCount;
    private RecyclerView rvSummarySubjects;
    private SubjectAdapter subjectAdapter;
    private ArrayList<Subjects> subjectss;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_summary);

        tvName = findViewById(R.id.tvName);
        tvUsername = findViewById(R.id.tvUsername);
        tvLevel = findViewById(R.id.tvLevel);
        tvHours = findViewById(R.id.tvHours);
        tvSubjectsCount = findViewById(R.id.tvSubjectsCount);
        rvSummarySubjects = findViewById(R.id.rvSummarySubjects);

        String name = getIntent().getStringExtra("name");
        String username = getIntent().getStringExtra("username");
        String level = getIntent().getStringExtra("level");
        int hours = getIntent().getIntExtra("hours", 0);
        //noinspection unchecked
        subjectss = (ArrayList<Subjects>) getIntent().getSerializableExtra("subjectsList");
        if (subjectss == null) subjectss = new ArrayList<>();

        tvName.setText("👤 " + (name == null ? "—" : name));
        tvUsername.setText("🏷️ " + (username == null ? "—" : username));
        tvLevel.setText("🎓 " + (level == null ? "—" : level));
        tvHours.setText("⏳ " + hours + "h / day");
        tvSubjectsCount.setText("📘 Subjects: " + subjectss.size());

        // Subjects list
        subjectAdapter = new SubjectAdapter(subjectss);
        rvSummarySubjects.setLayoutManager(new LinearLayoutManager(this));
        rvSummarySubjects.setAdapter(subjectAdapter);
    }
}
