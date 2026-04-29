package com.dfwz.constructor;

public class Student {
    String name;
    int age;
    char sex;

    //无参数构造器
    public Student(){}

    //有参数构造器
    public Student(String name,int age,char sex){
        this.name=name;
        this.age=age;
        this.sex=sex;
    }
}
