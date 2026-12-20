package com.example.trecizad;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class NoteViewHolder extends RecyclerView.ViewHolder {

    TextView title;
    TextView content;

    public NoteViewHolder(@NonNull View itemView){
        super(itemView);

        title = itemView.findViewById(R.id.textViewTitle);
        content = itemView.findViewById(R.id.textViewContent);

    }

}
