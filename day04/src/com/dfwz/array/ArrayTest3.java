package com.dfwz.array;

public class ArrayTest3 {
    public static void main(String[] args) {
        start(4);
    }
    public static void start(int n){
        int[][] a=new int[n][n];
        int count=1;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                a[i][j]=count++;
            }
        }
        printarr(a);
        System.out.println("-----------------------------------");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                int p=(int)(Math.random()*n);
                int q=(int)(Math.random()*n);
                int temp=a[i][j];
                a[i][j]=a[p][q];
                a[p][q]=temp;
            }
        }
        printarr(a);
    }

    public static void printarr(int[][] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+"\t");
            }
            System.out.println();
        }
    }
}
