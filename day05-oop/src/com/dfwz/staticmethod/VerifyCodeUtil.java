package com.dfwz.staticmethod;

public final class VerifyCodeUtil {
    private VerifyCodeUtil(){}

    public static String getCode(int n){
        String code="";
        for(int i=0;i<n;i++){
            int type=(int)(Math.random()*3);
            switch (type){
                case 0:
                    int num0=(int)(Math.random()*10);
                    code+=num0;
                    break;
                case 1:
                    int num1=(int)(Math.random()*26);
                    char ch1=(char)(65+num1);
                    code+=ch1;
                    break;
                case 2:
                    int num2=(int)(Math.random()*26);
                    char ch2=(char)(97+num2);
                    code+=ch2;
                    break;
            }
        }
        return code;
    }
}
