package com.dfwz.stringdemo;

import java.util.Scanner;

public class StringDemo2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1="hello";
        char[] c1=s1.toCharArray();
        System.out.println(c1);

        String s2="Dfwz";
        System.out.println(s2.equalsIgnoreCase(sc.next()));

        String s3="Last|Moment";
        System.out.println(s3.substring(0,4));
        System.out.println(s3.substring(5));

        String s4="Last|Moment";
        s4=s4.replace("Moment","Eternity");
        System.out.println(s4);
        System.out.println(s4.contains("Eternity"));
        System.out.println(s4.startsWith("Last"));
        System.out.println(s4.endsWith("Eternity"));
        System.out.println(s4.indexOf("Eternity"));

        String[] strings=s4.split("\\|");
        for(String s:strings){
            System.out.println(s);
        }
    }
}
