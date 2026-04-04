package edu.cs.uga.project4;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import com.opencsv.CSVReader;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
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

    private static String TAG = "MainActivity";
    private CountriesData countriesData = null;
    private Quiz currentQuiz = null;
    private boolean quizFinished = false;
    public int savedQNum;
    public int savedQScore;

    private static final String KEY_QNUM = "QNum";
    private static final String KEY_SCORE = "Score";
    private static final String KEY_QUIZ = "CurrentQuiz";
    private static final String KEY_QUIZ_FINISHED = "QuizFinished";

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
        countriesData.open();
        new InitializeCountriesTask().execute();

        if (savedInstanceState != null) {
            savedQNum = savedInstanceState.getInt(KEY_QNUM, 0);
            savedQScore = savedInstanceState.getInt(KEY_SCORE, 0);
            quizFinished = savedInstanceState.getBoolean(KEY_QUIZ_FINISHED, false);
            currentQuiz = (Quiz) savedInstanceState.getSerializable(KEY_QUIZ);
        }

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.mainFrag, new SplashPage())
                    .commit();
        }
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

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_QNUM, savedQNum);
        outState.putInt(KEY_SCORE, savedQScore);
        outState.putBoolean(KEY_QUIZ_FINISHED, quizFinished);
        outState.putSerializable(KEY_QUIZ, currentQuiz);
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

    public void startNewQuiz() {
        List<Country> allCountries = countriesData.getAllCountries();
        currentQuiz = makeQuiz(allCountries);
        savedQNum = 0;
        savedQScore = 0;
        quizFinished = false;
    }

    public Quiz getCurrentQuiz() {
        return currentQuiz;
    }
    public CountriesData getCountriesData() {
        return countriesData;
    }
    public void setSavedQNum(int qNum) {savedQNum = qNum;}
    public int getSavedQNum() {return savedQNum;}

    public void recordAnswer(int questionIndex, int selectedAnswerIndex) {

        if (currentQuiz == null)
            return;
        Question question = currentQuiz.getQuestions().get(questionIndex);
        if (question.isAnswered())
            return;

        question.setAnswered(true);
        question.setSelectedAnswerIndex(selectedAnswerIndex);
        if (selectedAnswerIndex == question.getCorrectAnswerIndex())
            currentQuiz.incrementScore();

        currentQuiz.incrementQuestionsAnswered();
        savedQNum = currentQuiz.getQuestionsAnswered();
        savedQScore = currentQuiz.getCurrentScore();

        Log.d(TAG, "recordAnswer(): q=" + questionIndex
                + ", selected=" + selectedAnswerIndex
                + ", correct=" + question.getCorrectAnswerIndex()
                + ", score=" + currentQuiz.getCurrentScore());

        if (currentQuiz.getQuestionsAnswered() == 6) {
            finishQuiz();
        }
    }

    public void finishQuiz() {
        if (currentQuiz == null || quizFinished) {
            return;
        }
        quizFinished = true;
        int finalScore = currentQuiz.getCurrentScore();
        Log.d(TAG, "finishQuiz(): final score = " + finalScore);
        String quizDate = new java.text.SimpleDateFormat("MM/dd/yyyy", java.util.Locale.US).format(new java.util.Date());
        QuizResult quizResult = new QuizResult(quizDate, finalScore);
        new SaveQuizResultTask().execute(quizResult);
    }

    private class InitializeCountriesTask extends AsyncTask<Void, Integer>{
    @Override
    protected Integer doInBackground(Void... params) {
        List<Country> countries;
        int countriesCount = countriesData.getCountriesCount();
        if (countriesCount == 0) {
            countries = readCountriesFromCsv();
            Log.d(TAG, "readCountriesFromCsv(): countries read from CSV: " + countries.size());
            countriesData.storeCountries(countries);
            countriesCount = countriesData.getCountriesCount();
            Log.d(TAG, "InitializeCountriesTask: countries stored in db: " + countriesCount);
        }

        //countriesData.close();

        return countriesCount;
    }

    @Override
    protected void onPostExecute(Integer count) {
        Log.d(TAG, "InitializeCountriesTask.onPostExecute(): count: " + count);
        Toast.makeText(MainActivity.this, "Countries loaded: " + count, Toast.LENGTH_LONG).show();
    }

    }

    private class SaveQuizResultTask extends AsyncTask<QuizResult, QuizResult> {
        @Override
        protected QuizResult doInBackground(QuizResult... quizResults) {
            countriesData.storeQuiz(quizResults[0]);
            return quizResults[0];
        }

        @Override
        protected void onPostExecute(QuizResult quizResult) {
            Log.d(TAG, "Quiz saved: " + quizResult.getQuizDate() + " score=" + quizResult.getScore());
            getSupportFragmentManager().beginTransaction().replace(R.id.mainFrag, new ScorePage()).addToBackStack(null).commit();
        }
    }

}

