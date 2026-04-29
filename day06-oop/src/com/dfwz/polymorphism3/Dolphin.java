package com.dfwz.polymorphism3;

public class Dolphin extends Animal {
    String name="海豚";

    @Override
    public void run() {
        System.out.println("🐬会游~~~");
    }

    public void shrinkHead(){
        System.out.println("海豚缩头");
    }
}
