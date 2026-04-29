package com.dfwz.staticmethod;
//注册界面
public class Test2 {
    public static void main(String[] args) {
        String code=VerifyCodeUtil.getCode(4);
        System.out.println(code);
    }
}
