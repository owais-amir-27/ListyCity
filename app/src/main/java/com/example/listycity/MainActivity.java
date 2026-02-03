package com.example.listycity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collections;

public class MainActivity extends AppCompatActivity {
    ListView cityList;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;
    int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        cityList = findViewById(R.id.city_list);
        String[] cities = { "Edmonton", "Vancouver", "Moscow", "Sydney", "Berlin", "Vienna", "Tokyo", "Beijing" };
        dataList = new ArrayList<>();
        Collections.addAll(dataList, cities);
        cityAdapter = new ArrayAdapter<>(this, R.layout.content, dataList);
        cityList.setAdapter(cityAdapter);

        // Track which list item is selected so delete works.
        // (ListView needs CHOICE_MODE_SINGLE for checked-item APIs; we set it here.)
        cityList.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selectedPosition = position;
            cityList.setItemChecked(position, true);
        });

        EditText cityInput = findViewById(R.id.editTextText2);
        Button addButton = findViewById(R.id.button3);
        Button deleteButton = findViewById(R.id.button2);
        Button confirmButton = findViewById(R.id.button4);

        cityInput.setVisibility(View.GONE);
        confirmButton.setVisibility(View.GONE);

        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Make the hidden box and button appear!
                cityInput.setVisibility(View.VISIBLE);
                confirmButton.setVisibility(View.VISIBLE);
            }
        });

        confirmButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String newCity = cityInput.getText().toString();

                if (!newCity.isEmpty()) {
                    // Add the city
                    dataList.add(newCity);
                    cityAdapter.notifyDataSetChanged();

                    // Clean up
                    cityInput.setText(""); // Clear text

                    // HIDE THEM AGAIN!
                    cityInput.setVisibility(View.GONE);
                    confirmButton.setVisibility(View.GONE);
                }
            }
        });

        deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int positionToDelete = selectedPosition;
                if (positionToDelete == -1) {
                    positionToDelete = cityList.getCheckedItemPosition();
                }

                if (positionToDelete != ListView.INVALID_POSITION && positionToDelete < dataList.size()) {
                    dataList.remove(positionToDelete);
                    cityAdapter.notifyDataSetChanged();

                    selectedPosition = -1;
                    cityList.clearChoices();
                }
            }
        });

    }
}