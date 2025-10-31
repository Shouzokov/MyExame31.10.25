package com.example.myexame;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;

public class DetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        ImageView image = findViewById(R.id.imageView);
        TextView title = findViewById(R.id.titleText);
        TextView desc = findViewById(R.id.descText);
        Button btnMap = findViewById(R.id.btnMap);

        Intent intent = getIntent();
        String t = intent.getStringExtra("title");
        String d = intent.getStringExtra("desc");
        String img = intent.getStringExtra("img");
        double lat = intent.getDoubleExtra("lat", 0);
        double lon = intent.getDoubleExtra("lon", 0);

        title.setText(t);
        desc.setText(d);
        Glide.with(this).load(img).into(image);

        btnMap.setOnClickListener(v -> {
            Uri gmmIntentUri = Uri.parse("geo:" + lat + "," + lon + "?q=" + Uri.encode(t));
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
            mapIntent.setPackage("com.google.android.apps.maps");
            startActivity(mapIntent);
        });
    }
}
