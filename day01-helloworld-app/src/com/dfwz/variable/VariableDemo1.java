package com.dfwz.variable;

public class VariableDemo1 {
    public static void main(String[] args) {
        printVariable();
    }
    public static void printVariable(){
        int a = 10;
        System.out.println(a);
        double b=18.22;
        System.out.println(b);
        System.out.println("-------------------------------");

        a=a+3;
        System.out.println(a);
        b=a+b;
        System.out.println(b);
        System.out.println("-------------------------------");


        char ch='A';
        System.out.println(ch);
        System.out.println(ch+1);
        System.out.println("-------------------------------");


        int c=0B01100001;
        System.out.println(c);
        int d=0XFA;
        System.out.println(d);
    }
}
