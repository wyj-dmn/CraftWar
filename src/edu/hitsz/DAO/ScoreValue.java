package edu.hitsz.DAO;

public class ScoreValue {
    private String playerName;
    private int score;
    private int rank;
    private int time;

    public ScoreValue(String playerName, int score, int rank, int time) {
        this.playerName = playerName;
        this.score = score;
        this.rank = rank;
        this.time = time;
    }

    public String getPlayerName() {
        return this.playerName;
    }

    public int getscore() {
        return this.score;
    }

    public int getrank() {
        return this.rank;
    }

    public int gettime() {
        return this.time;
    }

    public void setPlayername(String PlayerName) {
        this.playerName = PlayerName;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
