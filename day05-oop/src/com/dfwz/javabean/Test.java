package com.dfwz.javabean;

public class Test {
    public static void main(String[] args) {
        Student s1=new Student();
        s1.setName("张三");
        s1.setAge(19);
        s1.setChinese(100);
        s1.setMath(100);
        System.out.println(s1.getName());
        System.out.println(s1.getAge());
        System.out.println(s1.getChinese());
        System.out.println(s1.getMath());

        Student s2=new Student("李四",20,59,80);
        System.out.println(s2.getName());
        System.out.println(s2.getAge());
        System.out.println(s2.getChinese());
        System.out.println(s2.getMath());

        StudentOperator operator1=new StudentOperator(s1);
        operator1.printTotalScore();
        operator1.printAverageScore();

        StudentOperator operator2=new StudentOperator(s2);
        operator2.printTotalScore();
        operator2.printAverageScore();
    }
}
