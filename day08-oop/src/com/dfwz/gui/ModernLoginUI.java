package com.dfwz.gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * 美观的登录界面 - 使用Swing开发
 * 包含现代化设计：圆角、渐变背景、阴影效果、平滑字体等
 */
public class ModernLoginUI {

    private JFrame frame;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton clearButton;

    public static void main(String[] args) {
        // 设置系统LookAndFeel为现代风格
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 在事件调度线程中启动UI
        SwingUtilities.invokeLater(() -> {
            new ModernLoginUI().createAndShowGUI();
        });
    }

    private void createAndShowGUI() {
        frame = new JFrame("现代登录界面");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(450, 550);
        frame.setLocationRelativeTo(null); // 居中显示
        frame.setUndecorated(true); // 去除默认标题栏，自定义标题栏
        frame.setBackground(new Color(0, 0, 0, 0)); // 透明背景

        // 创建主面板
        JPanel mainPanel = createMainPanel();
        frame.setContentPane(mainPanel);

        // 使窗口可拖动
        makeFrameDraggable(mainPanel);

        frame.setVisible(true);
    }

    private JPanel createMainPanel() {
        // 使用圆角边框面板
        RoundedPanel mainPanel = new RoundedPanel(30);
        mainPanel.setBackground(new Color(255, 255, 255));
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        // 添加阴影效果
        mainPanel.setBorder(BorderFactory.createCompoundBorder(
                new ShadowBorder(),
                new EmptyBorder(20, 20, 20, 20)
        ));

        // 创建顶部标题栏（自定义关闭按钮）
        JPanel titleBar = createTitleBar();
        mainPanel.add(titleBar, BorderLayout.NORTH);

        // 创建中心内容面板
        JPanel centerPanel = createCenterPanel();
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        return mainPanel;
    }

