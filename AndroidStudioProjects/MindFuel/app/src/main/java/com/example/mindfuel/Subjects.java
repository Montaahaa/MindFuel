package com.example.mindfuel;

import java.io.Serializable;

public class Subjects implements Serializable {
    private String name;
    private String importance; // e.g., "🔵 Low"
    private String priority;   // e.g., "🔥 Urgent"
    private String notes;

    public Subjects(String name, String importance, String priority, String notes) {
        this.name = name;
        this.importance = importance;
        this.priority = priority;
        this.notes = notes;
    }

    public String getName() { return name; }
    public String getImportance() { return importance; }
    public String getPriority() { return priority; }
    public String getNotes() { return notes; }

    public void setName(String name) { this.name = name; }
    public void setImportance(String importance) { this.importance = importance; }
    public void setPriority(String priority) { this.priority = priority; }
    public void setNotes(String notes) { this.notes = notes; }
}

