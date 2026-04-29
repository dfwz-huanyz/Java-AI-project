package com.dfwz.capsulation;

public class Student {
    String name;
    private int age;
    private double chinese;
    private double math;

    public void setAge(int age){ // 赋值
        if(age>0&&age<200){
            this.age=age;
        }
        else{
            System.out.println("输入的数据非法");
        }
    }

    public int getAge() { // 取值
        return age;
    }

    public void setChinese(double chinese){
        this.chinese=chinese;
    }

    public double getChinese() {
        return chinese;
    }

    public void setMath(double math) {
        this.math = math;
    }

    public double getMath() {
        return math;
    }
}
