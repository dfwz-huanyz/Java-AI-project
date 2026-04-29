package com.dfwz.demo;

import java.util.Random;
import java.util.Scanner;
//随机生成指定长度的验证码
public class Test3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(getCode(n));
    }

    public static String getCode(int n){
        String code="";
        for(int i=1;i<=n;i++){
            Random r=new Random();
            int type=r.nextInt(3);
            switch(type){
                case 0:
                    code+=(char)(r.nextInt(10)+48);
                    break;
                case 1:
                    code+=(char)(r.nextInt(26)+65);
                    break;
                case 2:
                    code+=(char)(r.nextInt(26)+97);
            }
        }
        return code;
    }
}
