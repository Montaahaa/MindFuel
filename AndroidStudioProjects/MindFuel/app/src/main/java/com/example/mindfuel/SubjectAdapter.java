package com.example.mindfuel;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SubjectAdapter extends RecyclerView.Adapter<SubjectAdapter.VH> {

    private final List<Subjects> list;

    public SubjectAdapter(List<Subjects> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_subject, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Subjects s = list.get(position);
        holder.tvName.setText(s.getName());
        holder.tvImportance.setText(s.getImportance());
        holder.tvPriority.setText(s.getPriority());
        holder.tvNotes.setText(s.getNotes().isEmpty() ? "— No notes" : s.getNotes());

        // color importance and priority text based on emoji prefix
        colorize(holder.tvImportance, s.getImportance());
        colorize(holder.tvPriority, s.getPriority());
    }

    private void colorize(TextView tv, String value) {
        if (value == null) {
            tv.setTextColor(Color.DKGRAY);
            return;
        }
        if (value.startsWith("🔵")) tv.setTextColor(Color.parseColor("#3B82F6"));
        else if (value.startsWith("🟡")) tv.setTextColor(Color.parseColor("#F59E0B"));
        else if (value.startsWith("🔴")) tv.setTextColor(Color.parseColor("#EF4444"));
        else if (value.startsWith("🟢")) tv.setTextColor(Color.parseColor("#10B981"));
        else if (value.startsWith("🔥")) tv.setTextColor(Color.parseColor("#DC2626"));
        else tv.setTextColor(Color.DKGRAY);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        TextView tvName, tvImportance, tvPriority, tvNotes;
        VH(@NonNull View v) {
            super(v);
            tvName = v.findViewById(R.id.tvSubjectName);
            tvImportance = v.findViewById(R.id.tvImportance);
            tvPriority = v.findViewById(R.id.tvPriority);
            tvNotes = v.findViewById(R.id.tvNotes);
        }
    }
}
