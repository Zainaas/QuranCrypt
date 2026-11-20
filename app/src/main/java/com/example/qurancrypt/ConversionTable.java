package com.example.qurancrypt;

import android.content.Context;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;

//this class loads and reads the ConversionTable_new.txt file
//extracts Quranic symbols and their corresponding numeric codes
//then stores them in memory so the system can quickly retrieve codes during preprocessing and binary conversion
//the custom conversion table is one of the core components of QuranCrypt
//it maps Quranic letters, harakat, and uthmanic symbols into unique numeric values

public class ConversionTable {
    //HashMap used to store symbol and its corresponding numeric code
    private static final Map<String, Integer> symbolToCode = new HashMap<>();

    //list used to store all symbols from conversion table
    private static final List<String> sortedSymbols = new ArrayList<>();
    private static boolean loaded = false; //used to ensure table only loads once, prevents rereading the txt file to improve speed/performance

    //load and read the custom conversion table from the assets folder
    //each line in the table contains a Quranic symbol and its unique numeric code
    //these codes are later used during preprocessing to convert Quranic symbols into binary values
    public static void loadTable(Context context) throws Exception {

        if (loaded) { //if table already loaded once, skip rereading file again
            return;
        }
        //BufferedReader used to read txt file line by line
        //InputStreamReader used to open/read file using UTF-8 Arabic encoding, to ensure its read in arabic
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        context.getAssets().open("ConversionTable_new.txt"),
                        StandardCharsets.UTF_8
                )
        );

        //read the conversion table line by line
        //validate each entry and extract the symbol-code pair
        String line;
        while ((line = reader.readLine()) != null) { //continue reading until end of file

            if (line.trim().isEmpty()) { //skip empty lines, prevents errors from blank spaces in txt file
                continue;
            }

            if (!line.contains("=")) { //skip invalid lines without "="
                continue;
            }

            String[] parts = line.split("=", 2); //split line into 2 parts before and after = sign

            if (parts.length != 2) { //skip invalid lines, ensures line contains both code and symbol
                continue;
            }

            String codeText = parts[0].trim(); //extract numeric code from left side
            String symbol = parts[1].trim(); //extract Quranic symbol from right side

            if (codeText.isEmpty() || symbol.isEmpty()) { //skip empty code/symbol, to prevent storing incomplete entries
                continue;
            }

            int code = Integer.parseInt(codeText); //convert numeric code from text into integer

            //after validation Quranic symbol and its corresponding code are stored
            symbolToCode.put(symbol, code); //store symbol and code into HashMap, provides fast lookup during preprocessing
            sortedSymbols.add(symbol); //store symbol into list, maintained for matching operations
        }

        reader.close(); //close BufferedReader after reading

        //sort symbols from longest to shortest, so combined symbols match before smaller symbols
        //for example, a letter with multiple marks should be matched before a single letter
        sortedSymbols.sort((a, b) -> Integer.compare(b.length(), a.length()));
        loaded = true; //mark table as loaded
    }

    //to return/get numeric code of specific symbol
    public static Integer getCode(String symbol) {
        return symbolToCode.get(symbol);
    }

    //to check if symbol exists in conersion table
    public static boolean containsSymbol(String symbol) {
        return symbolToCode.containsKey(symbol);
    }

    //to return/get all sorted symbols
    public static List<String> getSortedSymbols() {
        return sortedSymbols;
    }
}