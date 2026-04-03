package edu.cs.uga.project4;

public class QuizResult {
    private long id;
    private String quizDate;
    private int score;

    public QuizResult() {
        this.id = -1;
        this.quizDate = null;
        this.score = 0;
    }

    public QuizResult(String quizDate, int score) {
        this.id = -1;
        this.quizDate = quizDate;
        this.score = score;
    }

    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getQuizDate() {
        return quizDate;
    }
    public void setQuizDate(String quizDate) {
        this.quizDate = quizDate;
    }
    public int getScore() {
        return score;
    }
    public void setScore(int score) {
        this.score = score;
    }
}