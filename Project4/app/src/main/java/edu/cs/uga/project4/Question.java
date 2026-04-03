package edu.cs.uga.project4;

import java.util.List;

/**
 * This class represents a question object for a quiz
 */
public class Question {
    private String countryName;
    private String correctCapital;
    private List<String> answerChoices;
    private int correctAnswerIndex;

    public Question(String countryName, String correctCapital, List<String> answerChoices, int correctAnswerIndex) {
        this.countryName = countryName;
        this.correctCapital = correctCapital;
        this.answerChoices = answerChoices;
        this.correctAnswerIndex = correctAnswerIndex;
    }

    public String getCountryName() {
        return countryName;
    }
    public String getCorrectCapital() {
        return correctCapital;
    }
    public List<String> getAnswerChoices() {
        return answerChoices;
    }
    public int getCorrectAnswerIndex() {
        return correctAnswerIndex;
    }
}
