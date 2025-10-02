package com.example.dogymart;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;

public class additemactivity extends AppCompatActivity {

    private static final int PICK_IMAGE = 1;
    private ImageView itemImageView;
    private EditText titleEditText, priceEditText, descriptionEditText, locationEditText;
    private Spinner categorySpinner;
    private Button uploadImageButton, updateButton;
    private ListView productsListView;
    private Uri imageUri;
    private dbhelper dbHelper;
    private int selectedProductId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_additemactivity);

        dbHelper = new dbhelper(this);

        itemImageView = findViewById(R.id.itemImageView);
        titleEditText = findViewById(R.id.titleEditText);
        priceEditText = findViewById(R.id.priceEditText);
        categorySpinner = findViewById(R.id.categorySpinner);
        descriptionEditText = findViewById(R.id.descriptionEditText);
        locationEditText = findViewById(R.id.locationEditText);
        uploadImageButton = findViewById(R.id.uploadImageButton);
        updateButton = findViewById(R.id.updateButton);
        productsListView = findViewById(R.id.productsListView);

        // Load products into ListView
        loadProducts();

        // Handle ListView item selection
        productsListView.setOnItemClickListener((parent, view, position, id) -> {
            product selectedProduct = (product) parent.getItemAtPosition(position);
            selectedProductId = selectedProduct.getId();
            loadProductDetails(selectedProductId);
        });

        uploadImageButton.setOnClickListener(v -> {
            Intent galleryIntent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(galleryIntent, PICK_IMAGE);
        });

        updateButton.setOnClickListener(v -> {
            if (selectedProductId == -1) {
                Toast.makeText(additemactivity.this, "Select a product to update", Toast.LENGTH_SHORT).show();
                return;
            }

            String title = titleEditText.getText().toString();
            String price = priceEditText.getText().toString();
            String category = categorySpinner.getSelectedItem().toString();
            String description = descriptionEditText.getText().toString();
            String location = locationEditText.getText().toString();

            if (title.isEmpty() || price.isEmpty() || category.isEmpty() || description.isEmpty() || location.isEmpty()) {
                Toast.makeText(additemactivity.this, "All fields are required", Toast.LENGTH_SHORT).show();
                return;
            }

            byte[] imageBytes = null;
            if (imageUri != null) {
                try {
                    InputStream imageStream = getContentResolver().openInputStream(imageUri);
                    Bitmap bitmap = BitmapFactory.decodeStream(imageStream);
                    imageBytes = convertBitmapToByteArray(bitmap);
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                }
            }

            boolean result = dbHelper.updateProduct(selectedProductId, title, Double.parseDouble(price), category, description, location, imageBytes);
            if (result) {
                Toast.makeText(additemactivity.this, "Item Updated Successfully!", Toast.LENGTH_SHORT).show();
                // Reload products list
                loadProducts();
            } else {
                Toast.makeText(additemactivity.this, "Failed to Update Item", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadProducts() {
        ArrayList<product> products = dbHelper.getAllProducts();
        ArrayAdapter<product> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, products);
        productsListView.setAdapter(adapter);
    }

    private void loadProductDetails(int productId) {
        product selectedProduct = dbHelper.getProductById(productId);
        if (selectedProduct != null) {
            titleEditText.setText(selectedProduct.getName());
            priceEditText.setText(String.valueOf(selectedProduct.getPrice()));
            categorySpinner.setSelection(((ArrayAdapter<String>) categorySpinner.getAdapter()).getPosition(selectedProduct.getCategory()));
            descriptionEditText.setText(selectedProduct.getDescription());
            locationEditText.setText(selectedProduct.getLocation());

            byte[] imageBytes = selectedProduct.getImage();
            if (imageBytes != null) {
                Bitmap bitmap = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
                itemImageView.setImageBitmap(bitmap);
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE && resultCode == RESULT_OK && data != null) {
            imageUri = data.getData();
            itemImageView.setImageURI(imageUri);
        }
    }

    private byte[] convertBitmapToByteArray(Bitmap bitmap) {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
        return stream.toByteArray();
    }
}