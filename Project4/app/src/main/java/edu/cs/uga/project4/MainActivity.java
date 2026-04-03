package edu.cs.uga.project4;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import com.opencsv.CSVReader;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.ThreadLocalRandom;


public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private CountriesData countriesData = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        countriesData = new CountriesData(this);
        new InitializeCountriesTask().execute();


    }

    @Override
    public void onResume() {
        super.onResume();
        if (countriesData != null && !countriesData.isDBOpen()) {
            countriesData.open();
            Log.d(TAG, "MainActivity.onResume(): opening DB");
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (countriesData != null) {
            countriesData.close();
            Log.d(TAG, "MainActivity.onPause(): closing DB");
        }
    }

    private List<Country> readCountriesFromCsv() {
        List<Country> countries = new ArrayList<>();
        try {
            InputStream inputStream = getAssets().open("countries_data.csv");
            CSVReader reader = new CSVReader(new InputStreamReader(inputStream));
            String[] nextRow;
           // reader.readNext();

            while ((nextRow = reader.readNext()) != null) {
                String countryName = nextRow[0].trim();
                String capitalName = nextRow[1].trim();
                String continentName = nextRow[2].trim();
                Country country = new Country(countryName, capitalName, continentName);
                countries.add(country);
            }
            reader.close();

        } catch (Exception e) {
            Log.e("CSV", "Error reading CSV file", e);
        }

        return countries;
    }

    private Quiz makeQuiz(List<Country> allCountries) {
        List<Question> questions = new ArrayList<>();
        List<Country> availableCountries = new ArrayList<>(allCountries);

        // Choose six countries for the quiz
        for (int i = 0; i < 6; i++) {
            int countryIndex = ThreadLocalRandom.current().nextInt(availableCountries.size());
            Country selectedCountry = availableCountries.remove(countryIndex);
            String correctCapital = selectedCountry.getCapitalName();
            List<String> answerChoices = new ArrayList<>();
            answerChoices.add(correctCapital);

            // Add two incorrect capitals for answer choices
            while (answerChoices.size() < 3) {
                int wrongIndex = ThreadLocalRandom.current().nextInt(allCountries.size());
                String wrongCapital = allCountries.get(wrongIndex).getCapitalName();
                if (!answerChoices.contains(wrongCapital))
                    answerChoices.add(wrongCapital);
            }

            // Shuffle answer choices
            Collections.shuffle(answerChoices);

            // Set correct answer index
            int correctAnswerIndex = answerChoices.indexOf(correctCapital);

            Question question = new Question(selectedCountry.getCountryName(), correctCapital, answerChoices, correctAnswerIndex);
            questions.add(question);
        }
        return new Quiz(questions);
    }

    private class InitializeCountriesTask extends AsyncTask<Void, Integer>{
    @Override
    protected Integer doInBackground(Void... params) {
        List<Country> countries;
        int countriesCount;

        CountriesData countriesData = new CountriesData(MainActivity.this);
        countriesData.open();

        countriesCount = countriesData.getCountriesCount();
        if (countriesCount == 0) {
            countries = readCountriesFromCsv();
            Log.d(TAG, "readCountriesFromCsv(): countries read from CSV: " + countries.size());
            countriesData.storeCountries(countries);
            Log.d(TAG, "InitializeCountriesTask: countries stored in db: " + countriesCount);
        }

        //countriesData.close();

        return countriesCount;
    }

    @Override
    protected void onPostExecute(Integer count) {
        Log.d(TAG, "InitializeCountriesTask.onPostExecute(): count: " + count);
        Toast.makeText(MainActivity.this, "Countries loaded: " + count, Toast.LENGTH_LONG).show();
        List<Country> allCountries = countriesData.getAllCountries();
        Quiz quiz = makeQuiz(allCountries);

        for (Question question : quiz.getQuestions()) {
            Log.d(TAG, "Question country: " + question.getCountryName());
            Log.d(TAG, "Choices: " + question.getAnswerChoices());
            Log.d(TAG, "Correct index: " + question.getCorrectAnswerIndex());
        }
    }

    }

}

