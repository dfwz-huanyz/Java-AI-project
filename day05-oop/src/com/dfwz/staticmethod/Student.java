package com.dfwz.staticmethod;

public class Student {
    private double score;

    public static void printHelloWorld(){
        System.out.println("hello world");
        System.out.println("hello world");
        System.out.println("hello world");
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public void printPass(){
        System.out.println(this.score>=60?"通过了":"挂科了");
    }
}
