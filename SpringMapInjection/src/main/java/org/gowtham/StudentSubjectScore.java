package org.gowtham;

import java.util.Map;

public class StudentSubjectScore {
    private String name;
    private Map<String, Integer> subjectScore;

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public void setSubjectScore(Map<String, Integer> subjectScore){
        this.subjectScore = subjectScore;
    }
    public Map<String, Integer> getSubjectScore(){
        return subjectScore;
    }
}
