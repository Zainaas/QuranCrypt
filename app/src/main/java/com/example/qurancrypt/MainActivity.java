package com.example.qurancrypt;

import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.core.content.res.ResourcesCompat;
import android.app.AlertDialog;
import android.widget.LinearLayout;
import java.io.File;

public class MainActivity extends AppCompatActivity {

    EditText inputVerse;
    Button specialMarksButton;
    Button verifyButton;
    Button openReportButton;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputVerse = findViewById(R.id.inputVerse);
        specialMarksButton = findViewById(R.id.specialMarksButton);
        verifyButton = findViewById(R.id.verifyButton);
        openReportButton = findViewById(R.id.openReportButton);
        resultText = findViewById(R.id.resultText);

        //temporarily keeps database open so it can be viewed live in database inspector
        DatabaseHelper keepDbOpen = new DatabaseHelper(this);
        keepDbOpen.getWritableDatabase();

        //runs when verify button is pressed
        verifyButton.setOnClickListener(v -> {
            String input = inputVerse.getText().toString();
            try {
                String binary = InputProcessor.process(this, input); //process input and convert verse into binary
                String hash = Hasher.hash(binary); //generates hash from binary sequence
                System.out.println("Binary: " + binary);
                System.out.println("Hash: " + hash);
                DatabaseHelper dbHelper = new DatabaseHelper(this); //creat database helper object to access SQLite database
                boolean isAuth = dbHelper.isAuthentic(hash); //check if generated hash exists in trusted database

                if (isAuth) {
                    String verseInfo = dbHelper.getVerseInfo(hash); //get surah and ayah information of matched hash
                    resultText.setText("Result: Authentic\n" + verseInfo); //display authentic result with verse location
                    Logger.log(this, input, hash, "Authentic - " + verseInfo); //save verification attempt into log file
                    PDFReportGenerator.generate(this, input, hash, "Authentic", verseInfo); //generate PDF verification report
                } else {
                    resultText.setText("Result: Not Authentic");
                    Logger.log(this, input, hash, "Not Authentic");
                    PDFReportGenerator.generate(this, input, hash, "Not Authentic", "");
                }

            } catch (Exception e) {
                resultText.setText("Error: " + e.getMessage()); //display error message if preprocesing/hashing/verification fails
            }
        });

        //runs when open report button is pressed
        openReportButton.setOnClickListener(v -> {
            try {
                File file = new File(getFilesDir(), "verification_report.pdf"); //get generated PDF report file from app storage

                //FileProvider creates secure URI so another app can open the PDF, safe android link/path pointing to a file
                Uri uri = FileProvider.getUriForFile(this, getPackageName() + ".provider", file);

                Intent intent = new Intent(Intent.ACTION_VIEW); //intent used to open PDF file with PDF viewer
                intent.setDataAndType(uri, "application/pdf"); //set file type as PDF
                intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION); //give PDF viewer temporary permission to read file
                startActivity(intent); //open PDF viewer

            } catch (Exception e) {
                resultText.setText("No Report Found");
            }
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
    }
}