package com.dfwz.demo;

public class GoldCard extends Card{
    public GoldCard(String carId,String name,String phone,double money){
        super(carId,name,phone,money);
    }

    @Override
    public void consume(double money){
        System.out.println("您当前金卡消费；"+money);
        System.out.println("优惠后消费："+money*0.8);
        if(getMoney()<money*0.8){
            System.out.println("您的余额是："+getMoney()+"，当前余额不足");
            return;
        }
        setMoney(getMoney()-money*0.8);
        if(money*0.8>=200){
            printTicket();
        }
    }

    public void printTicket(){
        System.out.println("请打印洗车票");
    }
}
