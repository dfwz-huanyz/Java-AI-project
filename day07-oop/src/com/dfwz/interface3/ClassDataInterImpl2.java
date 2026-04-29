package com.dfwz.interface3;

public class ClassDataInterImpl2 implements ClassDataInter{
    private Student[] students;
    public ClassDataInterImpl2(Student[] students){
        this.students=students;
    }
    @Override
    public void printAllStudentInfos() {
        int maleCount=0;
        System.out.println("学生信息如下：");
        for(Student s:students){
            System.out.println(s.getName()+" "+s.getSex()+" "+s.getScore());
            if(s.getSex()=='男'){
                maleCount++;
            }
        }
        System.out.println("男学生人数："+maleCount);
        System.out.println("女学生人数："+(students.length-maleCount));
    }

    @Override
    public void printAverageScore() {
        double sum=0;
        double min=students[0].getScore();
        double max=students[0].getScore();
        for(Student s:students){
            sum+=s.getScore();
            if(s.getScore()>max){
                max=s.getScore();
            }
            if(s.getScore()<min){
                min=s.getScore();
            }
        }
        System.out.println("最高分为："+max);
        System.out.println("最低分为："+min);
        System.out.println("平均成绩为："+(sum-max-min)/(students.length-2));
    }
}
