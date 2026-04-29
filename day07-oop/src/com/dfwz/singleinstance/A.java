package com.dfwz.singleinstance;
 // 饿汉式单例类
public class A {
    private A() {
    }

    private static final A a=new A();

    public static A getInstance(){
        return a;
    }
}
