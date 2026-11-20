package com.example.qurancrypt;

import android.content.Context;

public class InputProcessor {
    private static final int BIT_LENGTH = 10; //every symbol code converted into 10bit binary

    //main preprocessing method
    //used to normalize input, group symbols, convert symbols into codes,
    //then convert codes into final binary string
    public static String process(Context context, String input) throws Exception {

        if (input == null || input.trim().isEmpty()) { //prevents empty input
            throw new Exception("Input is empty");
        }

        //loads conversion table from system
        ConversionTable.loadTable(context);

        String text = input.trim(); //remove extra spaces before/after input

        System.out.println("ORIGINAL INPUT = [" + text + "]"); //print original user input for debugging
        text = normalizeToTableStyle(text); //normalize input to match conversion table style
        System.out.println("NORMALIZED INPUT = [" + text + "]"); //print normaized input for debugging

        //StringBuilder used to build/store final binary string
        StringBuilder binary = new StringBuilder();

        int i = 0; //to move through inputs

        while (i < text.length()) { //continue until reaching end of input
            char currentChar = text.charAt(i); //get current char

            if (Character.isWhitespace(currentChar)) { //skip spaces
                i++;
                continue;
            }

            if (isArabicMark(currentChar)) { //prevent mark appearing without main letter before it
                throw new Exception("Unexpected Mark Without Letter Near: " + currentChar);
            }

            //StringBuilder used to build full grouped symbol
            StringBuilder symbol = new StringBuilder();
            symbol.append(currentChar); //add main letter

            int j = i + 1; //move to next lettr

            //continue adding Arabic marks after letter
            while (j < text.length() && isArabicMark(text.charAt(j))) {
                symbol.append(text.charAt(j)); //add mark to grouped symbol
                j++;
            }

            String groupedSymbol = symbol.toString(); //convert grouped symbol into string

            //ensure grouped symbol exists in conversion table
            //avoids unsupported symbols/invalid grouped symbols
            if (!ConversionTable.containsSymbol(groupedSymbol)) {
                throw new Exception("Unrecognized Symbol: " + groupedSymbol);
            }

            //retrieve numeric code of grouped symbol
            int code = ConversionTable.getCode(groupedSymbol);
            System.out.println("GROUPED SYMBOL = [" + groupedSymbol + "] CODE = " + code); //print grouped symbol for debugging

            //convert numeric code into binary
            String bin = Integer.toBinaryString(code);

            //ensure binary always fixed 10 bits
            while (bin.length() < BIT_LENGTH) {
                bin = "0" + bin;
            }
            binary.append(bin); //add binary into final binary string
            i = j; //move to next symbol group
        }
        return binary.toString(); //return final binary result
    }

    //used for debugging to view final normalized input
    public static String debugInputUsed(String input) {
        if (input == null) {
            return "";
        }
        return normalizeToTableStyle(input.trim()); //remove extra spaces and convert input into conversion-table format
    }

    //used to normalize symbols into style matching conversion table
    private static String normalizeToTableStyle(String text) {
        String result = text;
        result = result.replace('\u0652', '\u06E1'); //convert normal sukun ْ into Quranic sukun ۡ
        return result;
    }

    //each arabic/quranic mark has its own unique unicode value
    //the method checks if character matches any unicode value of known harakat/quranic marks
    //returns true if it is a mark and false if it is a normal letter
    //to ensure the exact Quranic symbol structure is preserved before binary conversion and hashing
    private static boolean isArabicMark(char ch) {
        return ch == '\u064B' || //ً
                ch == '\u064C' || //ٌ
                ch == '\u064D' || //ٍ
                ch == '\u064E' || //َ
                ch == '\u064F' || //ُ
                ch == '\u0650' || //ِ
                ch == '\u0651' || //ّ
                ch == '\u0652' || //ْ
                ch == '\u0670' || //ٰ
                ch == '\u0656' ||
                ch == '\u0657' ||
                ch == '\u0658' ||
                ch == '\u06E1' || //ۡ
                ch == '\u06D6' ||
                ch == '\u06D7' ||
                ch == '\u06D8' ||
                ch == '\u06D9' ||
                ch == '\u06DA' ||
                ch == '\u06DB' ||
                ch == '\u06DC' ||
                ch == '\u06DF' ||
                ch == '\u06E0' ||
                ch == '\u06E2' ||
                ch == '\u06E3' ||
                ch == '\u06E4' ||
                ch == '\u06E7' ||
                ch == '\u06E8' ||
                ch == '\u06EA' ||
                ch == '\u06EB' ||
                ch == '\u06EC' ||
                ch == '\u0653' || //ٓ
                ch == '\u065E' || //ٞ
                ch == '\u06ED';
    }
}