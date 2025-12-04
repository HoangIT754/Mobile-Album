package com.example.album;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;

public class MainActivity extends AppCompatActivity {

    ImageView imageView;
    ImageButton btnNext, btnPrevious;
    RecyclerView recyclerThumbnails;
    ThumbnailAdapter adapter;

    int[] images = {
            R.drawable.image1, R.drawable.image2, R.drawable.image3,
            R.drawable.image4, R.drawable.image5, R.drawable.image6
    };
    int currentIndex = 0;

    int infinitePosition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imageView = findViewById(R.id.imageView);
        btnNext = findViewById(R.id.btnNext);
        btnPrevious = findViewById(R.id.btnPrevious);
        recyclerThumbnails = findViewById(R.id.recyclerThumbnails);

        LinearLayoutManager layoutManager =
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
        recyclerThumbnails.setLayoutManager(layoutManager);

        LinearSnapHelper snapHelper = new LinearSnapHelper();
        snapHelper.attachToRecyclerView(recyclerThumbnails);

        adapter = new ThumbnailAdapter(this, images, position -> {
            currentIndex = position;
            imageView.setImageResource(images[currentIndex]);
            adapter.setSelectedPosition(currentIndex);
        });
        recyclerThumbnails.setAdapter(adapter);

        infinitePosition = Integer.MAX_VALUE / 2;
        int offset = infinitePosition % images.length;
        infinitePosition -= offset;
        recyclerThumbnails.scrollToPosition(infinitePosition);

        imageView.setImageResource(images[currentIndex]);
        adapter.setSelectedPosition(currentIndex);

        btnNext.setOnClickListener(v -> {
            currentIndex = (currentIndex + 1) % images.length;
            imageView.setImageResource(images[currentIndex]);
            adapter.setSelectedPosition(currentIndex);
            float density = getResources().getDisplayMetrics().density;
            int scrollDistance = (int) ((80 + 8) * density);
            recyclerThumbnails.smoothScrollBy(scrollDistance, 0);
        });

        btnPrevious.setOnClickListener(v -> {
            currentIndex = (currentIndex - 1 + images.length) % images.length;
            imageView.setImageResource(images[currentIndex]);
            adapter.setSelectedPosition(currentIndex);
            float density = getResources().getDisplayMetrics().density;
            int scrollDistance = (int) ((80 + 8) * density);
            recyclerThumbnails.smoothScrollBy(-scrollDistance, 0);
        });

    }
}
