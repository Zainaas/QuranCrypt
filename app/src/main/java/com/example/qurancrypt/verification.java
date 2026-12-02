package com.example.qurancrypt;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.MaterialToolbar;

public class verification extends AppCompatActivity {
    EditText inputVerse;
    Button specialMarksButton;
    Button searchButton;
    EditText surahNumber;
    EditText verseNumber;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Button searchButton;
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_verification);
        inputVerse = findViewById(R.id.inputVerse);
        specialMarksButton = findViewById(R.id.specialMarksButton);
        searchButton=findViewById(R.id.searchVerseButton);
        surahNumber=findViewById(R.id.surahNumber);
        verseNumber=findViewById(R.id.verseNumber);

        searchButton=findViewById(R.id.searchVerseButton);
        MaterialToolbar topAppBar = findViewById(R.id.topAppBar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });
        searchButton.setOnClickListener(v -> {
            Intent intent =new Intent(this, verificationResults.class);
            intent.putExtra("verse",inputVerse.getText().toString());
            startActivity(intent);
        });


        topAppBar.setNavigationOnClickListener(v -> finish());
    }



}