package com.dfwz.innerclass3;

import javax.swing.*;

public class Test4 {
    public static void main(String[] args) {
        JFrame win=new JFrame("登录窗口");
        win.setSize(300,200);
        win.setLocationRelativeTo(null);
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel p=new JPanel();
        win.add(p);

        JButton b=new JButton("登录");
        p.add(b);

//        b.addActionListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                System.out.println("登录成功");
//            }
//        });

        b.addActionListener(e-> System.out.println("登录成功"));

        win.setVisible(true);
    }
}
