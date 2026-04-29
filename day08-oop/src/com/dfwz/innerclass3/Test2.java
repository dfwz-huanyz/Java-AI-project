package com.dfwz.innerclass3;

public class Test2 {
    public static void main(String[] args) {
        Swim1 s=new Student();
        start(s);
        Swim1 t=new Teacher();
        start(t);
    }
    public static void start(Swim1 s){
        System.out.println("开始");
        s.swimming();
        System.out.println("结束");
    }
}

class Student implements Swim1{
    @Override
    public void swimming() {
        System.out.println("学生🏊‍");
    }
}

class Teacher implements Swim1{
    @Override
    public void swimming() {
        System.out.println("老师🏊‍");
    }
}

interface Swim1{
    void swimming();
}