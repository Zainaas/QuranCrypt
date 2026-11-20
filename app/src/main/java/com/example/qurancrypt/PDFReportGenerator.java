package com.example.qurancrypt;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.pdf.PdfDocument;
import androidx.core.content.res.ResourcesCompat;
import java.io.File;
import java.io.FileOutputStream;
import static java.time.LocalDateTime.now;

public class PDFReportGenerator {

    //to create the PDF verification report
    public static void generate(Context context, String input, String hash, String result, String verseInfo) {

        try {
            PdfDocument pdf = new PdfDocument(); //to create a new empty PDF document

            //create page for the PDF, sizes similar to A4
            PdfDocument.Page page = pdf.startPage(new PdfDocument.PageInfo.Builder(595, 842, 1).create());
            Canvas canvas = page.getCanvas(); //canvas used to draw text on the page
            Paint paint = new Paint(); //to control how text looks
            paint.setAntiAlias(true); //makes text smoother, better quality
            paint.setTextSize(14); //default text size
            int y = 70; //starting vertical position

            //TITLE
            paint.setTypeface(Typeface.DEFAULT_BOLD); //ensure title bold
            paint.setTextSize(20); //increase title size
            canvas.drawText("QuranCrypt Verification Report", 40, y, paint); //to draw title text on page

            //REST OF TEXT
            paint.setTypeface(Typeface.DEFAULT); //use normal font
            paint.setTextSize(14); //normal text size
            y += 60; //move lower on page
            canvas.drawText("Input Verse:", 40, y, paint); //add/draw label before verse


            //VERSE
            //use uthmanic font imported to system
            Typeface quranFont = ResourcesCompat.getFont(context, R.font.uthmanic_font);
            paint.setTypeface(quranFont); //change text to uthmanic font
            paint.setTextSize(24); //increase text size
            paint.setTextAlign(Paint.Align.RIGHT); //ensure verse is on the right
            y += 50; //move lower

            canvas.drawText(input, 520, y, paint); //add/draw verse, from right side


            //REST OF TEXT
            paint.setTypeface(Typeface.DEFAULT); //use normal font
            paint.setTextAlign(Paint.Align.LEFT); //text from left side
            paint.setTextSize(14); //normal text size
            y += 60; //move lower

            canvas.drawText("Location: " + verseInfo, 40, y, paint); //add/draw surah and ayah location
            y += 30; //move lower

            canvas.drawText("Result: " + result, 40, y, paint);//add/draw authenticity result

            //HASH
            paint.setTextSize(10); //smaller font for long hash
            y += 60; //move lower
            canvas.drawText("Generated Hash:", 40, y, paint); //add/draw hash label
            y += 25; //move lower

            //add first half of hash
            canvas.drawText(hash.substring(0, 64), 40, y, paint);
            y += 18; //move lower
            //add second half of hash
            canvas.drawText(hash.substring(64), 40, y, paint);

            //DATE/TIME
            paint.setTextSize(12); //normal text size
            y += 50; //move lower
            canvas.drawText("Time: " + now(), 40, y, paint); //add/draw current date and time

            //END
            pdf.finishPage(page); //end wriing on page

            //to create PDF file inside system/storage
            File file = new File(context.getFilesDir(), "verification_report.pdf");

            FileOutputStream output = new FileOutputStream(file); //to save/write the PDF fil
            pdf.writeTo(output); //add PDF content into the file
            output.close(); //close output stream

            //close PDF document
            pdf.close();

            System.out.println("PDF saved at: " + file.getAbsolutePath()); //in order to locate exact file path

        } catch (Exception e) {
            throw new RuntimeException(e); //to print erors if anything occurs
        }
    }
}