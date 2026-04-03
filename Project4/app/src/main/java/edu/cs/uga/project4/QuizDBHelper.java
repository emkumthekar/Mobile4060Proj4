package edu.cs.uga.project4;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class QuizDBHelper extends SQLiteOpenHelper{
    private static String DB_NAME = "country_quiz.db";
    private static int DB_VERSION = 1;

    private static QuizDBHelper dbHelperInstance;
    // tables
    public static final String TABLE_COUNTRIES = "countries";
    public static final String COUNTRIES_COLUMN_ID = "_id";
    public static final String COUNTRIES_COLUMN_NAME = "country_name";
    public static final String COUNTRIES_COLUMN_CAPITAL = "capital_name";
    public static final String COUNTRIES_COLUMN_CONTINENT = "continent_name";

    public static final String TABLE_QUIZZES = "quizzes";
    public static final String QUIZZES_COLUMN_ID = "_id";
    public static final String QUIZZES_COLUMN_DATE = "quiz_date";
    public static final String QUIZZES_COLUMN_SCORE = "score";

    // create tables
    private static final String CREATE_COUNTRIES =
            "CREATE TABLE " + TABLE_COUNTRIES + " ("
                    + COUNTRIES_COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + COUNTRIES_COLUMN_NAME + " TEXT NOT NULL, "
                    + COUNTRIES_COLUMN_CAPITAL + " TEXT NOT NULL, "
                    + COUNTRIES_COLUMN_CONTINENT + " TEXT NOT NULL"
                    + ");";

    private static final String CREATE_QUIZZES =
            "CREATE TABLE " + TABLE_QUIZZES + " ("
                    + QUIZZES_COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + QUIZZES_COLUMN_DATE + " TEXT NOT NULL, "
                    + QUIZZES_COLUMN_SCORE + " INTEGER NOT NULL"
                    + ");";

    private QuizDBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    public static synchronized QuizDBHelper getInstance(Context context) {
        if (dbHelperInstance == null)
            dbHelperInstance = new QuizDBHelper(context.getApplicationContext());
        return dbHelperInstance;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_COUNTRIES);
        db.execSQL(CREATE_QUIZZES);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_QUIZZES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COUNTRIES);
        onCreate(db);
    }
}