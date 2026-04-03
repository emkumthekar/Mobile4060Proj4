package edu.cs.uga.project4;

import java.util.List;

/**
 * This class represents a quiz object containing 6 questions
 */
public class Quiz {
    private List<Question> questions;
    private int currentScore;
    private int questionsAnsweredSoFar;

    public Quiz(List<Question> questions) {
        this.questions = questions;
        this.currentScore = 0;
        this.questionsAnsweredSoFar = 0;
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
    public int getQuestionsAnsweredSoFar() {
        return questionsAnsweredSoFar;
    }
    public void setQuestionsAnsweredSoFar(int questionsAnsweredSoFar) {
        this.questionsAnsweredSoFar = questionsAnsweredSoFar;
    }
}
