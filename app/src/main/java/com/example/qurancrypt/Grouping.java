package com.example.qurancrypt;

import java.util.*;
public class Grouping {
    String rawLetter;
    char baseLetter;
    HashSet<Character> harakat = new HashSet<>();

    public Grouping(char baseLetter){
        this.baseLetter = baseLetter;
    }

    public Grouping(){}

    public Grouping(char baseLetter, HashSet<Character> harakat){
        this.baseLetter = baseLetter;
        this.harakat = harakat;
    }

    public Grouping(String rawLetter){
        this.rawLetter = rawLetter;
        this.baseLetter = rawLetter.charAt(0);

        for (int i = 1; i < rawLetter.length(); i++){
            addHarakah(rawLetter.charAt(i));
        }
    }

    public void addHarakah(char harakah){
        if (ArabicTextUtils.isArabicMark(harakah)){
            harakat.add(harakah);
        }
//        else {
//            throw new IllegalArgumentException("The character found is not a diacritic.");
//        }
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder(baseLetter + "[");
        if (!harakat.isEmpty()){
            for(char h: harakat){
                sb.append(h + " ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public boolean isSubset(Grouping g){
        return this.baseLetter == g.baseLetter && g.harakat.containsAll(this.harakat);

        //g contains all harakat if it is a superset, which would make "this" a subset
    }
}
