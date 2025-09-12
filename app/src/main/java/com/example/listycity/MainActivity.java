package com.example.listycity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    private ListView cityList;
    private ArrayAdapter<String> cityAdapter;
    private ArrayList<String> dataList;
    private Button addButton;
    private Button deleteButton;
    private int selectedIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // a. First find the reference to the ListView using findViewById() and assign it to cityList
        cityList = findViewById(R.id.city_list);
        addButton = findViewById(R.id.btn_add_city);
        deleteButton = findViewById(R.id.btn_delete_city);

        // b. Declare a string array consisting of cities which can be fed into the ListView
        String[] cities = new String[]{
                "Edmonton",
                "Calgary",
                "Vancouver",
                "Toronto",
                "Montreal",
                "Ottawa",
                "Winnipeg",
                "Saskatoon",
                "Halifax",
                "Victoria"
        };

        // c. Create a new ArrayList and assign it to the reference dataList
        dataList = new ArrayList<>();

        // d. Add the data (string array containing city names) to the dataList
        dataList.addAll(Arrays.asList(cities));

        // e. Link the content.xml to the dataList via ArrayAdapter so each element shows in its own row
        cityAdapter = new ArrayAdapter<>(this, R.layout.content, R.id.city_text, dataList);

        // f. Finally, connect the ListView to the ArrayAdapter which displays the TextViews as a scrolling list
        cityList.setAdapter(cityAdapter);

        // Handle selection so we can delete a chosen city
        cityList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                selectedIndex = position;
                cityList.setItemChecked(position, true);
            }
        });

        // Add city via dialog
        addButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAddCityDialog();
            }
        });

        // Delete selected city
        deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedIndex >= 0 && selectedIndex < dataList.size()) {
                    dataList.remove(selectedIndex);
                    cityAdapter.notifyDataSetChanged();
                    // Clear selection
                    cityList.clearChoices();
                    selectedIndex = -1;
                } else {
                    Toast.makeText(MainActivity.this, "Select a city to delete", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void showAddCityDialog() {
        final EditText input = new EditText(this);
        input.setHint("City name");

        new AlertDialog.Builder(this)
                .setTitle("Add City")
                .setView(input)
                .setPositiveButton("Confirm", (dialog, which) -> {
                    String name = input.getText().toString().trim();
                    if (!name.isEmpty()) {
                        dataList.add(name);
                        cityAdapter.notifyDataSetChanged();
                        cityList.smoothScrollToPosition(dataList.size() - 1);
                    } else {
                        Toast.makeText(MainActivity.this, "City name cannot be empty", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
