package com.dfwz.type;

public class TypeDemo1 {
    public static void main(String[] args) {
        byte a=10;
        print1(a); // 自动类型转换，小转大
        print2(a);

        System.out.println("------------------------------------");

        // 强制类型转换, 大转小
        int b=10;
        byte c=(byte)b;
        print3(c);

        System.out.println("------------------------------------");

        int m=1000;
        byte n=(byte)m;
        System.out.println(m);
        System.out.println(n); // 数据溢出

        System.out.println("------------------------------------");

        double d=3.14;
        int k=(int)d;
        System.out.println(d);
        System.out.println(k);
    }

    public static void print1(int a){
        System.out.println(a);
    }

    public static void print2(double a){
        System.out.println(a);
    }

    public static void print3(byte a){
        System.out.println(a);
    }
}
