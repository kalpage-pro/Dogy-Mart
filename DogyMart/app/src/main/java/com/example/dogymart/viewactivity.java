package com.example.dogymart;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class viewactivity extends AppCompatActivity {

    private ListView lstProduct;
    private dbhelper dbHelper;
    private productadapter productAdapter;
    private List<product> productList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_viewactivity);

        lstProduct = findViewById(R.id.lstProduct);
        dbHelper = new dbhelper(this);

        // Initialize product list
        productList = new ArrayList<>();

        // Load products from the database
        loadProducts();

        // Set up the adapter with the product list
        productAdapter = new productadapter(this, productList);
        lstProduct.setAdapter(productAdapter);

        // Set item click listener to view details of the selected product
        lstProduct.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                product selectedProduct = productList.get(position);
                Intent intent = new Intent(viewactivity.this, viewdetailactivity.class);
                intent.putExtra("PRODUCT_ID", selectedProduct.getId());
                startActivity(intent);
            }
        });
    }

    // Load products from the database
    private void loadProducts() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery("SELECT * FROM products", null);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
                    String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                    double price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
                    String category = cursor.getString(cursor.getColumnIndexOrThrow("category"));
                    String description = cursor.getString(cursor.getColumnIndexOrThrow("description"));
                    String location = cursor.getString(cursor.getColumnIndexOrThrow("location"));
                    byte[] image = cursor.getBlob(cursor.getColumnIndexOrThrow("image"));

                    // Create a product object and add it to the list
                    product productItem = new product(id, name, price, category, description, location, image);
                    productList.add(productItem);

                } while (cursor.moveToNext());
            } else {
                Toast.makeText(this, "No products found.", Toast.LENGTH_SHORT).show();
            }

        } catch (Exception e) {
            Toast.makeText(this, "Error loading products.", Toast.LENGTH_SHORT).show();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }
    }
}
