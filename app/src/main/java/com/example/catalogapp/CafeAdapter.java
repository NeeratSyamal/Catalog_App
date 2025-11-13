package com.example.catalogapp;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;



public class CafeAdapter extends RecyclerView.Adapter<CafeAdapter.CafeViewHolder> implements Filterable {
    private List<Cafe> cafeList;
    private List<Cafe> cafeListFull;

    public CafeAdapter(List<Cafe> cafeList) {
        this.cafeList = new ArrayList<>(cafeList);
        cafeListFull = new ArrayList<>(cafeList);
    }

    @NonNull
    @Override
    public CafeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.cafe_item, parent, false);
        return new CafeViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull CafeViewHolder holder, int position) {
        Cafe currentCafe = cafeList.get(position);
        holder.title.setText(currentCafe.getTitle());
        holder.description.setText(currentCafe.getDescription());
        holder.image.setImageResource(currentCafe.getImageResId());

        // Set favourite icon
        if (currentCafe.isFavourite()) {
            holder.favouriteIcon.setImageResource(R.drawable.star_filled);
        } else {
            holder.favouriteIcon.setImageResource(R.drawable.star_outline);
        }


        //long click listener
        holder.itemView.setOnLongClickListener(v -> {
            // Toggle favourite
            currentCafe.setFavourite(!currentCafe.isFavourite());

            // Update global favourites list
            CafeData.updateFavourite(currentCafe, currentCafe.isFavourite());

            // Update icon
            holder.favouriteIcon.setImageResource(
                    currentCafe.isFavourite() ? R.drawable.star_filled : R.drawable.star_outline
            );

            notifyItemChanged(position);
            return true; // consume long press
        });



        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), DetailActivity.class);
            intent.putExtra("title", currentCafe.getTitle());
            intent.putExtra("description", currentCafe.getDescription());
            intent.putExtra("imageResId", currentCafe.getImageResId());
            intent.putExtra("category", currentCafe.getCategory());
            intent.putExtra("link", currentCafe.getLink());
            v.getContext().startActivity(intent);
        });


    }

    @Override
    public int getItemCount() {
        return cafeList.size();
    }


    @Override
    public Filter getFilter() {
        return cafeFilter;
    }

    private final Filter cafeFilter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<Cafe> filteredList = new ArrayList<>();

            if (constraint == null || constraint.length() == 0) {
                filteredList.addAll(cafeListFull);
            } else {
                String filterPattern = constraint.toString().toLowerCase().trim();

                for (Cafe item : cafeListFull) {
                    if (item.getTitle().toLowerCase().contains(filterPattern) ||
                            item.getDescription().toLowerCase().contains(filterPattern) ||
                            item.getCategory().toLowerCase().contains(filterPattern)) {
                        filteredList.add(item);
                    }
                }
            }

            FilterResults results = new FilterResults();
            results.values = filteredList;
            return results;
        }

        @Override
        @SuppressWarnings("unchecked")
        protected void publishResults(CharSequence constraint, FilterResults results) {
            cafeList.clear();
            cafeList.addAll((List<Cafe>) results.values);
            notifyDataSetChanged();
        }
    };

    static class CafeViewHolder extends RecyclerView.ViewHolder {
        TextView title, description;
        ImageView image, favouriteIcon;

        CafeViewHolder(View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.cafeTitle);
            description = itemView.findViewById(R.id.cafeDescription);
            image = itemView.findViewById(R.id.cafeImage);
            favouriteIcon = itemView.findViewById(R.id.favouriteIcon);
        }
    }
    public void updateList(List<Cafe> newList) {
        cafeList.clear();
        cafeList.addAll(newList);
        cafeListFull.clear();
        cafeListFull.addAll(newList);
        notifyDataSetChanged();
    }
}
