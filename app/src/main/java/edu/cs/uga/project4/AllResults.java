package edu.cs.uga.project4;

public class AllResults {
    String date;
    int score;
    public AllResults(String date, int score) {
        this.date = date;
        this.score = score;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int i) {
        this.score =i;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
