package com.example.qurancrypt;

import java.util.*;
public class PartialHarakatVerifier {

    public static String[] verifyPartial(String word, String[] matches){
        ArrayList<String> filteredMatches = new ArrayList<>();

        for (String match: matches){
            if (verifyPartial(word, match)){
                filteredMatches.add(match);
            }
        }

        return filteredMatches.toArray(new String[filteredMatches.size()]);
    }

    public static boolean verifyPartial(String word, String reference){ //ORDER MATTERS!!
        Grouping[] wordG = ArabicTextUtils.group(word);
        Grouping[] matchG = ArabicTextUtils.group(reference);

        if (wordG.length != matchG.length){ //not same letter length, not same base letters, not matching
            return false;
        }

        for (int i = 0; i < wordG.length; i++){
            if (wordG[i].isSubset(matchG[i])){
                continue;
            } else{
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args){
        String word = "اللّه";
        String[] references = new String[]{"اللّٰه", "اللّه", "اللٰه", "اللّٰهَ", "اللّٰهُ", "اللّٰهِ", "اللهَ"};
        String[] filteredReferences = verifyPartial(word, references);
        for (String reference: filteredReferences){
            System.out.println(word + " matches reference " + reference);
        }
    }
}
