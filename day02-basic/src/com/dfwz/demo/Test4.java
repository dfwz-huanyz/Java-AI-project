package com.dfwz.demo;
//求101-200之间素数
public class Test4 {
    public static void main(String[] args) {
        int count=0;
        for(int i=101;i<=200;i++){
            if(pd(i)==1){
                count++;
                System.out.println(i);
            }
        }
        System.out.println("共有"+count+"个素数");
    }

    public static int pd(int n){
        int flag=0;
        for(int i=2;i<n;i++){
            flag=1;
            if(n%i==0){
                flag=0;
                break;
            }
        }
        return flag;
    }
}
