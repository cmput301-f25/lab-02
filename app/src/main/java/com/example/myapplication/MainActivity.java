package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    private ArrayList<String> dataList;
    private ArrayAdapter<String> adapter;
    private ListView listView;
    private Button btnAdd, btnDelete, btnConfirm;
    private EditText inputCity;
    private View addPanel;

    private int selectedPos = ListView.INVALID_POSITION;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAdd = findViewById(R.id.btn_add);
        btnDelete = findViewById(R.id.btn_delete);
        btnConfirm = findViewById(R.id.btn_confirm);
        inputCity = findViewById(R.id.input_city);
        addPanel = findViewById(R.id.panel_add);
        listView = findViewById(R.id.list_cities);

        String[] initial = new String[]{"Edmonton", "Montréal"};
        dataList = new ArrayList<>(Arrays.asList(initial));

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_activated_1,
                dataList
        );
        listView.setAdapter(adapter);
        listView.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

        listView.setOnItemClickListener((p, v, position, id) -> {
            selectedPos = position;
            listView.setItemChecked(position, true);
            btnDelete.setEnabled(true);
        });

        btnAdd.setOnClickListener(v -> {
            addPanel.setVisibility(View.VISIBLE);
            inputCity.requestFocus();
        });

        btnConfirm.setOnClickListener(v -> {
            String name = inputCity.getText().toString().trim();
            if (name.isEmpty()) {
                inputCity.setError("City name required");
                return;
            }
            if (dataList.contains(name)) {
                Toast.makeText(this, "Already exists", Toast.LENGTH_SHORT).show();
                return;
            }
            dataList.add(name);
            adapter.notifyDataSetChanged();
            inputCity.setText("");
            addPanel.setVisibility(View.GONE);
            clearSelection();
        });

        btnDelete.setOnClickListener(v -> {
            if (selectedPos != ListView.INVALID_POSITION) {
                dataList.remove(selectedPos);
                adapter.notifyDataSetChanged();
                clearSelection();
            } else {
                Toast.makeText(this, "Select a city first", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void clearSelection() {
        selectedPos = ListView.INVALID_POSITION;
        listView.clearChoices();
        adapter.notifyDataSetChanged();
        btnDelete.setEnabled(false);
    }
}
