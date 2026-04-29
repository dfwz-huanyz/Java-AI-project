package com.dfwz.polymorphism1;

public class Test {
    public static void main(String[] args) {
        Animal a1=new Dolphin();
        a1.run(); // 编译看左边，运行看右边
        System.out.println(a1.name); // 编译看左边，运行也看左边

        Animal a2=new Wolf();
        a2.run(); // 编译看左边，运行看右边
        System.out.println(a2.name); // 编译看左边，运行也看左边
    }
}
