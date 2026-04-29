package com.dfwz.innerclass3;

public class Test {
    public static void main(String[] args) {
        Animal a=new Animal() {
            @Override
            public void cry() {
                System.out.println("🐱喵喵喵");
            }
        };
        a.cry();
        Animal b=new Animal() {
            @Override
            public void cry() {
                System.out.println("🐕汪汪汪");
            }
        };
        b.cry();
    }
}
