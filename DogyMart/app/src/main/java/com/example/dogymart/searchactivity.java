package com.example.dogymart;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class searchactivity extends AppCompatActivity {

    private EditText searchEditText;
    private Spinner filterSpinner, sortSpinner;
    private ListView foodListView;
    private foodadapter foodadapter;
    private List<String> foodList;
    private List<String> originalPhoneList;
    private List<String> phoneSpecs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_searchactivity);

        // Initialize UI components
        searchEditText = findViewById(R.id.searchEditText);
        filterSpinner = findViewById(R.id.filterSpinner);
        sortSpinner = findViewById(R.id.sortSpinner);
        foodListView = findViewById(R.id.phoneListView);

        // Load phone data and specs from resources
        foodList = new ArrayList<>(Arrays.asList(getResources().getStringArray(R.array.food_list)));
        originalPhoneList = new ArrayList<>(foodList);
        phoneSpecs = new ArrayList<>(Arrays.asList(getResources().getStringArray(R.array.food_nutrition)));

        // Initialize the custom adapter and set it to the ListView
        foodadapter = new foodadapter(this, foodList);
        foodListView.setAdapter(foodadapter);

        // Add a text watcher to the search EditText to filter the list based on user input
        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                // No action needed before text changes
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                filterAndSortList();
            }

            @Override
            public void afterTextChanged(Editable editable) {
                // No action needed after text changes
            }
        });

        // Set a listener on the filter Spinner to filter the list when a brand is selected
        filterSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                filterAndSortList();
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
                // No action needed when nothing is selected
            }
        });

        // Set a listener on the sort Spinner to sort the list when an option is selected
        sortSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                filterAndSortList();
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
                // No action needed when nothing is selected
            }
        });

        // Set an item click listener on the ListView to open the detail view when a phone is clicked
        foodListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
                // Get the selected phone and its specs
                String selectedPhone = foodList.get(position);
                String selectedSpecs = phoneSpecs.get(originalPhoneList.indexOf(selectedPhone));

                // Create an intent to start the PhoneDetailActivity with the selected phone's details
                Intent intent = new Intent(searchactivity.this, fooddetail.class);
                intent.putExtra("phoneName", selectedPhone);
                intent.putExtra("phoneSpecs", selectedSpecs);
                startActivity(intent);
            }
        });
    }

    // Method to filter and sort the phone list based on user input
    private void filterAndSortList() {
        // Get the search query, selected brand, and sort option
        String searchQuery = searchEditText.getText().toString().toLowerCase();
        String selectedBrand = filterSpinner.getSelectedItem().toString();
        String sortOption = sortSpinner.getSelectedItem().toString();

        // Clear the current phone list
        foodList.clear();

        // Add phones that match the search query and selected brand
        for (String phone : originalPhoneList) {
            if ((selectedBrand.equals("All Brands") || phone.toLowerCase().contains(selectedBrand.toLowerCase()))
                    && phone.toLowerCase().contains(searchQuery)) {
                foodList.add(phone);
            }
        }

        // Sort the phone list alphabetically if the sort option is selected
        if (sortOption.equals("Alphabetical")) {
            Collections.sort(foodList);
        }

        // Notify the adapter of the data change to update the ListView
        foodadapter.notifyDataSetChanged();
    }
}