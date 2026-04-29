package com.dfwz.array;

import java.util.Scanner;

//输入八名学生成绩，输出最大值、最小值、平均值
public class ArrayDemo2 {
    public static void main(String[] args) {
        double[] score=new double[8];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<score.length;i++){
            score[i]=sc.nextDouble();
        }
        double min=score[0],max=score[0],sum=0;
        for(double s:score){
            if(s<min){
                min=s;
            }
            else if(s>max){
                max=s;
            }
            sum+=s;
        }
        System.out.println("最小值："+min);
        System.out.println("最大值："+max);
        System.out.println("平均值："+sum/score.length);
    }
}
