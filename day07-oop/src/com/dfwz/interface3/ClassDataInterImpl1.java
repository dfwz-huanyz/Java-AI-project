package com.dfwz.interface3;

public class ClassDataInterImpl1 implements ClassDataInter{
    private Student[] students;
    public ClassDataInterImpl1(Student[] students){
        this.students=students;
    }
    @Override
    public void printAllStudentInfos() {
        System.out.println("学生信息如下：");
        for(Student s:students){
            System.out.println(s.getName()+" "+s.getSex()+" "+s.getScore());
        }
    }

    @Override
    public void printAverageScore() {
        double sum=0;
        for(Student s:students){
            sum+=s.getScore();
        }
        System.out.println("平均成绩为："+(sum/students.length));
    }
}
