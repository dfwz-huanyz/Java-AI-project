package com.dfwz.polymorphism2;

public class Dolphin extends Animal {
    String name="海豚";

    @Override
    public void run() {
        System.out.println("🐬会游~~~");
    }

    public void eat(){
        System.out.println("海豚吃东西");
    }
}
