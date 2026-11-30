package com.example.qurancrypt;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "qurancrypt.db"; //database file name

    //database version, increase later when adding more verses
//    private static final int DB_VERSION = 1;
    private static final int DB_VERSION = 2; //new version
    private static DatabaseHelper instance;



    public DatabaseHelper(Context context) { //constructor used to create/open SQLite database
        super(context, DB_NAME, null, DB_VERSION);
    }

    //runs automatically when database created for first time
    @Override
    public void onCreate(SQLiteDatabase db) {

        String sql = "CREATE TABLE IF NOT EXISTS verses (" + "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "surah_number INTEGER, " + "ayah_number INTEGER, " +
                "verse_text TEXT, " + "hash TEXT UNIQUE" + ")";

        db.execSQL(sql); //execute SQL command
        seedDatabase(db); //insert starting/default data to make trusted reference database
    }

    //runs automatically when database version changes
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS verses"); //delete old table
        onCreate(db); //recreate database/table again
    }

    //used to insert one trusted verse into database
    private void insertVerse(SQLiteDatabase db, int surah, int ayah, String verseText, String hash) {

        String sql = "INSERT OR IGNORE INTO verses " +
                "(surah_number, ayah_number, verse_text, hash) " + "VALUES (?, ?, ?, ?)";
        db.execSQL(sql, new Object[]{surah, ayah, verseText, hash}); //execute insert command with actual values
    }

    //used to add all trusted reference verses/hashes
    private void seedDatabase(SQLiteDatabase db) {

        insertVerse(db, 1, 1,
                "بِسۡمِ ٱللَّهِ ٱلرَّحۡمَٰنِ ٱلرَّحِيمِ",
                "9ee6a5f0ac776bc9f046f321d485054dd508b7745f65004c1176e4ab83b35703c8ef0591b81d70da099eba243e6f5d9cac1ca480379431a175151a6a44bc00bb");

        insertVerse(db, 1, 2,
                "ٱلۡحَمۡدُ لِلَّهِ رَبِّ ٱلۡعَٰلَمِينَ",
                "c2210390dc145826144a2ea0f508a24945de252282f9cbaaa2519052b5639c54735eb044ae496232964336073a9baa32ceb4a288e6ffcafd3a56247062207b43");

        insertVerse(db, 1, 3,
                "ٱلرَّحۡمَٰنِ ٱلرَّحِيمِ",
                "f699901907f77434120490e0dc9ccc4103cca177adf05c3002821db11a6aa52aaafc9ea644c1fcbb7dba6b1051df2b4b7ed000a1bfca4e41abfd6aee94777933");

        insertVerse(db, 1, 4,
                "مَٰلِكِ يَوۡمِ ٱلدِّينِ",
                "2b4b3ca017e0333def9e700064531c38d1c126ec8b446ee4c579612b6ea75c1588521d4eae1f7a2e760e425f681126ae96ad60c518853d80b73f3cce8b1226dc");

        insertVerse(db, 1, 5,
                "إِيَّاكَ نَعۡبُدُ وَإِيَّاكَ نَسۡتَعِينُ",
                "7ce0847d0f0c67b91cf00ca4f16f1e08905dd3171f091434efabdc05de89f19aaeb7dcf8a9fa07cd0ffed788d6de42dda89c51b20e9cd45bda339e6af284a5f9");

        insertVerse(db, 1, 6,
                "ٱهۡدِنَا ٱلصِّرَٰطَ ٱلۡمُسۡتَقِيمَ",
                "7bc324611d31a22c8e2a225debfabedde92b048934a2701a818a724317b0a549fb365fba589933cbc4b670096fb474f95bb5e7311da76dbeb52f418af38e0c70");

        insertVerse(db, 1, 7,
                "صِرَٰطَ ٱلَّذِينَ أَنۡعَمۡتَ عَلَيۡهِمۡ غَيۡرِ ٱلۡمَغۡضُوبِ عَلَيۡهِمۡ وَلَا ٱلضَّآلِّينَ",
                "df1239f351a9b986c8c48eff7e783a307889918c0e5faaa532b3ea03fac45f504c1d7075b2df9e50b9412a50a5a828abe83f2b60287ba941353a281bea1f7536");


        insertVerse(db,114, 1,
                "قُلۡ أَعُوذُ بِرَبِّ ٱلنَّاسِ",
                "16285dd284ed76fc1f6478c231f33fb7feb09eff4354af86ff932fc220b2c5d8d8fa80c98ea5d8d4b9d1292bc1690848895244a420da9af2a1b7c605715fe71a");

        insertVerse(db,114, 2,
                "مَلِكِ ٱلنَّاسِ",
                "dfbf1c4e43e453bac87a9b620ec808058982bb50761909c7731ddfeeca150e08645880068412f416f85220c7cf070c0605070a65d35709328cd4a72b1d916981");

        insertVerse(db,114, 3,
                "إِلَٰهِ ٱلنَّاسِ",
                "4dd3c938292bb031abe0608033072ef0c50a8482880b67e7e4b0bceb504aa7c19b312bb994122058d9707cf6bee8767ac01b1259d8975082c8bf57841db4eabf");

        insertVerse(db,114, 4,
                "مِن شَرِّ ٱلۡوَسۡوَاسِ ٱلۡخَنَّاسِ",
                "3df4653d77ec76078c96c18ebe0b71c1e8eb4adc40ca58d8754a3e07045ae97ed66c2acfb387e28ddeb976fc423df22a7280326be2e0b23d228ad3768c59ee17");

        insertVerse(db,114, 5,
                "ٱلَّذِي يُوَسۡوِسُ فِي صُدُورِ ٱلنَّاسِ",
                "35d5c7833f53e8bfed1b3783c03705359c03ddc5e566dc8982921adb6b84ab6bba197e2452bbb41ce75369e1cdd5e1a6c29af2d59f0f2fab0f86323db8b44ce6");

        insertVerse(db,114, 6,
                "مِنَ ٱلۡجِنَّةِ وَٱلنَّاسِ",
                "66a0e0996a80f4d7e3e86e790392d1e5938a2ba6f5080dd5a1aeaa07ff9b4f4664cc4df21fed9f066e3af62f797d280aaabebdd931bd4510e5b4c0f04a711d90");

        insertVerse(db,113, 1,
                "قُلۡ أَعُوذُ بِرَبِّ ٱلۡفَلَقِ",
                "414bcbab10549c04dc7b04a0cd902050d58f1248762cfaee95fb2fc3ab742c818395ada561032a899b55efaadc5d14e0b6a4baf537513b4d713383d1bc0dbfc6");

        insertVerse(db,113, 2,
                "مِن شَرِّ مَا خَلَقَ",
                "19c58c0c94726679a2b3d2ae30a734327f0ad31c3b99f8c00e4656c3aad81b9ccbd5d28b04c0968b4b188037c861f4c4b2625e1822cf959f2d71a28042641898");

        insertVerse(db,113, 3,
                "وَمِن شَرِّ غَاسِقٍ إِذَا وَقَبَ",
                "1d1fbfbdd75290d60c42b2d01a2da31da7e5eb8933e01e66bfabd1e3282219934bdd6bf62ef369b77dd6eaa72c426733d38d93fb48c2232318b24be48bade11d");

        insertVerse(db,113, 4,
                "وَمِن شَرِّ ٱلنَّفَّٰثَٰتِ فِي ٱلۡعُقَدِ",
                "d155428e91c8296765a540dd2de17b69658ab1470ce85fbce38e73dddc9ee2d32d123e86f81b584f69db900e12e69d2367ed43d7b96165eb11c1c1c8f7f2164e");

        insertVerse(db,113, 5,
                "وَمِن شَرِّ حَاسِدٍ إِذَا حَسَدَ",
                "0b8468f0683b697314b24ff3df299bf7ee7eec52f296207fb2000661788547df6c594ff5e7cbe70ad2f494441918799a911fa3be3ce54d9c8a5ebaeeafc21cca");

        insertVerse(db,112, 1,
                "قُلۡ هُوَ ٱللَّهُ أَحَدٌ",
                "ff005ce4d0b4b694442076a1769794ef0c507518869e8abff743d52c3211282f76c7d850644299a9819c3e1ecd7cba7c2f16d84507cbd147c4505cd074d26650");

        insertVerse(db,112, 2,
                "ٱللَّهُ ٱلصَّمَدُ",
                "d606564bd0f073b97b0caae8632cf3b317eb5cd7e06ac4224aa13dae64dfba5ca3b10a5ba2673b0cd87e02e5b02ef63c42857b0e98158b676097607ca4e37f90");

        insertVerse(db,112, 3,
                "لَمۡ يَلِدۡ وَلَمۡ يُولَدۡ",
                "6fee3929ca99774b2cf5e489540abf0ffaa05136dc48782baeb9b06661e8765df41d485bc45dc2514f86f7255bd2859cd47044715b385206eab738ec81237beb");

        insertVerse(db,112, 4,
                "وَلَمۡ يَكُن لَّهُۥ كُفُوًا أَحَدُۢ",
                "27d8019d19a09d58d74dcec9653ba0185533db09545273819c44023405df00751b2e01981c1a400d321bc8bcdde9edadfedbdbc6e506acac2538611068e76afe");

        insertVerse(db,111, 1,
                "تَبَّتۡ يَدَآ أَبِي لَهَبٖ وَتَبَّ",
                "7aa2ab38f0655af1014621a9dbc76a8109fd77dc82f2743aa15e575eaf8faa1c9f7c6355100af22f788df60e94b8e2b8d06ca3a10f708b02b906fa731f5c65d4");

        insertVerse(db,111, 2,
                "مَآ أَغۡنَىٰ عَنۡهُ مَالُهُۥ وَمَا كَسَبَ",
                "c70b2c63fab86fa6ef06bc2e3de2707fa2f97c828fa5df62e1e52eb53065d405eccbeb13adadd9b1ca93e757daec6f83b0e65bb156c83ab309f0579fd75db964");

        insertVerse(db,111, 3,
                "سَيَصۡلَىٰ نَارٗا ذَاتَ لَهَبٖ",
                "2e38f5aa2f8478cfb8e15f6c78b79136ea897fd96ea5977062bd431eec0047fe1a59a65f3dc111cb3930d1de65e3fd27935097d84ee96eb7733e56f581da9f04");

        insertVerse(db,111, 4,
                "وَٱمۡرَأَتُهُۥ حَمَّالَةَ ٱلۡحَطَبِ",
                "a37e753f162e52fe447a8b7f69ae67e7c80ad8dba7d9c7ada53b41d7abc623051b91bb2925665d1b78c6beb74ccbba4b7debc601a5fa4337400b7f02e6a3ceaf");

        insertVerse(db,111, 5,
                "فِي جِيدِهَا حَبۡلٞ مِّن مَّسَدِۢ",
                "7d047e990cec0d5d692beb5fa4f87a1e5cc31063f1fd33276c1c8d989553bdf136080d2d08cbd142904908ea79ac3ae843ea77c06fbfef258179286d4e116753");

        insertVerse(db,110, 1,
                "إِذَا جَآءَ نَصۡرُ ٱللَّهِ وَٱلۡفَتۡحُ",
                "f0cbbc58b8a297006915ebcbf205915a8dc497abd6d9181d86497b763d4da9e2a86499d356e1dc6ab04e82bbae4b84b745c44fb83daa1e917322fac242f9d8d0");

        insertVerse(db,110, 2,
                "وَرَأَيۡتَ ٱلنَّاسَ يَدۡخُلُونَ فِي دِينِ ٱللَّهِ أَفۡوَاجٗا",
                "ed5dcade51db1007641aac437cdb02b256754b6f17c7e9ce4dc471abbc0cda19a459b5d723c7c038866cde9245d8fc5742c868a8a70ec13a61150dd6b40921d5");

        insertVerse(db,110, 3,
                "فَسَبِّحۡ بِحَمۡدِ رَبِّكَ وَٱسۡتَغۡفِرۡهُۚ إِنَّهُۥ كَانَ تَوَّابَۢا",
                "7530b01fa18efe123cf499e82c9e1737f7117bccb161b45e19f2b8b6f8d10faee64b130687ee5079c2782572212775251e1fa2d28796e791ebc7c1cca1cc41a3");

        insertVerse(db,109, 1,
                "قُلۡ يَٰٓأَيُّهَا ٱلۡكَٰفِرُونَ",
                "64c0eefcc0922499333ccf7a0ecbab3f2e84aefd836cef688cbd7772bba537b32a892f9c0f9576fa87b4b437e961b04693db9e5fa4ed8b6936e3c253c2fc0a24");

        insertVerse(db,109, 2,
                "لَآ أَعۡبُدُ مَا تَعۡبُدُونَ",
                "a818d70a3697fb9a0ab361707da4bfa298d0192cd635c6bb517ed3c8fad6b4924be31bbeba670479cb748ed54d99d88722d1b46eeb7eddfbc146dd3963a88592");

        insertVerse(db,109, 3,
                "وَلَآ أَنتُمۡ عَٰبِدُونَ مَآ أَعۡبُدُ",
                "ef8cb8e27002759b355594f3bc387de7915e147dd9843c268a40e570661ad808c2cb6860d958f928789362439264314653e56c19b7b185aa5b18d092e3574ba6");

        insertVerse(db,109, 4,
                "وَلَآ أَنَا۠ عَابِدٞ مَّا عَبَدتُّمۡ",
                "93155cfe473b5e1f3ef4913c27ed68b0e23b228b62ad30536594e6ee93ae5ae5cf000a6c587f7413f731628398ccdbeec719c218cf76fe2929b7a53823443018");

        insertVerse(db,109, 5,
                "وَلَآ أَنتُمۡ عَٰبِدُونَ مَآ أَعۡبُدُ",
                "ef8cb8e27002759b355594f3bc387de7915e147dd9843c268a40e570661ad808c2cb6860d958f928789362439264314653e56c19b7b185aa5b18d092e3574ba6");

        insertVerse(db,109, 6,
                "لَكُمۡ دِينُكُمۡ وَلِيَ دِينِ",
                "82e90b210bb1ad0eb28c6a4c93326d2ef2c1b474e302190b59f9aba77ad13e651d8b979d3665451a285256aeb55a64418aa43e80e071ef5efaf33578140e3900");
    }

    //used to check if generated hash exists in trusted database
    public boolean isAuthentic(String hash) {
        SQLiteDatabase db = this.getReadableDatabase(); //open database in read mode

        //cursor used to store/read SQL query result
        Cursor cursor = db.rawQuery("SELECT 1 FROM verses WHERE hash = ?", new String[]{hash});

        boolean found = cursor.moveToFirst(); //returns true if matching hash found
        cursor.close(); //closes cursor after match found
        db.close(); //closes db
        return found; //returns reslt
    }

    //used to retrieve Surah and Ayah information of matching hash
    public String getVerseInfo(String hash) {

        SQLiteDatabase db = this.getReadableDatabase();

        //retrieve Surah and Ayah of matching hash
        Cursor cursor = db.rawQuery("SELECT surah_number, ayah_number FROM verses WHERE hash = ?", new String[]{hash});

        String info = "";

        if (cursor.moveToFirst()) { //ensure matching row exists
            int surah = cursor.getInt(0); //retrieve Surah number from 1st column
            int ayah = cursor.getInt(1); //retrieve Ayah number from 2nd column
            info = "Surah " + surah + ", Ayah " + ayah; //build final verse info
        }
        cursor.close();
        db.close();
        return info; //returns result/final info
    }
}