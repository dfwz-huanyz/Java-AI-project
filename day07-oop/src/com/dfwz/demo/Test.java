package com.dfwz.demo;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        JD[] jds= new JD[4];
        jds[0]=new TV("小米电视",true);
        jds[1]=new Chandelier("欧灯",false);
        jds[2]=new AirConditioning("美的空调",true);
        jds[3]=new WashingMachine("美的洗衣机",false);
        SmartHomeControl smartHomeControl=SmartHomeControl.getInstance();
        while(true){
            smartHomeControl.printAllStatus(jds);
            System.out.println("请选择要控制的设备：");
            Scanner sc=new Scanner(System.in);
            String command=sc.next();
            switch (command){
                case "1":
                    smartHomeControl.control(jds[0]);
                    break;
                case "2":
                    smartHomeControl.control(jds[1]);
                    break;
                case "3":
                    smartHomeControl.control(jds[2]);
                    break;
                case "4":
                    smartHomeControl.control(jds[3]);
                    break;
                case "exit":
                    System.out.println("退出App");
                    return;
                default:
                    System.out.println("输入有误");
            }
        }
    }
}
