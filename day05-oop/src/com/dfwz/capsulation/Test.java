package com.dfwz.capsulation;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Student s1=new Student();
        s1.setAge(sc.nextInt());
        System.out.println(s1.getAge());
    }
}
