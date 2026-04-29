package com.dfwz.polymorphism2;

public class Test {
    public static void main(String[] args) {
        Animal a1=new Wolf();
        a1.run();
        // a1.eat(); // 报错

        Wolf w=new Wolf();
        go(w);

        Dolphin d=new Dolphin();
        go(d);
    }

    public static void go(Animal a){
        System.out.println("开始---------------------");
        a.run();
    }
}
