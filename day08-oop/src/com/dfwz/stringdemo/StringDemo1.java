package com.dfwz.stringdemo;

import java.util.Scanner;

public class StringDemo1 {
    public static void main(String[] args) {
        String s1="hello";
        System.out.println(s1);
        System.out.println(s1.length());
        System.out.println(s1.charAt(0));

        String s2=new String();
        System.out.println(s2);

        String s3=new String("hello");
        System.out.println(s3);

        char[] chars={'h','e','l','l','o'};
        String s4=new String(chars);
        System.out.println(s4);

        byte[] bytes={104,101,108,108,111};
        String s5=new String(bytes);
        System.out.println(s5);

        System.out.println("===================================================");

        // ""给出的字符串对象放在常量池
        String t1="abc";
        String t2="abc";
        System.out.println(t1==t2);

        // new String()创建的字符串对象放在堆内存
        String t3=new String("abc");
        String t4=new String("abc");
        System.out.println(t3==t4);

        System.out.println("===================================================");

        // 登录验证
        String okUserName="admin";

        System.out.println("请输入用户名：");
        Scanner sc=new Scanner(System.in);
        String UserName=sc.next();
        if(okUserName.equals(UserName)){
            System.out.println("登录成功！");
        }
        else{
            System.out.println("登录失败！");
        }
        System.out.println("===================================================");

        System.out.println("请输入手机号：");
        String phone=sc.next();
        String newPhone=phone.substring(0,3)+"****"+phone.substring(7);
        System.out.println(newPhone);
    }
}
