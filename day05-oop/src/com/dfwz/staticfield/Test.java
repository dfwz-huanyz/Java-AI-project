package com.dfwz.staticfield;

public class Test {
    public static void main(String[] args) {
        Student.name="仇远";
        System.out.println(Student.name);
        Student s1=new Student();
        s1.name="奥古斯塔";
        s1.age=20;
        Student s2=new Student();
        s2.name="卡提希娅";
        s2.age=18;
        System.out.println(s1.name);
        System.out.println(s1.age);
    }
}
