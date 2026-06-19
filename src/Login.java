import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {
    
    JTextField t1;
    JPasswordField t2;
    JButton loginBtn;
    
    public Login() {
        setTitle("Wine Store - Staff Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(15, 15, 20));
        setLayout(null);
        
        // Top decorative panel
        JPanel topPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(139, 8, 35),  // Wine red
                    getWidth(), 0, new Color(25, 25, 35)
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        topPanel.setBounds(0, 0, 600, 150);
        topPanel.setLayout(null);
        
        // Title - MADE LARGER
        JLabel title = new JLabel("WINE CELLAR");
        title.setFont(new Font("Arial", Font.BOLD, 48));
        title.setForeground(new Color(212, 175, 55)); // Gold
        title.setBounds(150, 50, 350, 50);
        topPanel.add(title);
        
        add(topPanel);
        
        // Login form section - LARGER
        JLabel loginTitle = new JLabel("STAFF LOGIN");
        loginTitle.setFont(new Font("Arial", Font.BOLD, 24));
        loginTitle.setForeground(new Color(212, 175, 55));
        loginTitle.setBounds(220, 170, 200, 35);
        add(loginTitle);
        
        // Username field - LARGER LABEL
        JLabel userLabel = new JLabel("USERNAME:");
        userLabel.setBounds(120, 220, 120, 30);
        userLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        userLabel.setForeground(Color.WHITE);
        add(userLabel);
        
        t1 = new JTextField();
        t1.setBounds(240, 220, 220, 35);
        t1.setFont(new Font("Arial", Font.PLAIN, 14));
        t1.setBackground(new Color(30, 30, 40));
        t1.setForeground(Color.WHITE);
        t1.setCaretColor(Color.WHITE);
        t1.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(212, 175, 55, 100)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        add(t1);
        
        // Password field - LARGER LABEL
        JLabel passLabel = new JLabel("PASSWORD:");
        passLabel.setBounds(120, 275, 120, 30);
        passLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        passLabel.setForeground(Color.WHITE);
        add(passLabel);
        
        t2 = new JPasswordField();
        t2.setBounds(240, 275, 220, 35);
        t2.setFont(new Font("Arial", Font.PLAIN, 14));
        t2.setBackground(new Color(30, 30, 40));
        t2.setForeground(Color.WHITE);
        t2.setCaretColor(Color.WHITE);
        t2.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(212, 175, 55, 100)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        add(t2);
        
        // Login button with glow effect
        loginBtn = new JButton("ENTER") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Background
                if(getModel().isRollover()) {
                    g2.setColor(new Color(212, 175, 55));
                } else {
                    g2.setColor(new Color(139, 8, 35));
                }
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                
                // Text
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Arial", Font.BOLD, 18));
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent()) / 2 - 2;
                g2.drawString(getText(), x, y);
            }
        };
        loginBtn.setBounds(200, 340, 200, 45);
        loginBtn.setBorderPainted(false);
        loginBtn.setContentAreaFilled(false);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginBtn.addActionListener(this);
        add(loginBtn);
        
        // Decorative bottom text
        JLabel bottomText = new JLabel("Premium Wine Collection Since 1985");
        bottomText.setFont(new Font("Arial", Font.ITALIC, 14));
        bottomText.setForeground(new Color(150, 150, 150));
        bottomText.setBounds(170, 420, 280, 20);
        add(bottomText);
        
        setSize(600, 480);
        setLocationRelativeTo(null);
    }
    
    public void actionPerformed(ActionEvent e) {
        String username = t1.getText();
        String password = new String(t2.getPassword());
        
        if(username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter credentials!");
            return;
        }
        
        // For testing without database
        if(username.equals("admin") && password.equals("admin123")) {
            JOptionPane.showMessageDialog(this, "Welcome Admin!");
            this.dispose();
            new MainDashboard("Admin").setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Login!");
            t2.setText("");
        }
    }
    
    // MAIN METHOD
    public static void main(String[] args) {
        new Login().setVisible(true);
    }
}