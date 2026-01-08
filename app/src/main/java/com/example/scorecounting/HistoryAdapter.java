package com.example.scorecounting;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {
    private ArrayList<String> historyList;

    public HistoryAdapter(ArrayList<String> historyList) {
        this.historyList = historyList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.match_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String currentItem = historyList.get(position);
        String[] parts = currentItem.split("\\|");

        if (parts.length >= 2) {
            holder.tvScore.setText("Score: " + parts[0]);
            holder.tvResult.setText("Result: " + parts[1]);
        }
    }

    @Override
    public int getItemCount() {
        return historyList.size();
    }

    // ViewHolder class with Context Menu Support
    public static class ViewHolder extends RecyclerView.ViewHolder implements View.OnCreateContextMenuListener {
        TextView tvScore, tvResult;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvScore = itemView.findViewById(R.id.tvHistoryScore);
            tvResult = itemView.findViewById(R.id.tvHistoryResult);

            // Long press enable karne ke liye
            itemView.setOnCreateContextMenuListener(this);
        }

        @Override
        public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
            menu.setHeaderTitle("Match Actions");
            menu.add(0, 1, 0, "Delete Record"); // ID: 1
            menu.add(0, 2, 0, "Share Score");   // ID: 2
        }
    }
}