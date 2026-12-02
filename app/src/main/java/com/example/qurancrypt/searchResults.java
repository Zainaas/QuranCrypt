package com.example.qurancrypt;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.MaterialToolbar;

public class searchResults extends AppCompatActivity {
    TextView searchResult;
    TextView surahNameText;
    TextView verseNumberResult;
    TextView verseTextResult;
    Button searchAgainButton;
    Button homeButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_search_results);
        searchResult=findViewById(R.id.searchResult);
        surahNameText=findViewById(R.id.surahNameText);
        verseNumberResult=findViewById(R.id.verseNumberResult);
        verseTextResult=findViewById(R.id.verseTextResult);
        MaterialToolbar topAppBar = findViewById(R.id.topAppBar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        searchAgainButton=findViewById(R.id.searchAgainButton);
        homeButton=findViewById(R.id.homeButton);

        String verse=getIntent().getStringExtra("verse");
        if(verse!=null){
            searchResult.setText("Verse not found");
        }
        else{
            searchResult.setText("Verse found");
        }

        topAppBar.setNavigationOnClickListener(v -> finish());
        searchAgainButton.setOnClickListener(v -> {

            startActivity(new Intent(this,search.class));
        });
        homeButton.setOnClickListener(v -> {

           startActivity(new Intent(this,MainActivity2.class));
        });

    }

}