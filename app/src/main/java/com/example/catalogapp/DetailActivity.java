package com.example.catalogapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class DetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ImageView imageView = findViewById(R.id.detailImage);
        TextView titleView = findViewById(R.id.detailTitle);
        TextView categoryView = findViewById(R.id.detailCategory);
        TextView descriptionView = findViewById(R.id.detailDescription);

        // Get data passed from MainActivity
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            titleView.setText(extras.getString("title"));
            categoryView.setText(extras.getString("category"));
            descriptionView.setText(extras.getString("description"));
            imageView.setImageResource(extras.getInt("imageResId"));
        }
        Button closeButton = findViewById(R.id.closeButton);
        closeButton.setOnClickListener(v -> finish()); // closes and returns to list

        CheckBox favouriteCheckBox = findViewById(R.id.favouriteCheckBox);
        favouriteCheckBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                // Save favourite status
                Toast.makeText(this, "Marked as Favourite!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Removed from Favourites", Toast.LENGTH_SHORT).show();
            }
        });
        
        Button openLinkButton = findViewById(R.id.openLinkButton);

        String url = extras.getString("link"); // get from intent
        if (url != null && !url.isEmpty()) {
            openLinkButton.setOnClickListener(v -> {
                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                startActivity(browserIntent);
            });
        } else {
            openLinkButton.setEnabled(false); // disable if no link
        }

    }
}

