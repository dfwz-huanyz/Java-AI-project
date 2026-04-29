package com.dfwz.lambda;

public class LambdaDemo1 {
    public static void main(String[] args) {
        Animal a=new Animal(){
            @Override
            public void cry(){
                System.out.println("动物叫~~~~~~~~~");
            }
        };
        a.cry();

        System.out.println("================================");

//        Swim s=new Swim() {
//            @Override
//            public void swimming() {
//                System.out.println("学生游泳~~~~~~~~");
//            }
//        };

        // Lambda只能简化函数式接口的匿名内部类
        Swim s=()->{
            System.out.println("学生游泳~~~~~~~~");
        };
        s.swimming();
    }
}

abstract class Animal{
    public abstract void cry();
}

// 函数式接口：只有一个抽象方法的接口
@FunctionalInterface
interface Swim{
    void swimming();
}