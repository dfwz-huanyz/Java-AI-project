package com.dfwz.abstract1;

public class AbstractDemo1 {
    public static void main(String[] args) {
//        A a=new A();
        B b=new B();
        b.setName("张三");
        b.setAge(18);
        System.out.println(b.getName());
        System.out.println(b.getAge());
        b.show();
        b.show1();
    }
}
