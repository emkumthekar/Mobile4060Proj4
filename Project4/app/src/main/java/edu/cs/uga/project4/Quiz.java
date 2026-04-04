package edu.cs.uga.project4;

import java.io.Serializable;
import java.util.List;

/**
 * This class represents a quiz object containing 6 questions
 */
public class Quiz implements Serializable {
    private List<Question> questions;
    private int currentScore;
    private int questionsAnswered;
    private static long serialVersionUID = 1L;
    public Quiz(List<Question> questions) {
        this.questions = questions;
        this.currentScore = 0;
        this.questionsAnswered = 0;
    }
    public List<Question> getQuestions() {
        return questions;
    }
    public int getCurrentScore() {
        return currentScore;
    }
    public void setCurrentScore(int currentScore) {
        this.currentScore = currentScore;
    }
    public void incrementScore() {
        currentScore++;
    }
    public void incrementQuestionsAnswered() {
        questionsAnswered++;
    }
    public int getQuestionsAnswered() {
        return questionsAnswered;
    }

}
