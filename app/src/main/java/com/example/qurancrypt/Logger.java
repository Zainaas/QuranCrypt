package com.example.qurancrypt;

import android.content.Context;
import java.io.FileOutputStream;
import java.time.LocalDateTime;

public class Logger {
    //to save verification details into txt log file
    public static void log(Context context, String input, String hash, String result) {

        try {
            //to store all verification details into one text variable
            String text = "Time: " + LocalDateTime.now() + "\n" + "Input: " + input + "\n" +
                            "Hash: " + hash + "\n" + "Result: " + result + "\n" +
                            "---------------------------------------------------------------------------------------------------------------------------------------\n";

            //to open/create txt log file inside system storage (txt file)
            FileOutputStream fos = context.openFileOutput("qurancrypt_log.txt", Context.MODE_APPEND);
            fos.write(text.getBytes()); //to convert text into bytes and save/write them into txt file
            fos.close(); //to close file output stream

        } catch (Exception e) {
            throw new RuntimeException(e); //to print errors if anything occurs
        }
    }
}