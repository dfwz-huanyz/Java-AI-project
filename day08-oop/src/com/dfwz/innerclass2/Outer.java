package com.dfwz.innerclass2;

public class Outer {
    private static String name;
    private int age;
    public static void run(){
        System.out.println("run");
    }
    // 静态内部类
    public static class Inner{
        public void show(){
            System.out.println(name);
            run();
            //System.out.println(age);
        }
    }
}
