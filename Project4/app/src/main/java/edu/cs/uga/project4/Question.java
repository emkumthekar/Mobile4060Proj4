package edu.cs.uga.project4;

import java.io.Serializable;
import java.util.List;

/**
 * This class represents a question object for a quiz
 */
public class Question implements Serializable {
    private String countryName;
    private String correctCapital;
    private List<String> answerChoices;
    private int correctAnswerIndex;
    private int selectedAnswerIndex;
    private boolean answered = false;

    private static long serialVersionUID = 1L;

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
    public void setSelectedAnswerIndex(int index){this.selectedAnswerIndex = index;}
    public int getSelectedAnswerIndex(){return selectedAnswerIndex;}
    public boolean isAnswered() {
        return answered;
    }
    public void setAnswered(boolean answered) {
        this.answered = answered;
    }
}
