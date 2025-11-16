package com.example.myappibanez; //

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ContentAdapter extends RecyclerView.Adapter<ContentAdapter.ContentViewHolder> {

    private final Context context;
    private final List<Episodes> dataList;

    /**
     * Constructor
     * @param context The context from the calling activity
     * @param dataList The list of ShinobiItem objects to display
     */
    public ContentAdapter(Context context, List<Episodes> dataList) {
        this.context = context;
        this.dataList = dataList;
    }

    @NonNull
    @Override
    public ContentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the standard card layout.
        // NOTE: If different sections (Village, Episode) require COMPLETELY different layouts,
        // you would pass a 'viewType' parameter and inflate the correct layout here.
        View view = LayoutInflater.from(context).inflate(R.layout.item_episode_card, parent, false);
        return new ContentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContentViewHolder holder, int position) {
        // Get the data object for the current position
        Episodes currentItem = dataList.get(position);

        // 1. Set the text data
        holder.titleText.setText(currentItem.getTitle());
        holder.subtitleText.setText(currentItem.getSubtitle());

        // 2. Set the image using the resource ID
        holder.imageView.setImageResource(currentItem.getImageResId());

        // 3. Set a click listener for user interaction
        holder.itemView.setOnClickListener(v -> {
            Toast.makeText(context, "Opening Details for: " + currentItem.getTitle(), Toast.LENGTH_SHORT).show();
            // Here you would typically start a new Activity or Fragment
        });
    }

    @Override
    public int getItemCount() {
        return dataList.size();
    }

    // --- ViewHolder Class ---
    /**
     * Holds the references to the views within a single item layout (the card).
     */
    public static class ContentViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView titleText;
        TextView subtitleText;

        public ContentViewHolder(@NonNull View itemView) {
            super(itemView);

            // Map the Java variables to the IDs in your card XML layout (e.g., item_episode_card.xml)
            imageView = itemView.findViewById(R.id.episode_image);
            titleText = itemView.findViewById(R.id.episode_title);

            // If you named your subtitle view "jutsu_rank" or "episode_subtitle", adjust the ID below
            subtitleText = itemView.findViewById(R.id.jutsu_rank);

            // If the card layout doesn't use the ID above, you must adjust the ID here.
        }
    }
}