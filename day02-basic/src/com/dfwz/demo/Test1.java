//计算器
package com.dfwz.demo;
import java.util.Scanner;
public class Test1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("请输入第一个数字：");
        double num1=sc.nextDouble();
        System.out.println("请输入第二个数字：");
        double num2=sc.nextDouble();
        System.out.println("请输入运算符：");
        String op=sc.next();

        double result=calculate(num1,num2,op);
        System.out.println("计算结果为："+result);
    }
    public static double calculate(double num1,double num2,String op){
        double result=0;
        switch (op){
            case "+":
                result=num1+num2;
                break;
            case "-":
                result=num1-num2;
                break;
            case "*":
                result=num1*num2;
                break;
            case "/":
                result=num1/num2;
                break;
            default:
                System.out.println("输入的运算符有误！");
        }
        return result;
    }
}
