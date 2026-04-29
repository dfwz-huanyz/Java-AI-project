package com.dfwz.innerclass1;

public class Outer {
    public static String schoolName="南京邮电大学";
    public static void test(){
        System.out.println("test");
    }
    private int age;
    public void run(){
        System.out.println("run");
    }

    // 成员内部类
    public class Inner{
        private String name;

        public Inner() {
        }

        public Inner(String name) {
            this.name = name;
        }

        public void show(){
            System.out.println(schoolName);
            test();
            System.out.println(age);
            run();
            System.out.println(this);
            System.out.println(Outer.this);
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}
