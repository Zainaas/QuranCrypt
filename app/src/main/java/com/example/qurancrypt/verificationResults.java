package com.example.qurancrypt;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.MaterialToolbar;

public class verificationResults extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_verification_results);
        MaterialToolbar topAppBar = findViewById(R.id.topAppBar);
        Button searchAgainButton;
        Button homeButton;
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        searchAgainButton=findViewById(R.id.searchAgainButton);
        homeButton=findViewById(R.id.homeButton);

        searchAgainButton.setOnClickListener(v -> {

            startActivity(new Intent(this,verification.class));
        });        //editSearchButton=findViewById(R.id.editSearchButton);

        homeButton.setOnClickListener(v -> {

            startActivity(new Intent(this,MainActivity2.class));
        });
        topAppBar.setNavigationOnClickListener(v -> finish());

    }
}