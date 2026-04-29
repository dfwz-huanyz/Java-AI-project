package com.dfwz.method1reference;

import java.util.Arrays;

public class Demo1 {
    public static void main(String[] args) {
        test();
    }

    public static void test(){
        People[] people=new People[6];
        people[0]=new People("二狗",23,170.5);
        people[1]=new People("张三",20,173.8);
        people[2]=new People("李四",18,175.5);
        people[3]=new People("王五",36,168.5);
        people[4]=new People("老六",19,167.2);
        people[5]=new People("赵七",27,174.1);

//        Arrays.sort(people,(o1, o2)->o1.getAge()-o2.getAge());

//        Arrays.sort(people,(o1, o2)->People.compareByAge(o1, o2));

        // 静态方法引用
        Arrays.sort(people,People::compareByAge);

        for(People p:people){
            System.out.println(p);
        }
    }
}
