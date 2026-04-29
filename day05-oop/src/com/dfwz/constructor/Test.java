package com.dfwz.constructor;

public class Test {
    public static void main(String[] args) {
        Student s1=new Student();
        s1.name="小王";
        s1.age=20;
        s1.sex='男';
        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.sex);

        System.out.println("------------------------------");

        Student s2=new Student("小慧",18,'女');
        System.out.println(s2.name);
        System.out.println(s2.age);
        System.out.println(s2.sex);
    }
}
