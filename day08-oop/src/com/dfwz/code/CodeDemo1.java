package com.dfwz.code;

import java.util.Arrays;

public class CodeDemo1 {
    public static String name;
    public static String[] cards=new String[54];
    static{
        System.out.println("------------静态代码块执行了-----------");
        name="巅峰王者";
        cards[0]="A";
        cards[1]="2";
        cards[2]="3";
    }
    public static void main(String[] args) {
        System.out.println("------------main方法执行了-----------");
        System.out.println(name);
        System.out.println(Arrays.toString(cards));
    }
}
