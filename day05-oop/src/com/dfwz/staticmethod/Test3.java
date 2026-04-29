package com.dfwz.staticmethod;
//登录界面
public class Test3 {
    public static void main(String[] args) {
        String code=VerifyCodeUtil.getCode(6);
        System.out.println(code);
    }
}
