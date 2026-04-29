package com.dfwz.homework4;

public class PhoneTest{
    public static void main(String[] args) {
        Phone p1=new Phone();
        p1.setBrand("小米");
        p1.setColor("黑色");
        p1.setPrice(3999);
        p1.call();
        p1.sendMessage();

        Phone p2=new Phone("华为",4999,"白色");
        p2.call();
        p2.sendMessage();
    }
}
