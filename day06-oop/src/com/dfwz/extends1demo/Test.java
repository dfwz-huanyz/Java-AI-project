package com.dfwz.extends1demo;

public class Test {
    public static void main(String[] args) {
        Teacher t=new Teacher();
        t.setName("张三");
        t.setSex('男');
        t.setSkill("Java，前端，大数据");
        System.out.println(t.getName());
        System.out.println(t.getSex());
        System.out.println(t.getSkill());
    }
}
