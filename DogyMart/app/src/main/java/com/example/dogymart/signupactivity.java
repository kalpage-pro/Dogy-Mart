package com.example.dogymart;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.dogymart.databinding.ActivitySignupactivityBinding;

public class signupactivity extends AppCompatActivity {

    ActivitySignupactivityBinding binding;
    databasehelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySignupactivityBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        databaseHelper = new databasehelper(this);

        Spinner roleSpinner = findViewById(R.id.signup_role);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.role_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        roleSpinner.setAdapter(adapter);

        binding.signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = binding.signupEmail.getText().toString();
                String password = binding.signupPassword.getText().toString();
                String confirmPassword = binding.signupConfirm.getText().toString();
                String role = binding.signupRole.getSelectedItem().toString();

                if (email.equals("") || password.equals("") || confirmPassword.equals("") || role.equals("Select your Role")) {
                    Toast.makeText(signupactivity.this, "All fields are required", Toast.LENGTH_SHORT).show();
                } else {
                    if (password.equals(confirmPassword)) {
                        Boolean checkUserEmail = databaseHelper.checkEmail(email);

                        if (!checkUserEmail) {
                            Boolean insert = databaseHelper.insertData(email, password, role);

                            if (insert) {
                                Toast.makeText(signupactivity.this, "Sign up Successfully!", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(getApplicationContext(), loginactivity.class);
                                startActivity(intent);
                            } else {
                                Toast.makeText(signupactivity.this, "Sign up Failed!", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(signupactivity.this, "User already exists!", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(signupactivity.this, "Invalid Password!", Toast.LENGTH_SHORT).show();
                    }
                }
            }

        });

        binding.loginRedirectText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(signupactivity.this, loginactivity.class);
                startActivity(intent);
            }
        });

    }
}
