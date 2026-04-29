package com.dfwz.finaldemo;

public class FinalDemo1 {
    public static final int MAXN=100; // 常量

    private final String name="神马";
    public static void main(String[] args) {
        final double score=59.0;
//        score=60.0;

        buy(0.9);

        FinalDemo1 f=new FinalDemo1();
        System.out.println(f.name);
//        f.name="马夫马";

        final int[] arr={10,20,30,40};
//        arr=new int[]{20,30,40,50};
        arr[2]=100;
    }

    public static void buy(final double z){
//        z=0.1;
        System.out.println(z);
    }
}

final class A{}

//class B extends A{}

class C{
    public final void show(){
        System.out.println("show111");
    }
}

class D extends C{
//    @Override
//    public void show(){
//        System.out.println("show222");
//    }
}