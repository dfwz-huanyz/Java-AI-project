package com.dfwz.javabean;

public class StudentOperator {
    private Student s;

    public StudentOperator(){}
    public StudentOperator(Student s){
        this.s=s;
    }

    public void printTotalScore(){
        System.out.println(s.getName()+"的总成绩是"+(s.getChinese()+s.getMath()));
    }

    public void printAverageScore(){
        System.out.println(s.getName()+"的平均成绩是"+(s.getChinese()+s.getMath())/2);
    }
}
