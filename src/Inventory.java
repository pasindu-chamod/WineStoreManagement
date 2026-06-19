import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.sql.*;

public class Inventory extends JFrame {
    
    JTable stockTable;
    DefaultTableModel model;
    JLabel totalWinesLabel, lowStockLabel, outOfStockLabel, totalValueLabel;
    
    public Inventory() {
        setTitle("Wine Inventory & Stock Alerts");
        getContentPane().setBackground(new Color(20, 20, 25));
        setLayout(null);
        
        // Header
        JLabel header = new JLabel("INVENTORY MANAGEMENT");
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setForeground(new Color(212, 175, 55));
        header.setBounds(300, 20, 400, 35);
        add(header);
        
        // Statistics Panel
        JPanel statsPanel = new JPanel();
        statsPanel.setBackground(new Color(30, 30, 40));
        statsPanel.setBounds(20, 70, 940, 100);
        statsPanel.setLayout(new GridLayout(1, 4, 20, 0));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Stat Cards
        totalWinesLabel = createStatCard("Total Wines", "0", new Color(52, 152, 219));
        lowStockLabel = createStatCard("Low Stock", "0", new Color(255, 152, 0));
        outOfStockLabel = createStatCard("Out of Stock", "0", new Color(244, 67, 54));
        totalValueLabel = createStatCard("Total Value", "Rs.0", new Color(46, 125, 50));
        
        statsPanel.add(totalWinesLabel);
        statsPanel.add(lowStockLabel);
        statsPanel.add(outOfStockLabel);
        statsPanel.add(totalValueLabel);
        
        add(statsPanel);
        
        // Table Panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBounds(20, 190, 940, 350);
        tablePanel.setBackground(new Color(30, 30, 40));
        tablePanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(212, 175, 55)),
            "Stock Details",
            0, 0, new Font("Arial", Font.BOLD, 14),
            new Color(212, 175, 55)
        ));
        
        // Table
        String[] columns = {"Wine Code", "Wine Name", "Type", "Price", "Stock", "Value", "Status"};
        model = new DefaultTableModel(columns, 0);
        stockTable = new JTable(model);
        stockTable.setBackground(new Color(45, 45, 55));
        stockTable.setForeground(Color.WHITE);
        stockTable.setRowHeight(25);
        stockTable.setFont(new Font("Arial", Font.PLAIN, 12));
        stockTable.getTableHeader().setBackground(new Color(139, 8, 35));
        stockTable.getTableHeader().setForeground(Color.WHITE);
        stockTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        
        // Custom cell renderer for status column
        stockTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, 
                    isSelected, hasFocus, row, column);
                
                if(column == 6) { // Status column
                    String status = value.toString();
                    if(status.equals("Out of Stock")) {
                        c.setForeground(new Color(244, 67, 54));
                    } else if(status.equals("Low Stock")) {
                        c.setForeground(new Color(255, 152, 0));
                    } else {
                        c.setForeground(new Color(46, 125, 50));
                    }
                } else {
                    c.setForeground(Color.WHITE);
                }
                c.setBackground(new Color(45, 45, 55));
                return c;
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(stockTable);
        scrollPane.getViewport().setBackground(new Color(45, 45, 55));
        tablePanel.add(scrollPane);
        
        add(tablePanel);
        
        // Buttons Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(20, 20, 25));
        buttonPanel.setBounds(20, 550, 940, 50);
        
        JButton refreshBtn = createButton("Refresh", new Color(52, 152, 219));
        JButton exportBtn = createButton("Export Report", new Color(46, 125, 50));
        JButton alertBtn = createButton("Stock Alerts", new Color(255, 152, 0));
        
        refreshBtn.addActionListener(e -> loadInventory());
        exportBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Export feature coming soon!"));
        alertBtn.addActionListener(e -> showStockAlerts());
        
        buttonPanel.add(refreshBtn);
        buttonPanel.add(exportBtn);
        buttonPanel.add(alertBtn);
        
        add(buttonPanel);
        
        loadInventory();
        
        setSize(1000, 650);
        setLocationRelativeTo(null);
    }
    
    private JLabel createStatCard(String title, String value, Color color) {
        JLabel label = new JLabel("<html><center>" + title + "<br><b style='font-size:20px;'>" + 
                                  value + "</b></center></html>");
        label.setHorizontalAlignment(SwingConstants.CENTER);
        label.setForeground(Color.WHITE);
        label.setOpaque(true);
        label.setBackground(color);
        label.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return label;
    }
    
    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setFont(new Font("Arial", Font.BOLD, 12));
        return button;
    }
    
    private void loadInventory() {
        try {
            model.setRowCount(0);
            Connection con = DatabaseConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM wines ORDER BY stock ASC");
            
            int totalWines = 0;
            int lowStock = 0;
            int outOfStock = 0;
            double totalValue = 0;
            
            while(rs.next()) {
                totalWines++;
                int stock = rs.getInt("stock");
                double price = rs.getDouble("price");
                double value = stock * price;
                totalValue += value;
                
                String status;
                if(stock == 0) {
                    status = "Out of Stock";
                    outOfStock++;
                } else if(stock <= 10) {
                    status = "Low Stock";
                    lowStock++;
                } else {
                    status = "In Stock";
                }
                
                Object[] row = {
                    rs.getString("wine_code"),
                    rs.getString("wine_name"),
                    rs.getString("type"),
                    "Rs." + price,
                    stock,
                    "Rs." + String.format("%.2f", value),
                    status
                };
                model.addRow(row);
            }
            
            // Update statistics
            totalWinesLabel.setText("<html><center>Total Wines<br><b style='font-size:20px;'>" + 
                                   totalWines + "</b></center></html>");
            lowStockLabel.setText("<html><center>Low Stock<br><b style='font-size:20px;'>" + 
                                 lowStock + "</b></center></html>");
            outOfStockLabel.setText("<html><center>Out of Stock<br><b style='font-size:20px;'>" + 
                                   outOfStock + "</b></center></html>");
            totalValueLabel.setText("<html><center>Total Value<br><b style='font-size:20px;'>Rs." + 
                                   String.format("%.0f", totalValue) + "</b></center></html>");
            
            con.close();
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
    
    private void showStockAlerts() {
        StringBuilder alerts = new StringBuilder("STOCK ALERTS \n\n");
        boolean hasAlerts = false;
        
        for(int i = 0; i < model.getRowCount(); i++) {
            String status = model.getValueAt(i, 6).toString();
            if(status.equals("Out of Stock") || status.equals("Low Stock")) {
                hasAlerts = true;
                alerts.append("• ").append(model.getValueAt(i, 1))
                      .append(" - ").append(status)
                      .append(" (Stock: ").append(model.getValueAt(i, 4))
                      .append(")\n");
            }
        }
        
        if(hasAlerts) {
            JOptionPane.showMessageDialog(this, alerts.toString(), 
                "Stock Alerts", JOptionPane.WARNING_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "All wines are well stocked!", 
                "Stock Status", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}