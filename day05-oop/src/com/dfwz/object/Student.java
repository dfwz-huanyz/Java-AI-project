package com.dfwz.object;

public class Student {
    String name;
    double score1;
    double score2;

    public void printAllScore(){
        System.out.println(name+"的总成绩是:"+(score1+score2));
    }

    public void printAverageScore(){
        System.out.println(name+"的平均成绩是:"+(score1+score2)/2);
    }
}
