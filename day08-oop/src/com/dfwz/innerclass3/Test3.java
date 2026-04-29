package com.dfwz.innerclass3;

public class Test3 {
    public static void main(String[] args) {
        Swim2 s=new Swim2() {
            @Override
            public void swimming() {
                System.out.println("学生🏊‍");
            }
        };
        start(s);
        start(new Swim2() {
            @Override
            public void swimming() {
                System.out.println("老师🏊‍");
            }
        });
    }
    public static void start(Swim2 s){
        System.out.println("开始");
        s.swimming();
        System.out.println("结束");
    }
}

interface Swim2{
    void swimming();
}