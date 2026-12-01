package com.example.mintychat;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class StoryAdapter extends RecyclerView.Adapter<StoryAdapter.StoryViewHolder> {

    public interface OnStoryClickListener {
        void onStoryClick(StoryItem item, int position);
    }

    private final List<StoryItem> daftarStory;
    private final OnStoryClickListener listener;

    public StoryAdapter(List<StoryItem> daftarStory, OnStoryClickListener listener) {
        this.daftarStory = daftarStory;
        this.listener = listener;
    }

    public void updateCaptionStory(int position, String captionBaru) {
        StoryItem lama = daftarStory.get(position);
        daftarStory.set(position, new StoryItem(lama.getNama(), lama.getIkon(), captionBaru, lama.isAdalahMyStory()));
        notifyItemChanged(position);
    }

    @NonNull
    @Override
    public StoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_story_baris, parent, false);
        return new StoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StoryViewHolder holder, int position) {
        StoryItem item = daftarStory.get(position);
        holder.tvNamaStory.setText(item.getNama());

        FrameLayout.LayoutParams params = (FrameLayout.LayoutParams) holder.tvBadgeStory.getLayoutParams();
        if (item.isAdalahMyStory()) {
            params.gravity = Gravity.CENTER;
            params.width = dpToPx(holder.itemView, 48);
            params.height = dpToPx(holder.itemView, 48);
            holder.tvBadgeStory.setText("+");
            holder.tvBadgeStory.setTextSize(26f);
            holder.layoutSubStory.setVisibility(View.GONE);
        } else {
            params.gravity = Gravity.TOP | Gravity.START;
            params.width = dpToPx(holder.itemView, 38);
            params.height = dpToPx(holder.itemView, 38);
            holder.tvBadgeStory.setText("👤");
            holder.tvBadgeStory.setTextSize(18f);
            holder.layoutSubStory.setVisibility(View.VISIBLE);
            holder.tvIkonStory.setText(item.getIkon());
            holder.tvCaptionStory.setText(item.getCaption());
        }
        holder.tvBadgeStory.setLayoutParams(params);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onStoryClick(item, position);
            }
        });
    }

    private int dpToPx(View view, int dp) {
        return Math.round(dp * view.getResources().getDisplayMetrics().density);
    }

    @Override
    public int getItemCount() {
        return daftarStory.size();
    }

    static class StoryViewHolder extends RecyclerView.ViewHolder {
        TextView tvBadgeStory, tvNamaStory, tvIkonStory, tvCaptionStory;
        LinearLayout layoutSubStory;

        StoryViewHolder(@NonNull View itemView) {
            super(itemView);
            tvBadgeStory = itemView.findViewById(R.id.tvBadgeStory);
            tvNamaStory = itemView.findViewById(R.id.tvNamaStory);
            tvIkonStory = itemView.findViewById(R.id.tvIkonStory);
            tvCaptionStory = itemView.findViewById(R.id.tvCaptionStory);
            layoutSubStory = itemView.findViewById(R.id.layoutSubStory);
        }
    }
}
