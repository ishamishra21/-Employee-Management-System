package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Splash extends JFrame implements ActionListener {

    Splash() {

        setTitle("Employee Management System");
        setLayout(null);

        // Gradient Background Panel
        JPanel panel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color c1 = new Color(10, 25, 49);
                Color c2 = new Color(0, 102, 153);
                GradientPaint gp = new GradientPaint(0, 0, c1, 0, getHeight(), c2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        panel.setBounds(0, 0, 1200, 700);
        panel.setLayout(null);
        add(panel);

        // Center Heading
        JLabel heading = new JLabel("Employee Management System");
        heading.setBounds(0, 40, 1200, 50); // full width
        heading.setHorizontalAlignment(JLabel.CENTER); // CENTER ALIGN
        heading.setFont(new Font("Segoe UI", Font.BOLD, 38));
        heading.setForeground(Color.WHITE);
        panel.add(heading);

        // Tagline
        JLabel tagline = new JLabel("Smart Workforce. Smart Business.");
        tagline.setBounds(0, 90, 1200, 30);
        tagline.setHorizontalAlignment(JLabel.CENTER);
        tagline.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        tagline.setForeground(Color.LIGHT_GRAY);
        panel.add(tagline);

        // Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Icons/logo.jpg"));
        Image i2 = i1.getImage().getScaledInstance(850, 380, Image.SCALE_SMOOTH);
        JLabel image = new JLabel(new ImageIcon(i2));
        image.setBounds(175, 140, 850, 380); // center approx
        panel.add(image);

        // Button
        JButton btn = new JButton("Get Stated");
        btn.setBounds(450, 560, 300, 50);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBackground(new Color(255, 140, 0));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder());
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover Effect
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(new Color(255, 165, 0));
            }

            public void mouseExited(MouseEvent e) {
                btn.setBackground(new Color(255, 140, 0));
            }
        });

        btn.addActionListener(this);
        panel.add(btn);

        // Frame Settings
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
        new Login();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Splash());
    }
}