    private JPanel createTitleBar() {
        JPanel titleBar = new JPanel(new BorderLayout());
        titleBar.setOpaque(false);
        titleBar.setPreferredSize(new Dimension(0, 40));

        // 标题标签
        JLabel titleLabel = new JLabel("欢迎回来");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 24));
        titleLabel.setForeground(new Color(80, 80, 80));
        titleLabel.setBorder(new EmptyBorder(10, 15, 10, 0));
        titleBar.add(titleLabel, BorderLayout.WEST);

        // 关闭按钮
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        buttonPanel.setOpaque(false);

        JButton closeButton = createCloseButton();
        buttonPanel.add(closeButton);
        titleBar.add(buttonPanel, BorderLayout.EAST);

        return titleBar;
    }

    private JButton createCloseButton() {
        JButton closeButton = new JButton("×");
        closeButton.setFont(new Font("Arial", Font.PLAIN, 20));
        closeButton.setForeground(new Color(150, 150, 150));
        closeButton.setContentAreaFilled(false);
        closeButton.setBorderPainted(false);
        closeButton.setFocusPainted(false);
        closeButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeButton.setPreferredSize(new Dimension(40, 40));

        closeButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                closeButton.setForeground(Color.RED);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                closeButton.setForeground(new Color(150, 150, 150));
            }
        });

        closeButton.addActionListener(e -> System.exit(0));
        return closeButton;
    }

    private JPanel createCenterPanel() {
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 20, 10, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 头像/图标区域
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 30, 0);
        JLabel avatarLabel = createAvatarLabel();
        centerPanel.add(avatarLabel, gbc);

        // 用户名标签
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.insets = new Insets(5, 20, 5, 20);
        JLabel userLabel = new JLabel("用户名");
        userLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        userLabel.setForeground(new Color(100, 100, 100));
        centerPanel.add(userLabel, gbc);

        // 用户名输入框
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 20, 15, 20);
        usernameField = createStyledTextField();
        centerPanel.add(usernameField, gbc);

        // 密码标签
        gbc.gridy = 3;
        gbc.insets = new Insets(5, 20, 5, 20);
        JLabel passLabel = new JLabel("密码");
        passLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        passLabel.setForeground(new Color(100, 100, 100));
        centerPanel.add(passLabel, gbc);

        // 密码输入框
        gbc.gridy = 4;
        gbc.insets = new Insets(0, 20, 25, 20);
        passwordField = createStyledPasswordField();
        centerPanel.add(passwordField, gbc);

        // 按钮面板
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(10, 20, 10, 20);
        JPanel buttonPanel = createButtonPanel();
        centerPanel.add(buttonPanel, gbc);

        // 注册提示
        gbc.gridy = 6;
        gbc.insets = new Insets(15, 20, 10, 20);
        JLabel registerLabel = createRegisterLabel();
        centerPanel.add(registerLabel, gbc);

        return centerPanel;
    }

    private JLabel createAvatarLabel() {
        JLabel avatarLabel = new JLabel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // 绘制圆形背景
                g2.setColor(new Color(100, 149, 237));
                g2.fillOval(0, 0, 80, 80);
                
                // 绘制用户图标
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 45));
                FontMetrics fm = g2.getFontMetrics();
                String icon = "👤";
                int x = (80 - fm.stringWidth(icon)) / 2;
                int y = (80 - fm.getHeight()) / 2 + fm.getAscent();
                g2.drawString(icon, x, y);
                
                g2.dispose();
            }
        };
        avatarLabel.setPreferredSize(new Dimension(80, 80));
        return avatarLabel;
    }

    private JTextField createStyledTextField() {
        JTextField field = new JTextField(15);
        field.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 220), 1, true),
                new EmptyBorder(10, 12, 10, 12)
        ));
        field.setBackground(new Color(250, 250, 250));
        field.setForeground(new Color(60, 60, 60));
        field.setCaretColor(new Color(100, 149, 237));
        
        // 添加焦点效果
        field.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                field.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(100, 149, 237), 2, true),
                        new EmptyBorder(9, 11, 9, 11)
                ));
                field.setBackground(Color.WHITE);
            }
            
            public void focusLost(java.awt.event.FocusEvent evt) {
                field.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(220, 220, 220), 1, true),
                        new EmptyBorder(10, 12, 10, 12)
                ));
                field.setBackground(new Color(250, 250, 250));
            }
        });
        
        return field;
    }

    private JPasswordField createStyledPasswordField() {
        JPasswordField field = new JPasswordField(15);
        field.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 220), 1, true),
                new EmptyBorder(10, 12, 10, 12)
        ));
        field.setBackground(new Color(250, 250, 250));
        field.setForeground(new Color(60, 60, 60));
        field.setCaretColor(new Color(100, 149, 237));
        field.setEchoChar('●');
        
        // 添加焦点效果
        field.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                field.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(100, 149, 237), 2, true),
                        new EmptyBorder(9, 11, 9, 11)
                ));
                field.setBackground(Color.WHITE);
            }
            
            public void focusLost(java.awt.event.FocusEvent evt) {
                field.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(220, 220, 220), 1, true),
                        new EmptyBorder(10, 12, 10, 12)
                ));
                field.setBackground(new Color(250, 250, 250));
            }
        });
        
        return field;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 15, 0));
        panel.setOpaque(false);

        // 登录按钮
        loginButton = new GradientButton("登录", new Color(100, 149, 237), new Color(70, 130, 200));
        loginButton.setFont(new Font("微软雅黑", Font.BOLD, 14));
        loginButton.setForeground(Color.WHITE);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.addActionListener(new LoginActionListener());

        // 重置按钮
        clearButton = new JButton("重置");
        clearButton.setFont(new Font("微软雅黑", Font.BOLD, 14));
        clearButton.setForeground(new Color(100, 100, 100));
        clearButton.setBackground(new Color(245, 245, 245));
        clearButton.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 220), 1, true),
                new EmptyBorder(10, 0, 10, 0)
        ));
        clearButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        clearButton.setFocusPainted(false);
        clearButton.addActionListener(e -> {
            usernameField.setText("");
            passwordField.setText("");
            usernameField.requestFocus();
        });

        // 重置按钮悬停效果
        clearButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                clearButton.setBackground(new Color(235, 235, 235));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                clearButton.setBackground(new Color(245, 245, 245));
            }
        });

        panel.add(loginButton);
        panel.add(clearButton);
        
        return panel;
    }

    private JLabel createRegisterLabel() {
        JLabel label = new JLabel("还没有账号？ 立即注册", JLabel.CENTER);
        label.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        label.setForeground(new Color(100, 149, 237));
        label.setCursor(new Cursor(Cursor.HAND_CURSOR));
        label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                JOptionPane.showMessageDialog(frame, 
                    "注册功能演示\n\n这是一个演示消息，实际应用中可跳转到注册界面。", 
                    "提示", 
                    JOptionPane.INFORMATION_MESSAGE);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                label.setForeground(new Color(70, 130, 200));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                label.setForeground(new Color(100, 149, 237));
            }
        });
        return label;
    }

    private void makeFrameDraggable(JPanel component) {
        final Point[] mouseOffset = {null};
        component.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent e) {
                mouseOffset[0] = e.getPoint();
            }
        });
        component.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent e) {
                if (mouseOffset[0] != null) {
                    Point newLocation = frame.getLocation();
                    newLocation.translate(e.getX() - mouseOffset[0].x, e.getY() - mouseOffset[0].y);
                    frame.setLocation(newLocation);
                }
            }
        });
    }

    // 登录验证监听器
    private class LoginActionListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(frame, 
                    "用户名和密码不能为空！", 
                    "登录失败", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            // 简单的验证逻辑（实际应用中应该连接数据库）
            if ("admin".equals(username) && "123456".equals(password)) {
                JOptionPane.showMessageDialog(frame, 
                    "登录成功！欢迎 " + username, 
                    "登录成功", 
                    JOptionPane.INFORMATION_MESSAGE);
                // 这里可以跳转到主界面
            } else {
                JOptionPane.showMessageDialog(frame, 
                    "用户名或密码错误！\n演示账号：admin / 123456", 
                    "登录失败", 
                    JOptionPane.ERROR_MESSAGE);
                passwordField.setText("");
                passwordField.requestFocus();
            }
        }
    }

    // 自定义圆角面板
    class RoundedPanel extends JPanel {
        private int cornerRadius;

        public RoundedPanel(int radius) {
            super();
            this.cornerRadius = radius;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(getBackground());
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // 阴影边框效果
    class ShadowBorder extends javax.swing.border.AbstractBorder {
        private static final int SHADOW_SIZE = 8;
        private static final int OFFSET = 3;

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            Color shadowColor = new Color(0, 0, 0, 50);
            for (int i = 1; i <= SHADOW_SIZE; i++) {
                int alpha = 30 - (i * 3);
                if (alpha < 0) alpha = 0;
                g2.setColor(new Color(0, 0, 0, alpha));
                g2.drawRoundRect(x + i, y + i, width - (i * 2) - 1, height - (i * 2) - 1, 30, 30);
            }
            
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(OFFSET, OFFSET, SHADOW_SIZE + OFFSET, SHADOW_SIZE + OFFSET);
        }
    }

    // 渐变按钮
    class GradientButton extends JButton {
        private Color color1;
        private Color color2;

        public GradientButton(String text, Color c1, Color c2) {
            super(text);
            this.color1 = c1;
            this.color2 = c2;
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            int w = getWidth();
            int h = getHeight();
            
            // 渐变背景
            GradientPaint gp = new GradientPaint(0, 0, color1, w, h, color2);
            g2.setPaint(gp);
            g2.fillRoundRect(0, 0, w, h, 8, 8);
            
            // 绘制文字
            g2.setColor(getForeground());
            FontMetrics fm = g2.getFontMetrics();
            int x = (w - fm.stringWidth(getText())) / 2;
            int y = (h + fm.getAscent() - fm.getDescent()) / 2;
            g2.drawString(getText(), x, y);
            
            g2.dispose();
        }
    }
}