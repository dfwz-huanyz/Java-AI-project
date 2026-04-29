//猜数字
package com.dfwz.demo;
import java.util.Random;
import java.util.Scanner;
public class Test2 {
    public static void main(String[] args) {
        Random r = new Random();
        int answer = r.nextInt(100) + 1;

        while(true){
            Scanner sc = new Scanner(System.in);
            System.out.println("请输入数字：");
            int num = sc.nextInt();
            if(num<answer){
                System.out.println("数字小了");
            }
            else if(num>answer){
                System.out.println("数字大了");
            }
            else{
                System.out.println("恭喜你猜对了");
                break;
            }
        }
    }
}
