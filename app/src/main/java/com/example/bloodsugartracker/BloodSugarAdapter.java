package com.example.bloodsugartracker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class BloodSugarAdapter extends RecyclerView.Adapter<BloodSugarAdapter.ViewHolder> {

    private List<BloodSugarEntry> entries = new ArrayList<>();
    private OnDeleteClickListener deleteListener;

    public interface OnDeleteClickListener {
        void onDeleteClick(BloodSugarEntry entry);
    }

    public BloodSugarAdapter(OnDeleteClickListener listener) {
        this.deleteListener = listener;
    }

    public void setEntries(List<BloodSugarEntry> entries) {
        this.entries = entries;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_blood_sugar, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        BloodSugarEntry entry = entries.get(position);

        holder.tvGlucoseLevel.setText(entry.getGlucoseLevel() + " ммоль/л");
        holder.tvMeasurementType.setText(entry.getMeasurementType());

        // Форматируем дату
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault());
        holder.tvTimestamp.setText(sdf.format(new Date(entry.getTimestamp())));

        // Заметка
        if (entry.getNote() != null && !entry.getNote().isEmpty()) {
            holder.tvNote.setVisibility(View.VISIBLE);
            holder.tvNote.setText(entry.getNote());
        } else {
            holder.tvNote.setVisibility(View.GONE);
        }

        // Цвет в зависимости от уровня сахара
        float glucose = entry.getGlucoseLevel();
        if (glucose < 3.9f) {
            holder.tvGlucoseLevel.setTextColor(0xFF2196F3); // синий - низкий
        } else if (glucose <= 7.0f) {
            holder.tvGlucoseLevel.setTextColor(0xFF4CAF50); // зелёный - норма
        } else {
            holder.tvGlucoseLevel.setTextColor(0xFFF44336); // красный - высокий
        }

        holder.btnDelete.setOnClickListener(v -> deleteListener.onDeleteClick(entry));
    }

    @Override
    public int getItemCount() {
        return entries.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvGlucoseLevel, tvMeasurementType, tvTimestamp, tvNote;
        ImageButton btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvGlucoseLevel = itemView.findViewById(R.id.tvGlucoseLevel);
            tvMeasurementType = itemView.findViewById(R.id.tvMeasurementType);
            tvTimestamp = itemView.findViewById(R.id.tvTimestamp);
            tvNote = itemView.findViewById(R.id.tvNote);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}