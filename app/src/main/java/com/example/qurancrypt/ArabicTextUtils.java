package com.example.qurancrypt;

import java.util.ArrayList;

public class ArabicTextUtils {

    public static boolean isArabicMark(char ch) {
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

    public static Grouping[] group(String word){
        ArrayList<Grouping> groupings = new ArrayList<>();


        int i = 0; //to move through inputs

        while (i < word.length()) { //continue until reaching end of input
            char currentChar = word.charAt(i); //get current char

//            if (Character.isWhitespace(currentChar)) { //skip spaces
//                i++;
//                continue;
//            }

            if (isArabicMark(currentChar)) { //prevent mark appearing without main letter before it
                throw new IllegalArgumentException("Unexpected Mark Without Letter Near: " + currentChar);
            }

            //Begin creating a grouping
            Grouping g = new Grouping(currentChar);

            int j = i + 1; //move to next lettr

            //continue adding Arabic marks after letter
            while (j < word.length() && isArabicMark(word.charAt(j))) {
                g.addHarakah(word.charAt(j)); //add harakah to the grouping's harakah set
                j++;
            }
            groupings.add(g);
//            String groupedSymbol = symbol.toString(); //convert grouped symbol into string
//
//            //ensure grouped symbol exists in conversion table
//            //avoids unsupported symbols/invalid grouped symbols
//            if (!ConversionTable.containsSymbol(groupedSymbol)) {
//                throw new Exception("Unrecognized Symbol: " + groupedSymbol);
//            }

            i = j; //move to next symbol group

        }
        return groupings.toArray(new Grouping[groupings.size()]);
    }
}
