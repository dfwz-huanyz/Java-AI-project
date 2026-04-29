package com.dfwz.method1reference;

import java.util.Arrays;

public class Demo3 {
    public static void main(String[] args) {
        String[] s=new String[]{"Mike","Tom","Jerry","Bobi","Mary","USAO","Lime","void","ant","曹操"};

//        Arrays.sort(s,new Comparator<String>(){
//            @Override
//            public int compare(String o1,String o2){
//                return o1.compareToIgnoreCase(o2);
//            }
//        });

        // 特定类型方法引用
        Arrays.sort(s,String::compareToIgnoreCase);

        System.out.println(Arrays.toString(s));
    }
}
