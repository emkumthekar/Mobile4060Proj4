package edu.cs.uga.project4;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class CountriesData {
    private SQLiteDatabase db;
    private SQLiteOpenHelper dbHelper;

    public CountriesData(Context context){
        this.dbHelper = QuizDBHelper.getInstance(context);
    }

    public void open(){
        db = dbHelper.getWritableDatabase();
    }

    public void close(){
        if(dbHelper != null)
            dbHelper.close();
    }

    public Country storeCountry(Country country) {
        ContentValues values = new ContentValues();
        values.put(QuizDBHelper.COUNTRIES_COLUMN_NAME, country.getCountryName());
        values.put(QuizDBHelper.COUNTRIES_COLUMN_CAPITAL, country.getCapitalName());
        values.put(QuizDBHelper.COUNTRIES_COLUMN_CONTINENT, country.getContinentName());
        long id = db.insert(QuizDBHelper.TABLE_COUNTRIES, null, values);
        country.setId(id);
        return country;
    }

    public int getCountriesCount() {
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + QuizDBHelper.TABLE_COUNTRIES, null);
        int count = 0;
        if (cursor.moveToFirst())
            count = cursor.getInt(0);
        cursor.close();
        return count;
    }

    public List<Country> getAllCountries() {
        ArrayList<Country> countries = new ArrayList<>();
        Cursor cursor = null;
        try {
            cursor = db.query(QuizDBHelper.TABLE_COUNTRIES, null, null, null, null, null,
                    QuizDBHelper.COUNTRIES_COLUMN_NAME + " ASC"
            );

            while (cursor.moveToNext()) {
                long id = cursor.getLong(cursor.getColumnIndexOrThrow(QuizDBHelper.COUNTRIES_COLUMN_ID));
                String countryName = cursor.getString(cursor.getColumnIndexOrThrow(QuizDBHelper.COUNTRIES_COLUMN_NAME));
                String capitalName = cursor.getString(cursor.getColumnIndexOrThrow(QuizDBHelper.COUNTRIES_COLUMN_CAPITAL));
                String continentName = cursor.getString(cursor.getColumnIndexOrThrow(QuizDBHelper.COUNTRIES_COLUMN_CONTINENT));
                Country country = new Country(countryName, capitalName, continentName);
                country.setId(id);
                countries.add(country);
            }
        } finally {
            if (cursor != null)
                cursor.close();
        }
        return countries;
    }

    public QuizResult storeQuiz(QuizResult quizResult) {
        ContentValues values = new ContentValues();
        values.put(QuizDBHelper.QUIZZES_COLUMN_DATE, quizResult.getQuizDate());
        values.put(QuizDBHelper.QUIZZES_COLUMN_SCORE, quizResult.getScore());
        long id = db.insert(QuizDBHelper.TABLE_QUIZZES, null, values);
        quizResult.setId(id);
        return quizResult;
    }

    public List<QuizResult> retrieveAllQuizes() {
        ArrayList<QuizResult> results = new ArrayList<>();
        Cursor cursor = null;
        try {
            cursor = db.query(QuizDBHelper.TABLE_QUIZZES, null, null, null, null, null, QuizDBHelper.QUIZZES_COLUMN_DATE + " DESC");

            while (cursor.moveToNext()) {
                long id = cursor.getLong(cursor.getColumnIndexOrThrow(QuizDBHelper.QUIZZES_COLUMN_ID));
                String quizDate = cursor.getString(cursor.getColumnIndexOrThrow(QuizDBHelper.QUIZZES_COLUMN_DATE));
                int score = cursor.getInt(cursor.getColumnIndexOrThrow(QuizDBHelper.QUIZZES_COLUMN_SCORE));
                QuizResult result = new QuizResult(quizDate, score);
                result.setId(id);
                results.add(result);
            }
        } finally {
            if (cursor != null)
                cursor.close();
        }
        return results;
    }

    public void storeCountries(List<Country> countries) {
        for (Country country : countries) {
            storeCountry(country);
        }
    }

    public boolean isDBOpen() {
        return db != null && db.isOpen();
    }

}