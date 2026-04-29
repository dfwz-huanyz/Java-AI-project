package com.dfwz.polymorphism2;

public class Wolf extends Animal {
    String name="狼";

    @Override
    public void run() {
        System.out.println("🐺会跑~~~");
    }

    public void eat(){
        System.out.println("狼吃羊");
    }
}
