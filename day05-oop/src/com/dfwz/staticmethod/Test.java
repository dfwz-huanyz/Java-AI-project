package com.dfwz.staticmethod;

public class Test {
    public static void main(String[] args) {
        Student.printHelloWorld();
        Student s1=new Student();
        s1.setScore(59.5);
        s1.printPass();
    }
}
