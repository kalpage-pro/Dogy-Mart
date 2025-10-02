package com.example.dogymart;

import android.content.Intent;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class updateactivity extends AppCompatActivity {

    private dbhelper dbHelper;
    private ListView listView;
    private ArrayList<product> productList;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_updateactivity);

        dbHelper = new dbhelper(this);
        listView = findViewById(R.id.productListView);

        loadProducts();
    }

    private void loadProducts() {
        productList = dbHelper.getAllProducts();
        ArrayList<String> productNames = new ArrayList<>();

        for (product p : productList) {
            productNames.add(p.getName());
        }

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, productNames);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            product selectedProduct = productList.get(position);
            Intent intent = new Intent(updateactivity.this, additemactivity.class);
            intent.putExtra("PRODUCT_ID", selectedProduct.getId());
            startActivity(intent);
        });
    }
}