package com.dfwz.arrayList;

import java.util.ArrayList;

public class ArrayListDemo1 {
    public static void main(String[] args) {
        ArrayList<String> al=new ArrayList<>();
        al.add("java");
        al.add("java2");
        al.add("java3");
        al.add("njupt");
        al.add(1,"java1");
        System.out.println(al);

        System.out.println("=============================");

        for(int i=0;i<al.size();i++){
            String s=al.get(i);
            System.out.println(s);
        }

        System.out.println("=============================");

        System.out.println(al.remove(3));
        System.out.println(al);
        System.out.println(al.remove("njupt"));
        System.out.println(al);

        System.out.println("=============================");

        System.out.println(al.set(1,"njupt"));
        System.out.println(al);
    }
}
