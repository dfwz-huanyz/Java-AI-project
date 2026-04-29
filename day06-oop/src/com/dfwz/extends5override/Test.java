package com.dfwz.extends5override;

public class Test {
    public static void main(String[] args) {
        Cat c=new Cat();
        c.cry();
    }
}

class Cat extends Animal{
    @Override
    public void cry(){
        System.out.println("🐱会叫~~~");
    }
}

class Animal{
    public void cry(){
        System.out.println("动物会叫~");
    }
}