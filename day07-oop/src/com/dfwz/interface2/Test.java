package com.dfwz.interface2;

public class Test {
    public static void main(String[] args) {
        Driver d=new Teacher();
        Cook c=new Student();
        People p=new Student();
    }
}

interface Driver{}
interface Cook{}
class People{}
class Student extends People implements Driver,Cook{}
class Teacher extends People implements Driver{}