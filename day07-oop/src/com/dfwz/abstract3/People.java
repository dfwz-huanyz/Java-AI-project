package com.dfwz.abstract3;

public abstract class People {
    // 模板方法设计模式
    public final void write(){
        System.out.println("Para 1");
        writeMain();
        System.out.println("Para 3");
    }

    public abstract void writeMain();
}
