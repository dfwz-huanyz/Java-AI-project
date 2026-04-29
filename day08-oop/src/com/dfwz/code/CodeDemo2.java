package com.dfwz.code;

public class CodeDemo2 {
    public String name;
    public String[] direction=new String[4];
    {
        System.out.println("------------示例代码块执行了-----------");
        name="巅峰王者";
        direction[0]="N";
        direction[1]="E";
        direction[2]="S";
        direction[3]="W";
    }
    public static void main(String[] args) {
        System.out.println("------------main方法执行了-----------");
        new CodeDemo2();
        new CodeDemo2();
        new CodeDemo2();
    }
}
