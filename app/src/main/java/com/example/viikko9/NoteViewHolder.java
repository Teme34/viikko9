package com.example.viikko9;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class NoteViewHolder extends RecyclerView.ViewHolder {
    TextView id, time, title, content;

    public NoteViewHolder(@NonNull View itemView) {
        super(itemView);
        id = itemView.findViewById(R.id.NoteIdText);
        time = itemView.findViewById(R.id.NoteTimeAndDateText);
        title = itemView.findViewById(R.id.NoteTitleText);
        content = itemView.findViewById(R.id.NoteContentText);
    }
}