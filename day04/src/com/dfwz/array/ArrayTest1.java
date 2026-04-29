package com.dfwz.array;
import java.util.Scanner;

public class ArrayTest1 {
    public static void main(String[] args){
        int[] a=new int[5];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<a.length;i++){
            a[i]=sc.nextInt();
        }
        for(int num:a){
            System.out.print(num+" ");
        }
    }
}
