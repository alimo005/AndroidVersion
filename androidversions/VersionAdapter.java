package com.example.androidversions;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class VersionAdapter extends RecyclerView.Adapter<VersionAdapter.ViewHolder> {


    ArrayList<AndroidVersion> list;


    public VersionAdapter(ArrayList<AndroidVersion> list) {
        this.list = list;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        CardView card;
        ImageView logo;
        TextView codeName, version;

        public ViewHolder(View view) {
            super(view);
            card = view.findViewById(R.id.card);
            logo = view.findViewById(R.id.logo);
            codeName = view.findViewById(R.id.codeName);
            version = view.findViewById(R.id.version);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_version, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        AndroidVersion item = list.get(position);
        holder.logo.setImageResource(item.imageResId);
        holder.codeName.setText(item.codeName);
        holder.version.setText(item.version);


        holder.card.setCardElevation(0);
        if (position % 2 == 0) {
            holder.card.setCardBackgroundColor(Color.parseColor("#334CAF50"));
        } else {
            holder.card.setCardBackgroundColor(Color.parseColor("#332196F3"));
        }

        holder.itemView.setOnClickListener(v -> {
            String message = "You selected: " + item.codeName + " (" + item.version + ")";
            Toast.makeText(v.getContext(), message, Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}