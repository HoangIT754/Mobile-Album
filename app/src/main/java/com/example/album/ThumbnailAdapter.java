package com.example.album;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class ThumbnailAdapter extends RecyclerView.Adapter<ThumbnailAdapter.ThumbViewHolder> {

    private final Context context;
    private final int[] imageList;
    private final OnThumbnailClickListener listener;
    private int selectedPosition = 0;

    public interface OnThumbnailClickListener {
        void onThumbnailClick(int position);
    }

    public ThumbnailAdapter(Context context, int[] imageList, OnThumbnailClickListener listener) {
        this.context = context;
        this.imageList = imageList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ThumbViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_thumbnail, parent, false);
        return new ThumbViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ThumbViewHolder holder, int position) {
        int actualPosition = position % imageList.length;
        holder.imgThumb.setImageResource(imageList[actualPosition]);

        if (actualPosition == selectedPosition) {
            holder.imgThumb.setBackgroundResource(R.drawable.thumb_selected_border);
            holder.imgThumb.setScaleX(1.15f);
            holder.imgThumb.setScaleY(1.15f);
        } else {
            holder.imgThumb.setBackgroundResource(R.drawable.thumb_border);
            holder.imgThumb.setScaleX(1f);
            holder.imgThumb.setScaleY(1f);
        }

        holder.itemView.setOnClickListener(v -> {
            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;

            int truePos = pos % imageList.length;
            int previous = selectedPosition;
            selectedPosition = truePos;

            notifyDataSetChanged();
            listener.onThumbnailClick(truePos);
        });
    }

    @Override
    public int getItemCount() {
        return Integer.MAX_VALUE;
    }

    public static class ThumbViewHolder extends RecyclerView.ViewHolder {
        ImageView imgThumb;
        public ThumbViewHolder(@NonNull View itemView) {
            super(itemView);
            imgThumb = itemView.findViewById(R.id.imgThumb);
        }
    }

    public void setSelectedPosition(int position) {
        selectedPosition = position % imageList.length;
        notifyDataSetChanged();
    }
}
