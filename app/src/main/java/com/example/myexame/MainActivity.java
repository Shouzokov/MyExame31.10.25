package com.example.myexame;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<Place> places = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Добавляем 5 мест
        places.add(new Place("Площадь Ала-Тоо", "Главная площадь Бишкека", "https://upload.wikimedia.org/wikipedia/commons/5/5a/Ala-Too_Square_Bishkek.jpg", 42.875, 74.603));
        places.add(new Place("Парк Панфилова", "Популярный городской парк", "https://upload.wikimedia.org/wikipedia/commons/b/b7/Panfilov_Park_Bishkek.jpg", 42.876, 74.605));
        places.add(new Place("Оперный театр", "Театр оперы и балета", "https://upload.wikimedia.org/wikipedia/commons/4/47/Bishkek_Opera_and_Ballet_Theater.jpg", 42.878, 74.609));
        places.add(new Place("ЦУМ", "Главный торговый центр", "https://upload.wikimedia.org/wikipedia/commons/f/f2/TSUM_Bishkek.jpg", 42.874, 74.612));
        places.add(new Place("Ош базар", "Самый известный рынок города", "https://upload.wikimedia.org/wikipedia/commons/f/f1/Osh_Bazaar_Bishkek.jpg", 42.872, 74.601));

        PlaceAdapter adapter = new PlaceAdapter(this, places);
        recyclerView.setAdapter(adapter);
    }
}
