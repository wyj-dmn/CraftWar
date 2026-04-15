package edu.hitsz.DAO;
import java.util.LinkedList;

public interface ScoreValueDao {
    abstract void SaveRecord();
    abstract void DeleteRecord();
    abstract LinkedList<ScoreValue> getAllRecored();
    
} 
