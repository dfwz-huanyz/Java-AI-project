package com.dfwz.homework1;

public class GirlFriendOperator {
    private GirlFriend g;

    public GirlFriendOperator() {
    }

    public GirlFriendOperator(GirlFriend g) {
        this.g = g;
    }

    public void printPersonalInformation(){
        System.out.println("我女朋友叫"+g.getName()+",身高"+g.getHeight()+"厘米,体重"+g.getWeight()+"斤");
    }
}
