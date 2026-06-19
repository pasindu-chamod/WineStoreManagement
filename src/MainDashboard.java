import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainDashboard extends JFrame {
    
    String username;
    JPanel mainPanel, menuPanel;
    
    public MainDashboard(String user) {
        this.username = user;
        setTitle("Wine Store Management");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        
        // Main panel with dark background
        mainPanel = new JPanel();
        mainPanel.setBackground(new Color(15, 15, 20));
        mainPanel.setLayout(new BorderLayout());
        
        // Top header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(25, 25, 35));
        headerPanel.setPreferredSize(new Dimension(0, 100));
        headerPanel.setLayout(null);
        
        // Logo and title - MADE LARGER
        JLabel logo = new JLabel("WINE CELLAR MANAGEMENT");
        logo.setFont(new Font("Arial Black", Font.BOLD, 36));
        logo.setForeground(new Color(212, 175, 55));
        logo.setBounds(50, 25, 700, 45);
        headerPanel.add(logo);
        
        // User info - LARGER
        JLabel userLabel = new JLabel("Logged in as: " + username);
        userLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        userLabel.setForeground(new Color(180, 180, 180));
        userLabel.setBounds(50, 70, 350, 25);
        headerPanel.add(userLabel);
        
        // Digital clock - LARGER
        JLabel timeLabel = new JLabel();
        timeLabel.setFont(new Font("Arial", Font.BOLD, 28));
        timeLabel.setForeground(new Color(212, 175, 55));
        timeLabel.setBounds(1050, 35, 250, 40);
        Timer timer = new Timer(1000, e -> {
            timeLabel.setText(new java.text.SimpleDateFormat("HH:mm:ss").format(new java.util.Date()));
        });
        timer.start();
        headerPanel.add(timeLabel);
        
        // Menu Grid
        menuPanel = new JPanel();
        menuPanel.setBackground(new Color(15, 15, 20));
        menuPanel.setLayout(new GridLayout(2, 3, 30, 30));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        
        // Menu Cards without icons
        menuPanel.add(createMenuCard("WINE INVENTORY", "Manage Wine Stock", new Color(139, 8, 35)));
        menuPanel.add(createMenuCard("CUSTOMERS", "Customer Database", new Color(46, 125, 50)));
        menuPanel.add(createMenuCard("SALES", "Process Sales", new Color(255, 152, 0)));
        menuPanel.add(createMenuCard("ANALYTICS", "View Reports", new Color(33, 150, 243)));
        menuPanel.add(createMenuCard("STOCK ALERT", "Low Stock Items", new Color(244, 67, 54)));
        menuPanel.add(createMenuCard("LOGOUT", "Exit System", new Color(96, 125, 139)));
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(menuPanel, BorderLayout.CENTER);
        
        add(mainPanel);
    }
    
    private JPanel createMenuCard(String title, String desc, Color color) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Dark card background
                g2.setColor(new Color(25, 25, 35));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                
                // Neon border effect
                g2.setColor(color);
                g2.setStroke(new BasicStroke(2));
                g2.drawRoundRect(1, 1, getWidth()-2, getHeight()-2, 20, 20);
            }
        };
        card.setLayout(null);
        card.setOpaque(false);
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        // Title - FIXED COLOR FOR BETTER VISIBILITY
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE); // White for better visibility
        titleLabel.setBounds(0, 50, 380, 40);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(titleLabel);
        
        // Description - BETTER CONTRAST
        JLabel descLabel = new JLabel(desc);
        descLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        descLabel.setForeground(new Color(200, 200, 200));
        descLabel.setBounds(0, 95, 380, 25);
        descLabel.setHorizontalAlignment(SwingConstants.CENTER);
        card.add(descLabel);
        
        // Click actions with hover effect
        card.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                handleMenuClick(title);
            }
            public void mouseEntered(MouseEvent e) {
                card.setBorder(BorderFactory.createLineBorder(color, 3));
                titleLabel.setForeground(color); // Change to card color on hover
            }
            public void mouseExited(MouseEvent e) {
                card.setBorder(null);
                titleLabel.setForeground(Color.WHITE); // Back to white
            }
        });
        
        return card;
    }
    
    private void handleMenuClick(String menu) {
        switch(menu) {
            case "WINE INVENTORY":
                new WineManagement().setVisible(true);
                break;
            case "CUSTOMERS":
                new CustomerManagement().setVisible(true);
                break;
            case "SALES":
                new SalesPoint().setVisible(true);
                break;
            case "ANALYTICS":
                JOptionPane.showMessageDialog(this, "Analytics Dashboard Coming Soon!");
                break;
            case "STOCK ALERT":
                new Inventory().setVisible(true);
                break;
            case "LOGOUT":
                int confirm = JOptionPane.showConfirmDialog(this, "Confirm logout?");
                if(confirm == JOptionPane.YES_OPTION) {
                    this.dispose();
                    new Login().setVisible(true);
                }
                break;
        }
    }
}