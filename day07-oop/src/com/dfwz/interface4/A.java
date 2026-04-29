package com.dfwz.interface4;

public interface A {
    default void run(){
        System.out.println("run");
        cry();
    }
    static void go(){
        System.out.println("go");
    }
    private void cry(){
        System.out.println("cry");
    }
}
