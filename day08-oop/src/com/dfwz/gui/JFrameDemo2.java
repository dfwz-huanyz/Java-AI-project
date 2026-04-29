package com.dfwz.gui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class JFrameDemo2 {
    public static void main(String[] args) {
        JFrame jf=new JFrame("登录窗口"); // 创建窗口

        jf.setSize(300,200); // 设置窗口大小
        jf.setLocationRelativeTo(null); // 设置窗口居中
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // 设置关闭模式：退出程序

        JPanel jp=new JPanel(); // 创建面板
        jf.add(jp); // 将面板添加到窗口

        JButton jb=new JButton("登录"); // 创建按钮
        jp.add(jb); // 将按钮添加到面板

        // 给按钮添加点击事件
        jb.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(jf, "登录成功");
            }
        });

        // 给窗口添加按键监听
        jf.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                System.out.println("按下了按键");
                int keyCode = e.getKeyCode(); // 获取按键的编码
                if (keyCode == KeyEvent.VK_ENTER) {
                    System.out.println("点击了回车键");
                }
                else if (keyCode == KeyEvent.VK_ESCAPE) {
                    System.out.println("点击了ESC键");
                }
                else if (keyCode == KeyEvent.VK_SPACE) {
                    System.out.println("点击了空格键");
                }
                else {
                    System.out.println("点击了非特殊按键");
                }
            }
        });

        jf.setVisible(true); // 显示窗口

        jf.requestFocus(); // 获取焦点
    }
}
