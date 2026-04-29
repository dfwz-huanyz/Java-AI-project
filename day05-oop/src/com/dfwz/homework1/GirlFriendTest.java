package com.dfwz.homework1;

public class GirlFriendTest {
    public static void main(String[] args) {
        GirlFriend g1=new GirlFriend();
        g1.setName("凤姐");
        g1.setHeight(155.0);
        g1.setWeight(130.0);

        GirlFriend g2=new GirlFriend("迪妮热巴",175.0,90.0);

        GirlFriendOperator go1=new GirlFriendOperator(g1);
        go1.printPersonalInformation();
        GirlFriendOperator go2=new GirlFriendOperator(g2);
        go2.printPersonalInformation();
    }
}