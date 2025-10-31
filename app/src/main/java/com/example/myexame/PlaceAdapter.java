package com.example.myexame;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.ArrayList;

public class PlaceAdapter extends RecyclerView.Adapter<PlaceAdapter.ViewHolder> {

    Context context;
    ArrayList<Place> places;

    public PlaceAdapter(Context context, ArrayList<Place> places) {
        this.context = context;
        this.places = places;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.item_place, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Place p = places.get(position);
        holder.title.setText(p.title);
        holder.desc.setText(p.description);
        Glide.with(context).load(p.imageUrl).into(holder.image);

        holder.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, DetailsActivity.class);
            i.putExtra("title", p.title);
            i.putExtra("desc", p.description);
            i.putExtra("img", p.imageUrl);
            i.putExtra("lat", p.latitude);
            i.putExtra("lon", p.longitude);
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return places.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView title, desc;
        ImageView image;

        public ViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.titleText);
            desc = itemView.findViewById(R.id.descText);
            image = itemView.findViewById(R.id.imageView);
        }
    }
}
