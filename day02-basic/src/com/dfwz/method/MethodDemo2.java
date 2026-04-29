package com.dfwz.method;

public class MethodDemo2 {
    public static void main(String[] args) {
        print(10);
        print(10.5);
        print("hello world");
        print(10,20L);
        print(10.5,20);
    }

    // 方法重载
    public static void print(int a){
        System.out.println(a);
    }

    public static void print(double a){
        System.out.println(a);
    }

    public static void print(String a){
        System.out.println(a);
    }

    public static void print(int a,double b){
        System.out.println(a+b);
    }

    public static void print(double a,int b){
        System.out.println(a+b);
    }
}
