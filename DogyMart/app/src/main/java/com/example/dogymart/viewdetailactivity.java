package com.example.dogymart;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class viewdetailactivity extends AppCompatActivity {

    private dbhelper dbHelper;
    private product selectedProduct;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_viewdetailactivity);

        dbHelper = new dbhelper(this);

        getSelectedProduct();
        setValues();
    }

    private void setValues() {
        TextView textViewName = findViewById(R.id.itemName);
        TextView textViewPrice = findViewById(R.id.itemPrice);
        TextView textViewCategory = findViewById(R.id.itemCategory);
        TextView textViewDescription = findViewById(R.id.itemDescription);
        TextView textViewLocation = findViewById(R.id.itemLocation);
        ImageView imageView = findViewById(R.id.itemImage);

        textViewName.setText(selectedProduct.getName());
        textViewPrice.setText(String.valueOf(selectedProduct.getPrice()));
        textViewCategory.setText(selectedProduct.getCategory());
        textViewDescription.setText(selectedProduct.getDescription());
        textViewLocation.setText(selectedProduct.getLocation());

        // Convert the byte array to a Bitmap and set it to the ImageView
        byte[] imageBytes = selectedProduct.getImage();
        if (imageBytes != null && imageBytes.length > 0) {
            Bitmap bitmap = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
            imageView.setImageBitmap(bitmap);
        }
    }

    private void getSelectedProduct() {
        Intent previousIntent = getIntent();
        int productId = previousIntent.getIntExtra("PRODUCT_ID", -1); // Get the ID

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(
                "products",
                null,
                "id=?",
                new String[]{String.valueOf(productId)},
                null,
                null,
                null);

        if (cursor != null && cursor.moveToFirst()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow("id"));
            String name = cursor.getString(cursor.getColumnIndexOrThrow("name"));
            double price = cursor.getDouble(cursor.getColumnIndexOrThrow("price"));
            String category = cursor.getString(cursor.getColumnIndexOrThrow("category"));
            String description = cursor.getString(cursor.getColumnIndexOrThrow("description"));
            String location = cursor.getString(cursor.getColumnIndexOrThrow("location"));
            byte[] image = cursor.getBlob(cursor.getColumnIndexOrThrow("image"));

            selectedProduct = new product(id, name, price, category, description, location, image);

            cursor.close();
        }
    }
}
