package com.dfwz.demo;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        GoldCard goldCard=new GoldCard("苏DH77AH","褚国庆","18854665988",5000);
        goldCard.deposit(100);
        pay(goldCard);

        SilverCard silverCard=new SilverCard("苏AD85664","周爱人","15380056478",2000);
        pay(silverCard);
    }

    public static void pay(Card card){
        System.out.println("请输入消费金额：");
        Scanner sc=new Scanner(System.in);
        double money=sc.nextDouble();
        card.consume(money);
    }
}
