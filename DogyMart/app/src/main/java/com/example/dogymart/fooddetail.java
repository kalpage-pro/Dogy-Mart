package com.example.dogymart;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class fooddetail extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fooddetail);

        TextView FoodnameTextView = findViewById(R.id.Foodname);
        TextView FoodviewTextView = findViewById(R.id.Foodview);

        Intent intent = getIntent();
        String Foodname = intent.getStringExtra("Foodname");
        String Foodview = intent.getStringExtra("Foodview");

        FoodnameTextView.setText(Foodname);
        FoodviewTextView.setText(Foodview);
    }
}