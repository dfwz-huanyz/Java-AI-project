package com.dfwz.method;

public class MethodDemo1 {
    public static void main(String[] args) {
        System.out.println(getSum(10,20));
        int sum=getSum(25,65);
        System.out.println(sum);
        System.out.println("-----------------------------------------------");

        printHelloWorld();
        System.out.println("-----------------------------------------------");

        System.out.println(getVerifyCode(4));
    }

    //有参数有返回值的方法
    public static int getSum(int a,int b){
        return a+b;
    }

    //无参数无返回值类型的方法
    public static void printHelloWorld(){
        System.out.println("hello world");
        System.out.println("hello world");
        System.out.println("hello world");
    }

    //生成一个指定位数的验证码返回
    public static String getVerifyCode(int n){
        String code="";
        for(int i=0;i<n;i++){
            int num=(int)(Math.random()*10);
            code+=num;
        }
        return code;
    }
}
