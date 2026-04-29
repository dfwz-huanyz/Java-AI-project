package com.dfwz.array;

public class ArrayDemo1 {
    public static void main(String[] args) {
        randomCall();
    }

    public static void randomCall(){
        String[] names=new String[]{"易钢1","易钢2","易钢3","易钢4","易钢5","易钢6","易钢老婆","易钢儿子"};
        int n=(int)(Math.random()*names.length);
        String name=names[n];
        System.out.println(name);
    }
}
