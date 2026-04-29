package com.dfwz.object;

public class Test {
    public static void main(String[] args) {
        Student s1=new Student();
        s1.name="小明";
        s1.score1=100;
        s1.score2=100;
        s1.printAllScore();
        s1.printAverageScore();

        Student s2=new Student();
        s2.name="小王";
        s2.score1=59;
        s2.score2=100;
        s2.printAllScore();
        s2.printAverageScore();
    }
}
