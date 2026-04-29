package com.dfwz.thisdemo;

public class Member {
    String name;

    public Member(){}

    public Member(String name){
        this.name=name;
    }

    public void print(){
        System.out.println(this);
        System.out.println(this.name);
    }

    public void printHobby(String name){
        System.out.println(this.name+"喜欢"+name);
    }
}
