package com.dfwz.structC;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Student[] s=new Student[50];
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            s[i]=new Student();
            s[i].setId(sc.nextInt());
            sc.nextLine();
            s[i].setName(sc.nextLine());
            s[i].setCourse1(sc.nextInt());
            sc.nextLine();
            s[i].setCourse2(sc.nextInt());
            sc.nextLine();
            s[i].setCourse3(sc.nextInt());
            sc.nextLine();
            s[i].average();
        }
        bubble(s,n);
        for(int i=0;i<n;i++){
            System.out.println(s[i].getId()+","+s[i].getName()+","+s[i].getAverage());
        }
    }

    public static void bubble(Student[] s,int n){
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if(s[i].getAverage()<s[i+1].getAverage()){
                    Student temp=new Student();
                    temp=s[i];
                    s[i]=s[i+1];
                    s[i+1]=temp;
                }
            }
        }
    }
}

class Student{
    private int id;
    private String name;
    private int course1;
    private int course2;
    private int course3;
    private double average;

    public Student() {}

    public Student(int id, String name, int course1, int course2, int course3, double average) {
        this.id = id;
        this.name = name;
        this.course1 = course1;
        this.course2 = course2;
        this.course3 = course3;
        this.average = average;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCourse1() {
        return course1;
    }

    public void setCourse1(int course1) {
        this.course1 = course1;
    }

    public int getCourse2() {
        return course2;
    }

    public void setCourse2(int course2) {
        this.course2 = course2;
    }

    public int getCourse3() {
        return course3;
    }

    public void setCourse3(int course3) {
        this.course3 = course3;
    }

    public double getAverage() {
        return average;
    }

    public void setAverage(double average) {
        this.average = average;
    }

    public void average(){
        average=(course1+course2+course3)/3.0;
    }
}