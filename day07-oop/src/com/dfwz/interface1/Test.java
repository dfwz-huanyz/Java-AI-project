package com.dfwz.interface1;

public class Test {
    public static void main(String[] args) {
        C c=new C();
        c.run();
        System.out.println(c.go());
        c.play();
    }
}
class C implements A,B{
    @Override
    public void run() {
        System.out.println("111");
    }

    @Override
    public String go() {
        return "666";
    }

    @Override
    public void play() {
        System.out.println("999");
    }
}