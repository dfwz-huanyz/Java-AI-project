package com.dfwz.interface4;

public class Test {
    public static void main(String[] args) {
        AImpl ai=new AImpl();
        ai.run();
        A.go();
    }
}

class AImpl implements A{

}