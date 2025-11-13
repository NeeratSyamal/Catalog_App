package com.example.catalogapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Button;

import java.util.ArrayList;
import java.util.List;

public class FavouritesActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CafeAdapter adapter;
    private List<Cafe> favouriteCafes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favourites);

        recyclerView = findViewById(R.id.favouritesRecyclerView);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        //Initialise adapter with current favourites
        favouriteCafes = new ArrayList<>(CafeData.getFavouriteCafes());
        adapter = new CafeAdapter(favouriteCafes);
        recyclerView.setAdapter(adapter);

        // Back button
        Button backButton = findViewById(R.id.backButton);
        backButton.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh favourites list every time activity resumes
        favouriteCafes.clear();
        favouriteCafes.addAll(CafeData.getFavouriteCafes());
        adapter.notifyDataSetChanged();
    }
}
