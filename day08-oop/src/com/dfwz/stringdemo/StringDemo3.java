package com.dfwz.stringdemo;

public class StringDemo3 {
    public static void main(String[] args) {
        System.out.println(getCode(4));
        System.out.println(getCode(6));
    }

    // 生成验证码
    public static String getCode(int n){
        String str="ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        String code="";
        for(int i=0;i<n;i++){
            int index=(int)(Math.random()*str.length());
            code+=str.charAt(index);
        }
        return code;
    }
}
