package com.example.qurancrypt;

import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.MaterialToolbar;

public class search extends AppCompatActivity {
    EditText inputVerse;
    Button specialMarksButton;
    Button searchVerseButton;
    EditText surahNumber;
    EditText verseNumber;



    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search);

        inputVerse = findViewById(R.id.inputVerse);
        specialMarksButton = findViewById(R.id.specialMarksButton);
        searchVerseButton=findViewById(R.id.searchVerseButton);
        surahNumber=findViewById(R.id.surahNumber);
        verseNumber=findViewById(R.id.verseNumber);
        MaterialToolbar topAppBar = findViewById(R.id.topAppBar);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //runs when special marks button is pressed
        specialMarksButton.setOnClickListener(v -> {

            //marks shown to user with sample letter so they are visible in Uthmanic font
            String[] displayMarks = {"مۡ", "مٰ", "مٓ", "مً", "مٗ", "مٍ", "مٖ", "مٌ", "مٞ", "مۢ", "مۚ", "مۖ", "مۭ"};
            //actual marks inserted into input field
            String[] actualMarks = {"ۡ", "ٰ", "ٓ", "ً", "ٗ", "ٍ", "ٖ", "ٌ", "ٞ", "ۢ", "ۚ", "ۖ", "ۭ"};

            LinearLayout layout = new LinearLayout(this); //layout used to place all mark options horizontally inside popup
            layout.setOrientation(LinearLayout.HORIZONTAL);

            //load uthmanic font for displaying Quranic marks
            Typeface quranFont = ResourcesCompat.getFont(this, R.font.uthmanic_font);

            //loop through all mark options
            for (int i = 0; i < displayMarks.length; i++) {

                TextView text = new TextView(this); //create clickable text for each mark
                text.setTypeface(quranFont); //apply uthmanic font
                text.setTextColor(getResources().getColor(android.R.color.black));
                text.setText(displayMarks[i]); //show mark with sample letter
                text.setTag(actualMarks[i]); //store actual mark inside tag
                text.setTextSize(32);
                text.setPadding(25, 25, 25, 25);

                //runs when user taps one mark
                text.setOnClickListener(view -> {
                    String selectedMark = view.getTag().toString(); //get actual mark stored in tag
                    int position = inputVerse.getSelectionStart(); //get curent cursor position in input field

                    if (position < 0) { //if cursor position is invalid, insert at end
                        position = inputVerse.getText().length();
                    }
                    inputVerse.getText().insert(position, selectedMark); //insert selected mark at cursor position
                });
                layout.addView(text);
            }

            //create popup dialog
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Special Quranic Marks");
            builder.setView(layout); //put marks layout inside popup
            builder.setPositiveButton("Close", null);
            builder.show();
        });

        searchVerseButton.setOnClickListener(v -> {
             Intent intent =new Intent(this,searchResults.class);
             intent.putExtra("verse",inputVerse.getText().toString());
            startActivity(intent);
        });

        topAppBar.setNavigationOnClickListener(v -> finish());
        }
    }

