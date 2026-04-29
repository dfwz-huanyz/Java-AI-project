package com.dfwz.extends4feature;

public class Test2 {
    public static void main(String[] args) {
        Zi zi=new Zi();
        zi.show();
    }
}

class Fu{
    String name="Fu的name";
    public void run(){
        System.out.println("Fu的run");
    }
}

class Zi extends Fu{
    String name="Zi的name";
    public void show(){
        String name="show的name";
        System.out.println(name); // show的name
        System.out.println(this.name); // Zi的name
        System.out.println(super.name); // Fu的name
        run(); // Zi的run
        super.run(); // Fu的run
    }
    public void run(){
        System.out.println("Zi的run");
    }
}