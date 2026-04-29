package com.dfwz.gui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JFrameDemo3 {
    public static void main(String[] args) {
        JFrame jf=new JFrame("登录窗口"); // 创建窗口

        jf.setSize(300,200); // 设置窗口大小
        jf.setLocationRelativeTo(null); // 设置窗口居中
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 设置关闭模式：退出程序

        JPanel jp=new JPanel(); // 创建面板
        jf.add(jp); // 将面板添加到窗口

        JButton jb=new JButton("登录"); // 创建按钮
        jp.add(jb); // 将按钮添加到面板

        jb.addActionListener(new MyActionListener(jf));

        jf.setVisible(true); // 显示窗口
    }
}

class MyActionListener implements ActionListener {
    private JFrame jf;
    public MyActionListener(JFrame jf){
        this.jf = jf;
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(jf, "登录成功");
    }
}