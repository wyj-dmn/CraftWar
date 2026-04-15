package edu.hitsz.DAO;

public class ScoreValue {
    private String Player_Name;
    private int score;
    private int rank;
    private int time;
    public ScoreValue(String Player_Name,int score,int rank,int time){
        this.Player_Name=Player_Name;
        this.score=score;
        this.rank=rank;
        this.time=time;
    }
    public String getPlayer_name(){
        return this.Player_Name;
    }
    public int get_score(){
        return this.score;
    }
    public int get_rank(){
        return this.rank;
    }
    public int get_time(){
        return this.time;
    }
    public void setPlayer_name(String Player_name){
        this.Player_Name=Player_name;

    }
    public void setTime(int time){
        this.time=time;
    }
    public void setRank(int rank){
        this.rank=rank;
    }
    public void setScore(int score){
        this.score=score;
    }
}
