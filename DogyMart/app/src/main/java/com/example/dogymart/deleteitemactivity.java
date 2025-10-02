package com.example.dogymart;

import android.content.DialogInterface;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class deleteitemactivity extends AppCompatActivity {

    private ListView lstProductsToDelete;
    private dbhelper dbHelper;
    private productadapter productAdapter;
    private List<product> productList;
    private List<product> productsToDelete;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deleteitemactivity);

        lstProductsToDelete = findViewById(R.id.lstProductsToDelete);
        Button btnDelete = findViewById(R.id.btnDelete);

        dbHelper = new dbhelper(this);
        productList = new ArrayList<>();
        productsToDelete = new ArrayList<>();

        // Load products into list view
        loadProducts();

        productAdapter = new productadapter(this, productList);
        lstProductsToDelete.setAdapter(productAdapter);

        lstProductsToDelete.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                product selectedProduct = productList.get(position);
                if (productsToDelete.contains(selectedProduct)) {
                    productsToDelete.remove(selectedProduct);
                    Toast.makeText(deleteitemactivity.this, "Removed from delete list", Toast.LENGTH_SHORT).show();
                } else {
                    productsToDelete.add(selectedProduct);
                    Toast.makeText(deleteitemactivity.this, "Added to delete list", Toast.LENGTH_SHORT).show();
                }
                // Optionally update the UI
            }
        });

        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (productsToDelete.isEmpty()) {
                    Toast.makeText(deleteitemactivity.this, "No items selected for deletion", Toast.LENGTH_SHORT).show();
                    return;
                }

                new AlertDialog.Builder(deleteitemactivity.this)
                        .setTitle("Confirm Deletion")
                        .setMessage("Are you sure you want to delete the selected items?")
                        .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                deleteSelectedProducts();
                            }
                        })
                        .setNegativeButton("No", null)
                        .show();
            }
        });
    }

    private void loadProducts() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery("SELECT * FROM products", null);

            if (cursor != null && ((Cursor) cursor).moveToFirst()) {
                productList.clear(); // Clear previous data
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

                productAdapter.notifyDataSetChanged(); // Notify adapter of data change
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

    private void deleteSelectedProducts() {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        try {
            db.beginTransaction();
            for (product product : productsToDelete) {
                int rowsAffected = db.delete("products", "id=?", new String[]{String.valueOf(product.getId())});
                if (rowsAffected > 0) {
                    Toast.makeText(this, "Deleted product with ID: " + product.getId(), Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Failed to delete product with ID: " + product.getId(), Toast.LENGTH_SHORT).show();
                }
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Toast.makeText(this, "Error deleting products.", Toast.LENGTH_SHORT).show();
        } finally {
            db.endTransaction();
            db.close();
            loadProducts(); // Refresh the list
        }
    }
}