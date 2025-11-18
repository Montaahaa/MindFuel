package com.example.mindfuel;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class SubjectEntryActivity extends AppCompatActivity {

    private EditText etSubjectName, etNotes;
    private Spinner spinnerImportance, spinnerPriority;
    private Button btnAddSubject, btnContinue;
    private TextView tvCounter;

    private RecyclerView rvSubjects;
    private SubjectAdapter subjectAdapter;
    private ArrayList<Subjects> subjectList = new ArrayList<>();

    private int totalSubjects = 0;
    private int addedSubjects = 0;

    // Spinner data
    private final String[] importanceOptions = new String[]{
            "🔵 Low", "🟡 Medium", "🔴 High"
    };
    private final String[] priorityOptions = new String[]{
            "🟢 Not urgent", "🟡 Soon", "🔥 Urgent"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subject_entry);

        etSubjectName = findViewById(R.id.etSubjectName);
        etNotes = findViewById(R.id.etNotes);
        spinnerImportance = findViewById(R.id.spinnerImportance);
        spinnerPriority = findViewById(R.id.spinnerPriority);
        btnAddSubject = findViewById(R.id.btnAddSubject);
        btnContinue = findViewById(R.id.btnContinue);
        tvCounter = findViewById(R.id.tvCounter);
        rvSubjects = findViewById(R.id.rvSubjects);

        // Get total subjects passed from previous activity
        totalSubjects = getIntent().getIntExtra("subjectsCount", 0);
        if (totalSubjects <= 0) totalSubjects = 1; // fallback
        updateCounter();

        // Setup RecyclerView
        subjectAdapter = new SubjectAdapter(subjectList);
        rvSubjects.setLayoutManager(new LinearLayoutManager(this));
        rvSubjects.setAdapter(subjectAdapter);

        // Setup spinners with colored items
        ArrayAdapter<String> impAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, importanceOptions) {
            @NonNull
            @Override
            public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                TextView tv = (TextView) super.getView(position, convertView, parent);
                styleSpinnerText(tv, importanceOptions[position]);
                return tv;
            }

            @Override
            public View getDropDownView(int position, View convertView, @NonNull ViewGroup parent) {
                TextView tv = (TextView) super.getDropDownView(position, convertView, parent);
                styleSpinnerText(tv, importanceOptions[position]);
                return tv;
            }
        };
        impAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerImportance.setAdapter(impAdapter);

        ArrayAdapter<String> prAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_spinner_item, priorityOptions) {
            @NonNull
            @Override
            public View getView(int position, View convertView, @NonNull ViewGroup parent) {
                TextView tv = (TextView) super.getView(position, convertView, parent);
                styleSpinnerText(tv, priorityOptions[position]);
                return tv;
            }

            @Override
            public View getDropDownView(int position, View convertView, @NonNull ViewGroup parent) {
                TextView tv = (TextView) super.getDropDownView(position, convertView, parent);
                styleSpinnerText(tv, priorityOptions[position]);
                return tv;
            }
        };
        prAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPriority.setAdapter(prAdapter);

        btnAddSubject.setOnClickListener(v -> addSubject());
        btnContinue.setOnClickListener(v -> continueToSummary());

        refreshButtons();
    }

    private void styleSpinnerText(TextView tv, String value) {
        tv.setText(value);
        tv.setTextSize(16f);
        // color based on emoji/prefix
        if (value.startsWith("🔵")) {
            tv.setTextColor(Color.parseColor("#3B82F6")); // blue
        } else if (value.startsWith("🟡")) {
            tv.setTextColor(Color.parseColor("#F59E0B")); // amber
        } else if (value.startsWith("🔴")) {
            tv.setTextColor(Color.parseColor("#EF4444")); // red
        } else if (value.startsWith("🟢")) {
            tv.setTextColor(Color.parseColor("#10B981")); // green
        } else if (value.startsWith("🔥")) {
            tv.setTextColor(Color.parseColor("#DC2626")); // fire red
        } else {
            tv.setTextColor(Color.DKGRAY);
        }
    }

    private void addSubject() {
        String name = etSubjectName.getText().toString().trim();
        String notes = etNotes.getText().toString().trim();
        String importance = (String) spinnerImportance.getSelectedItem();
        String priority = (String) spinnerPriority.getSelectedItem();

        if (TextUtils.isEmpty(name)) {
            etSubjectName.setError("Enter subject name");
            return;
        }

        // create and add
        Subjects s = new Subjects(name, importance, priority, notes);
        subjectList.add(s);
        addedSubjects++;
        subjectAdapter.notifyItemInserted(subjectList.size() - 1);

        // clear form
        etSubjectName.setText("");
        etNotes.setText("");
        spinnerImportance.setSelection(0);
        spinnerPriority.setSelection(0);

        updateCounter();
        refreshButtons();

        Toast.makeText(this, "Added: " + name + " ✅", Toast.LENGTH_SHORT).show();
    }

    private void updateCounter() {
        tvCounter.setText("Subjects added: " + addedSubjects + " / " + totalSubjects);
    }

    private void refreshButtons() {
        if (addedSubjects >= totalSubjects) {
            btnAddSubject.setEnabled(false);
            btnAddSubject.setAlpha(0.6f);
            btnContinue.setEnabled(true);
            btnContinue.setAlpha(1f);
        } else {
            btnAddSubject.setEnabled(true);
            btnAddSubject.setAlpha(1f);
            btnContinue.setEnabled(false);
            btnContinue.setAlpha(0.6f);
        }
    }

    private void continueToSummary() {
        if (addedSubjects < totalSubjects) {
            Toast.makeText(this, "Please add all subjects first.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Pass subjects list and also pass back profile info that was forwarded from previous activity
        Intent in = new Intent(this, WelcomeUserActivity.class);

        // copy profile data (if provided earlier)
        Intent received = getIntent();
        in.putExtra("name", received.getStringExtra("name"));
        in.putExtra("username", received.getStringExtra("username"));
        in.putExtra("level", received.getStringExtra("level"));
        in.putExtra("hours", received.getIntExtra("hours", 0));

        // subjects list
        in.putExtra("subjectsList", subjectList);

        startActivity(in);
        finish();
    }
}

