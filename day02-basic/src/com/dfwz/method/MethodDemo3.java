package com.dfwz.method;

public class MethodDemo3 {
    public static void main(String[] args) {
        divide(10,0);
    }

    // 提前结束方法
    public static void divide(int a,int b){
        if(b==0){
            System.out.println("除数不能为0");
            return;
        }
        System.out.println(a/b);
    }
}
