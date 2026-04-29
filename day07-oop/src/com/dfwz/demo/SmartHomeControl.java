package com.dfwz.demo;

public class SmartHomeControl {
    private SmartHomeControl(){}
    private static final SmartHomeControl smartHomeControl=new SmartHomeControl();
    public static SmartHomeControl getInstance(){
        return smartHomeControl;
    }
    public void control(JD jd){
        jd.press();
        System.out.println(jd.getName()+"已"+(jd.isStatus()?"开启":"关闭"));
    }
    public void printAllStatus(JD[] jds){
        for(int i=0;i<jds.length;i++){
            System.out.println("NO."+(i+1)+"."+jds[i].getName()+"当前状态是："+(jds[i].isStatus()?"开启":"关闭"));
        }
    }
}
