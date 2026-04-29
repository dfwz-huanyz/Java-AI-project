package com.dfwz.gui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame implements ActionListener {
    public LoginFrame() {
        this.setTitle("登录窗口");
        this.setSize(300,200);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Init();
    }
    public void Init(){
        JPanel jp=new JPanel();
        this.add(jp);
        JButton jb=new JButton("登录");
        jp.add(jb);
        jb.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(this, "登录成功");
    }
}
