package com.dfwz.polymorphism3;

public class Test {
    public static void main(String[] args) {
        Animal a1=new Wolf();
        a1.run();
        // a1.eatSheep(); // 报错
        Wolf w1=(Wolf)a1;
        w1.eatSheep();

        Wolf w=new Wolf();
        go(w);

        Dolphin d=new Dolphin();
        go(d);
    }

    public static void go(Animal a){
        System.out.println("开始---------------------");
        a.run();
        if(a instanceof Wolf){
            Wolf w=(Wolf) a;
            w.eatSheep();
        }else if(a instanceof Dolphin){
            Dolphin d=(Dolphin) a;
            d.shrinkHead();
        }
    }
}
