package com.example.qurancrypt;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.File;

public class MainActivity2 extends AppCompatActivity {
Button searchButton;
Button verifyButton;
Button openReportButton;

TextView resultText;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        searchButton=findViewById(R.id.searchVerseButton);
//        verifyButton=findViewById(R.id.searchVerseButton);
        openReportButton=findViewById(R.id.openReportButton);
        verifyButton=findViewById(R.id.verifyButton);
        resultText=findViewById(R.id.resultText);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        searchButton.setOnClickListener(v -> {

            startActivity(new Intent(this,search.class));
        });

        verifyButton.setOnClickListener(v -> {

            startActivity(new Intent(this,verification.class));
        });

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
    }
}

