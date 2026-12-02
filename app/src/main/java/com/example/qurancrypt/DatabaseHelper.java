package com.example.qurancrypt;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {//androids built in class for managing databases
    private static final String DB_NAME = "qurancrypt.db"; //database file name

    //database version, increase later when adding more verses
//    private static final int DB_VERSION = 1;
    private static final int DB_VERSION = 2; //new version
    private static DatabaseHelper instance;// box that holds one shared database helper singleton
    private DatabaseHelper(Context context) { //constructor used to create/open SQLite database
        super(context, DB_NAME, null, DB_VERSION);
    }

    //synchronized beacuse if two requests at once knows how to manage them
    public static synchronized DatabaseHelper getInstance(Context context){ //we will use this instead of creating a new DatabaseHelper object everytime we run the codee
        if(instance == null){
            instance = new DatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }




    //runs automatically when database created for first time
    @Override
    public void onCreate(SQLiteDatabase db) {

//        String sql = "CREATE TABLE IF NOT EXISTS verses (" + "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
//                "surah_number INTEGER, " + "ayah_number INTEGER, " +
//                "verse_text TEXT, " + "hash TEXT UNIQUE" + ")";
//
//        db.execSQL(sql); //execute SQL command
//        seedDatabase(db); //insert starting/default data to make trusted reference database

        // create all 4 tqbles
        String surahSql = "CREATE TABLE surah (" +
                "surah_number INTEGER PRIMARY KEY, " +
                "surah_name TEXT, " +
                "ayah_count INTEGER)";
        db.execSQL(surahSql);

        String verseSql = "CREATE TABLE verse (" +
                "verse_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "surah_number INTEGER REFERENCES surah(surah_number), " +
                "ayah_number INTEGER, " +
                "text_full_harakat TEXT)";
        db.execSQL(verseSql);

        String uniqueWordSql = "CREATE TABLE unique_word (" +
                "word_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "word_no_harakat TEXT UNIQUE)";
        db.execSQL(uniqueWordSql);

        String wordOcurrenceSql = "CREATE TABLE word_occurrence (" +
                "verse_id INTEGER REFERENCES verse(verse_id), " +
                "word_position INTEGER, " +
                "word_id INTEGER REFERENCES unique_word(word_id), " +
                "word_full_harakat TEXT, " +
                "PRIMARY KEY (verse_id, word_position))"; //composite key shown on ERD
        db.execSQL(wordOcurrenceSql);

        //speed up data retrieval by creating organized lookup structures
        String indexSql = "CREATE INDEX idx_occurrence_word_id ON word_occurrence(word_id)"; //with an index SQLite jumps to the right row using a B-tree, O(log n).
        db.execSQL(indexSql);
        seedDatabase(db); //insert starting/default data to make trusted reference database


    }

    //runs automatically when database version changes
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS surah");
        db.execSQL("DROP TABLE IF EXISTS verse"); //delete old table
        db.execSQL("DROP TABLE IF EXISTS unique_word");
        db.execSQL("DROP TABLE IF EXISTS word_occurrence");
        onCreate(db); //recreate database/table again
    }


    //we need to strip harakats
    public static String stripHarakat(String word){
        return word.replaceAll("[\\u0610-\\u061A\\u064B-\\u065F\\u0670\\u06D6-\\u06ED\\u0640]", "") // harakat & Quranic marks including ۝ U+06DD, ۞ U+06DE & tatweel
                .replaceAll("[\\uFD3E\\uFD3F()\\[\\]{}]", "")          // brackets: ﴾ ﴿ ( ) [ ] { }
                .replaceAll("[\\u0660-\\u0669\\u06F0-\\u06F90-9]", "") // ayah numbers: Arabic ٠-٩ & English 0-9
                .replace('\u0671', '\u0627');// alef alwasl with normal alef
        // used unicode because using the actual harakats creates a mess and scrambles everythting
        // -ًؚ-ٰٟۖ-ۭـ
    }
    //used to insert one trusted verse into database
    private void insertVerse(SQLiteDatabase db, int surah, int ayah, String verseText) {

        String sql = "INSERT OR IGNORE INTO verse " +
                "(surah_number, ayah_number, text_full_harakat) " + "VALUES (?, ?, ?)";
        db.execSQL(sql, new Object[]{surah, ayah, verseText}); //execute insert command with actual values

        long verseId; // var to hold the verse number since its auto-increment
        Cursor c = db.rawQuery("SELECT last_insert_rowid()", null);
        c.moveToFirst(); //move to first row of the ans
        verseId = c.getLong(0); //get no. from column 0 and store it
        c.close();

        String[] words = verseText.trim().split("\\s+"); //an array to store words splitted from verses
        int position =1;

        for(String word : words){
            String stripped = stripHarakat(word);
            if(stripped.isEmpty()){
                continue;}
            db.execSQL("INSERT OR IGNORE INTO unique_word (word_no_harakat) VALUES (?)", new Object[]{stripped});// add word to unique_word table

            Cursor w = db.rawQuery("SELECT word_id FROM unique_word WHERE word_no_harakat = ?", new String[]{stripped});
            w.moveToFirst();
            long wordID = w.getLong(0);
            w.close();

            db.execSQL("INSERT INTO word_occurrence (verse_id, word_position, word_id, word_full_harakat) " + // add occurence with its pos in the aya
                    "VALUES (?, ?, ?, ?)", new Object[]{verseId, position, wordID, word});
            position++;

        }

    }


    //used to add all trusted reference verses/hashes
    private void seedDatabase(SQLiteDatabase db) {

        String surahSql = "INSERT INTO surah (surah_number, surah_name, ayah_count) VALUES (?, ?, ?)";
        db.execSQL(surahSql, new Object[]{1,   "الفاتحة",  7});
        db.execSQL(surahSql, new Object[]{109, "الكافرون", 6});
        db.execSQL(surahSql, new Object[]{110, "النصر",    3});
        db.execSQL(surahSql, new Object[]{111, "المسد",    5});
        db.execSQL(surahSql, new Object[]{112, "الإخلاص",  4});
        db.execSQL(surahSql, new Object[]{113, "الفلق",    5});
        db.execSQL(surahSql, new Object[]{114, "الناس",    6});

        insertVerse(db, 1, 1,
                "بِسۡمِ ٱللَّهِ ٱلرَّحۡمَٰنِ ٱلرَّحِيمِ");

        insertVerse(db, 1, 2,
                "ٱلۡحَمۡدُ لِلَّهِ رَبِّ ٱلۡعَٰلَمِينَ");

        insertVerse(db, 1, 3,
                "ٱلرَّحۡمَٰنِ ٱلرَّحِيمِ");

        insertVerse(db, 1, 4,
                "مَٰلِكِ يَوۡمِ ٱلدِّينِ");

        insertVerse(db, 1, 5,
                "إِيَّاكَ نَعۡبُدُ وَإِيَّاكَ نَسۡتَعِينُ");

        insertVerse(db, 1, 6,
                "ٱهۡدِنَا ٱلصِّرَٰطَ ٱلۡمُسۡتَقِيمَ");

        insertVerse(db, 1, 7,
                "صِرَٰطَ ٱلَّذِينَ أَنۡعَمۡتَ عَلَيۡهِمۡ غَيۡرِ ٱلۡمَغۡضُوبِ عَلَيۡهِمۡ وَلَا ٱلضَّآلِّينَ");


        insertVerse(db,114, 1,
                "قُلۡ أَعُوذُ بِرَبِّ ٱلنَّاسِ");

        insertVerse(db,114, 2,
                "مَلِكِ ٱلنَّاسِ");

        insertVerse(db,114, 3,
                "إِلَٰهِ ٱلنَّاسِ");

        insertVerse(db,114, 4,
                "مِن شَرِّ ٱلۡوَسۡوَاسِ ٱلۡخَنَّاسِ");

        insertVerse(db,114, 5,
                "ٱلَّذِي يُوَسۡوِسُ فِي صُدُورِ ٱلنَّاسِ");

        insertVerse(db,114, 6,
                "مِنَ ٱلۡجِنَّةِ وَٱلنَّاسِ");

        insertVerse(db,113, 1,
                "قُلۡ أَعُوذُ بِرَبِّ ٱلۡفَلَقِ");

        insertVerse(db,113, 2,
                "مِن شَرِّ مَا خَلَقَ");

        insertVerse(db,113, 3,
                "وَمِن شَرِّ غَاسِقٍ إِذَا وَقَبَ");

        insertVerse(db,113, 4,
                "وَمِن شَرِّ ٱلنَّفَّٰثَٰتِ فِي ٱلۡعُقَدِ");

        insertVerse(db,113, 5,
                "وَمِن شَرِّ حَاسِدٍ إِذَا حَسَدَ");

        insertVerse(db,112, 1,
                "قُلۡ هُوَ ٱللَّهُ أَحَدٌ");

        insertVerse(db,112, 2,
                "ٱللَّهُ ٱلصَّمَدُ");

        insertVerse(db,112, 3,
                "لَمۡ يَلِدۡ وَلَمۡ يُولَدۡ");

        insertVerse(db,112, 4,
                "وَلَمۡ يَكُن لَّهُۥ كُفُوًا أَحَدُۢ");

        insertVerse(db,111, 1,
                "تَبَّتۡ يَدَآ أَبِي لَهَبٖ وَتَبَّ");

        insertVerse(db,111, 2,
                "مَآ أَغۡنَىٰ عَنۡهُ مَالُهُۥ وَمَا كَسَبَ");

        insertVerse(db,111, 3,
                "سَيَصۡلَىٰ نَارٗا ذَاتَ لَهَبٖ");

        insertVerse(db,111, 4,
                "وَٱمۡرَأَتُهُۥ حَمَّالَةَ ٱلۡحَطَبِ");

        insertVerse(db,111, 5,
                "فِي جِيدِهَا حَبۡلٞ مِّن مَّسَدِۢ");

        insertVerse(db,110, 1,
                "إِذَا جَآءَ نَصۡرُ ٱللَّهِ وَٱلۡفَتۡحُ");

        insertVerse(db,110, 2,
                "وَرَأَيۡتَ ٱلنَّاسَ يَدۡخُلُونَ فِي دِينِ ٱللَّهِ أَفۡوَاجٗا");

        insertVerse(db,110, 3,
                "فَسَبِّحۡ بِحَمۡدِ رَبِّكَ وَٱسۡتَغۡفِرۡهُۚ إِنَّهُۥ كَانَ تَوَّابَۢا");

        insertVerse(db,109, 1,
                "قُلۡ يَٰٓأَيُّهَا ٱلۡكَٰفِرُونَ");

        insertVerse(db,109, 2,
                "لَآ أَعۡبُدُ مَا تَعۡبُدُونَ");

        insertVerse(db,109, 3,
                "وَلَآ أَنتُمۡ عَٰبِدُونَ مَآ أَعۡبُدُ");

        insertVerse(db,109, 4,
                "وَلَآ أَنَا۠ عَابِدٞ مَّا عَبَدتُّمۡ");

        insertVerse(db,109, 5,
                "وَلَآ أَنتُمۡ عَٰبِدُونَ مَآ أَعۡبُدُ");

        insertVerse(db,109, 6,
                "لَكُمۡ دِينُكُمۡ وَلِيَ دِينِ");
    }



    //return surah name
    public String getSurahName(int surahNumber){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT surah_name FROM surah WHERE surah_number = ?",
                new String[]{String.valueOf(surahNumber)});
        String name = cursor.moveToFirst() ? cursor.getString(0) : null;
        cursor.close();
        return name;
    }


    //used for ReferenceVaidator class
    public int getAyaCount(int surahNumber){ //returns number of ayahs this surah have
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT ayah_count FROM surah WHERE surah_number = ?",
                new String[]{String.valueOf(surahNumber)});
        int count = cursor.moveToFirst() ? cursor.getInt(0) : 0;
        cursor.close();
        return count;
    }

    //returns both surah and ayah number
    public String getVerse(int surahNumber, int ayahNumber) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT text_full_harakat FROM verse WHERE surah_number = ? AND ayah_number = ?",
                new String[]{String.valueOf(surahNumber), String.valueOf(ayahNumber)});

        String text = cursor.moveToFirst() ? cursor.getString(0) : null;
        cursor.close();
        return text;
    }


    //one word, in which surah and its position in verse or simply the place where word appears
    public static class WordMatch {
        public final int verseId;
        public final int wordPosition;
        public final String wordFullHarakat;
        public final int surahNumber;
        public final int ayahNumber;

        //construvtor for initialization
        public WordMatch(int verseId, int wordPosition, String wordFullHarakat, int surahNumber, int ayahNumber) {
            this.verseId = verseId;
            this.wordPosition = wordPosition;
            this.wordFullHarakat = wordFullHarakat;
            this.surahNumber = surahNumber;
            this.ayahNumber = ayahNumber;
        }
    }
    //find every place a word appears must be stripped from harakats
    public List<WordMatch> findMatches(String strippedWord) {
        SQLiteDatabase db = this.getReadableDatabase(); //open database in read mode
        List<WordMatch> matches = new ArrayList<>();

        // get the verse ID, word position, original word with harakat,
        // surah number and Ayah
        //start from the unique words table
        // connect words to their occurrences using word_id
        // connect occurrences to their verses using verse_id
        Cursor cursor = db.rawQuery("SELECT wo.verse_id,wo.word_position,wo.word_full_harakat,v.surah_number,v.ayah_number FROM unique_word uw  JOIN word_occurrence wo ON wo.word_id = uw.word_id  JOIN  verse v ON v.verse_id = wo.verse_id WHERE uw.word_no_harakat = ?" ,new String[]{strippedWord});//? empty slot that gets filled with a real value from the array
        // only find the word that matches the stripped search word

        // loop over every matching occurrence and get  verse ID, word position,  word with harakat, surah number, ayah number
        while(cursor.moveToNext()){
            matches.add(new WordMatch(cursor.getInt(0), cursor.getInt(1), cursor.getString(2),
                    cursor.getInt(3), cursor.getInt(4)));
        }
        cursor.close();
        return matches;
    }

    public List<WordMatch> fetchFollowingWords(List<WordMatch> matches){
        SQLiteDatabase db = this.getReadableDatabase(); //open database in read mode
        List<WordMatch> nextWord = new ArrayList<>(); // empty list to collect next words
        for(WordMatch m:matches){ //go through every match
            // look for the next word in the same verse
            Cursor cursor = db.rawQuery("SELECT word_full_harakat FROM word_occurrence WHERE verse_id = ? AND word_position = ?" ,new String[]{String.valueOf(m.verseId),String.valueOf(m.wordPosition + 1)});//? empty slot that gets filled with a real value from the array
            //1st ? = m.verseId the same verse
            //2nd ? = m.wordPosition + 1 which is the next position/word

            if(cursor.moveToFirst()){
                nextWord.add(new WordMatch(m.verseId, m.wordPosition+1,cursor.getString(0),m.surahNumber,m.ayahNumber));
            }
            cursor.close();
        }
        return nextWord;
    }
    //returns all harakat forms of a stripped word (one word can have different harakat in different places)
    public List<String> getFullHarakat(String strippedWord) {
        SQLiteDatabase db = this.getReadableDatabase();
        List<String> diffForms = new ArrayList<>();

        // get distinct original words with harakat
        // connect unique words with their occurrences using word_id
        // find the word matching the stripped  word
        Cursor cursor = db.rawQuery(
                "SELECT DISTINCT o.word_full_harakat FROM unique_word u " +
                        "JOIN word_occurrence o ON o.word_id = u.word_id WHERE u.word_no_harakat = ?",
                new String[]{strippedWord});

        while (cursor.moveToNext()) diffForms.add(cursor.getString(0));
        cursor.close();
        return diffForms;
    }

}

