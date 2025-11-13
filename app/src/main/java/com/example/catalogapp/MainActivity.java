package com.example.catalogapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.SearchView;
import android.widget.Spinner;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private List<Cafe> cafes;
    private CafeAdapter adapter;
    private RecyclerView recyclerView;
    private Spinner spinner;
    private SearchView searchView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        cafes = CafeData.getCafes();
        adapter = new CafeAdapter(cafes);
        recyclerView.setAdapter(adapter);

        // SEARCH BAR
        searchView = findViewById(R.id.searchView);
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                adapter.getFilter().filter(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.getFilter().filter(newText);
                return false;
            }
        });

        // CATEGORY SPINNER
        spinner = findViewById(R.id.categorySpinner);
        String[] categories = {"All", "North Perth", "Fremantle", "CBD", "Scarborough"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, categories);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(spinnerAdapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedCategory = categories[position];
                if (selectedCategory.equals("All")) {
                    adapter.getFilter().filter("");
                } else {
                    adapter.getFilter().filter(selectedCategory);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // FAVOURITES BUTTON - navigate to new screen
        Button favouritesButton = findViewById(R.id.favouritesButton);
        favouritesButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FavouritesActivity.class);
            startActivity(intent);
        });


        // SHOW ALL BUTTON
        Button showAllButton = findViewById(R.id.showAllButton);
        showAllButton.setOnClickListener(v -> recyclerView.setAdapter(adapter));

        // Restore state if available
        if (savedInstanceState != null) {
            restoreState(savedInstanceState);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);

        // Save search text
        outState.putString("searchQuery", searchView.getQuery().toString());

        // Save spinner selection
        outState.putInt("spinnerSelection", spinner.getSelectedItemPosition());

        // Save favourites
        ArrayList<String> favourites = new ArrayList<>();
        for (Cafe cafe : cafes) {
            if (cafe.isFavourite()) {
                favourites.add(cafe.getTitle());
            }
        }
        outState.putStringArrayList("favourites", favourites);
    }

    private void restoreState(Bundle savedInstanceState) {
        String searchQuery = savedInstanceState.getString("searchQuery", "");
        int spinnerSelection = savedInstanceState.getInt("spinnerSelection", 0);
        ArrayList<String> favourites = savedInstanceState.getStringArrayList("favourites");

        // Restore spinner
        spinner.setSelection(spinnerSelection);

        // Restore search
        if (!searchQuery.isEmpty()) {
            searchView.setQuery(searchQuery, true);
        }

        // Restore favourites
        if (favourites != null) {
            for (Cafe cafe : cafes) {
                cafe.setFavourite(favourites.contains(cafe.getTitle()));
            }
            adapter.notifyDataSetChanged();
        }
    }
}
