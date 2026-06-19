import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SalesPoint extends JFrame {
    
    JTextField customerField, searchField, quantityField;
    JComboBox<String> wineCombo, paymentCombo;
    JTable cartTable, wineTable;
    DefaultTableModel cartModel, wineModel;
    JLabel totalLabel, customerNameLabel, wineDetailsLabel;
    double totalAmount = 0;
    int selectedCustomerId = 0;
    
    public SalesPoint() {
        setTitle("Wine Sales Point");
        getContentPane().setBackground(new Color(20, 20, 25));
        setLayout(null);
        
        // Header
        JLabel header = new JLabel("WINE SALES COUNTER");
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setForeground(new Color(212, 175, 55));
        header.setBounds(350, 20, 400, 35);
        add(header);
        
        // Customer Section
        JPanel customerPanel = new JPanel();
        customerPanel.setBackground(new Color(30, 30, 40));
        customerPanel.setBounds(20, 70, 400, 150);
        customerPanel.setLayout(null);
        customerPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(212, 175, 55)),
            "Customer Details",
            0, 0, new Font("Arial", Font.BOLD, 14),
            new Color(212, 175, 55)
        ));
        
        JLabel custLabel = new JLabel("Customer ID/Phone:");
        custLabel.setForeground(Color.WHITE);
        custLabel.setBounds(20, 30, 150, 25);
        customerPanel.add(custLabel);
        
        customerField = new JTextField();
        customerField.setBounds(20, 60, 200, 30);
        customerField.setBackground(new Color(45, 45, 55));
        customerField.setForeground(Color.WHITE);
        customerPanel.add(customerField);
        
        JButton searchCustBtn = new JButton("Search");
        searchCustBtn.setBounds(230, 60, 80, 30);
        searchCustBtn.setBackground(new Color(212, 175, 55));
        searchCustBtn.addActionListener(e -> searchCustomer());
        customerPanel.add(searchCustBtn);
        
        customerNameLabel = new JLabel("Name: ");
        customerNameLabel.setForeground(new Color(150, 150, 150));
        customerNameLabel.setBounds(20, 100, 350, 25);
        customerPanel.add(customerNameLabel);
        
        add(customerPanel);
        
        // Wine Selection
        JPanel winePanel = new JPanel();
        winePanel.setBackground(new Color(30, 30, 40));
        winePanel.setBounds(440, 70, 520, 150);
        winePanel.setLayout(null);
        winePanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(212, 175, 55)),
            "Wine Selection",
            0, 0, new Font("Arial", Font.BOLD, 14),
            new Color(212, 175, 55)
        ));
        
        // Wine search
        searchField = new JTextField();
        searchField.setBounds(20, 30, 200, 30);
        searchField.setBackground(new Color(45, 45, 55));
        searchField.setForeground(Color.WHITE);
        winePanel.add(searchField);
        
        JButton searchWineBtn = new JButton("Search Wine");
        searchWineBtn.setBounds(230, 30, 120, 30);
        searchWineBtn.setBackground(new Color(139, 8, 35));
        searchWineBtn.setForeground(Color.WHITE);
        searchWineBtn.addActionListener(e -> searchWines());
        winePanel.add(searchWineBtn);
        
        wineDetailsLabel = new JLabel("Select a wine...");
        wineDetailsLabel.setForeground(new Color(150, 150, 150));
        wineDetailsLabel.setBounds(20, 70, 480, 25);
        winePanel.add(wineDetailsLabel);
        
        JLabel qtyLabel = new JLabel("Quantity:");
        qtyLabel.setForeground(Color.WHITE);
        qtyLabel.setBounds(20, 105, 80, 25);
        winePanel.add(qtyLabel);
        
        quantityField = new JTextField("1");
        quantityField.setBounds(100, 105, 80, 30);
        quantityField.setBackground(new Color(45, 45, 55));
        quantityField.setForeground(Color.WHITE);
        winePanel.add(quantityField);
        
        JButton addToCartBtn = new JButton("Add to Cart");
        addToCartBtn.setBounds(200, 105, 120, 30);
        addToCartBtn.setBackground(new Color(46, 125, 50));
        addToCartBtn.setForeground(Color.WHITE);
        addToCartBtn.addActionListener(e -> addToCart());
        winePanel.add(addToCartBtn);
        
        add(winePanel);
        
        // Wine List Table
        JPanel wineListPanel = new JPanel(new BorderLayout());
        wineListPanel.setBounds(20, 240, 400, 200);
        wineListPanel.setBackground(new Color(30, 30, 40));
        
        String[] wineCols = {"Code", "Name", "Price", "Stock"};
        wineModel = new DefaultTableModel(wineCols, 0);
        wineTable = new JTable(wineModel);
        wineTable.setBackground(new Color(45, 45, 55));
        wineTable.setForeground(Color.WHITE);
        wineTable.setSelectionBackground(new Color(212, 175, 55, 100));
        
        JScrollPane wineScroll = new JScrollPane(wineTable);
        wineScroll.getViewport().setBackground(new Color(45, 45, 55));
        wineListPanel.add(wineScroll);
        
        add(wineListPanel);
        
        // Cart Table
        JPanel cartPanel = new JPanel(new BorderLayout());
        cartPanel.setBounds(440, 240, 520, 200);
        cartPanel.setBackground(new Color(30, 30, 40));
        cartPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(212, 175, 55)),
            "Shopping Cart",
            0, 0, new Font("Arial", Font.BOLD, 14),
            new Color(212, 175, 55)
        ));
        
        String[] cartCols = {"Wine", "Price", "Qty", "Total"};
        cartModel = new DefaultTableModel(cartCols, 0);
        cartTable = new JTable(cartModel);
        cartTable.setBackground(new Color(45, 45, 55));
        cartTable.setForeground(Color.WHITE);
        
        JScrollPane cartScroll = new JScrollPane(cartTable);
        cartScroll.getViewport().setBackground(new Color(45, 45, 55));
        cartPanel.add(cartScroll);
        
        add(cartPanel);
        
        // Payment Section
        JPanel paymentPanel = new JPanel();
        paymentPanel.setBackground(new Color(30, 30, 40));
        paymentPanel.setBounds(20, 460, 940, 100);
        paymentPanel.setLayout(null);
        
        totalLabel = new JLabel("TOTAL: Rs. 0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 24));
        totalLabel.setForeground(new Color(212, 175, 55));
        totalLabel.setBounds(20, 30, 300, 40);
        paymentPanel.add(totalLabel);
        
        JLabel payLabel = new JLabel("Payment:");
        payLabel.setForeground(Color.WHITE);
        payLabel.setBounds(400, 30, 80, 30);
        paymentPanel.add(payLabel);
        
        String[] payments = {"Cash", "Credit Card", "Debit Card", "UPI"};
        paymentCombo = new JComboBox<>(payments);
        paymentCombo.setBounds(480, 30, 150, 30);
        paymentCombo.setBackground(new Color(45, 45, 55));
        paymentCombo.setForeground(Color.WHITE);
        paymentPanel.add(paymentCombo);
        
        JButton checkoutBtn = new JButton("CHECKOUT");
        checkoutBtn.setBounds(700, 25, 150, 40);
        checkoutBtn.setBackground(new Color(212, 175, 55));
        checkoutBtn.setForeground(Color.BLACK);
        checkoutBtn.setFont(new Font("Arial", Font.BOLD, 16));
        checkoutBtn.addActionListener(e -> checkout());
        paymentPanel.add(checkoutBtn);
        
        add(paymentPanel);
        
        loadWines();
        
        setSize(1000, 620);
        setLocationRelativeTo(null);
    }
    
    private void searchCustomer() {
        try {
            Connection con = DatabaseConnection.getConnection();
            String query = "SELECT * FROM customers WHERE customer_id=? OR phone=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, customerField.getText());
            pst.setString(2, customerField.getText());
            ResultSet rs = pst.executeQuery();
            
            if(rs.next()) {
                selectedCustomerId = rs.getInt("customer_id");
                customerNameLabel.setText("Name: " + rs.getString("customer_name") + 
                                        " | Age: " + rs.getInt("age") + 
                                        " | Verified: " + (rs.getBoolean("id_verified") ? "✓" : "✗"));
                
                if(rs.getInt("age") < 21) {
                    JOptionPane.showMessageDialog(this, "Customer is under 21!", "Age Restriction", JOptionPane.ERROR_MESSAGE);
                    selectedCustomerId = 0;
                }
            } else {
                JOptionPane.showMessageDialog(this, "Customer not found!");
            }
            con.close();
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
    
    private void searchWines() {
        try {
            wineModel.setRowCount(0);
            Connection con = DatabaseConnection.getConnection();
            String query = "SELECT * FROM wines WHERE wine_name LIKE ? OR wine_code LIKE ?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, "%" + searchField.getText() + "%");
            pst.setString(2, "%" + searchField.getText() + "%");
            ResultSet rs = pst.executeQuery();
            
            while(rs.next()) {
                Object[] row = {
                    rs.getString("wine_code"),
                    rs.getString("wine_name"),
                    "Rs." + rs.getDouble("price"),
                    rs.getInt("stock")
                };
                wineModel.addRow(row);
            }
            con.close();
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
    
    private void loadWines() {
        try {
            wineModel.setRowCount(0);
            Connection con = DatabaseConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM wines WHERE stock > 0");
            
            while(rs.next()) {
                Object[] row = {
                    rs.getString("wine_code"),
                    rs.getString("wine_name"),
                    "Rs." + rs.getDouble("price"),
                    rs.getInt("stock")
                };
                wineModel.addRow(row);
            }
            con.close();
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
    
    private void addToCart() {
        int row = wineTable.getSelectedRow();
        if(row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a wine!");
            return;
        }
        
        if(selectedCustomerId == 0) {
            JOptionPane.showMessageDialog(this, "Please select a customer first!");
            return;
        }
        
        String code = wineModel.getValueAt(row, 0).toString();
        String name = wineModel.getValueAt(row, 1).toString();
        String priceStr = wineModel.getValueAt(row, 2).toString().replace("Rs.", "");
        double price = Double.parseDouble(priceStr);
        int qty = Integer.parseInt(quantityField.getText());
        double subtotal = price * qty;
        
        Object[] cartRow = {name, "Rs." + price, qty, "Rs." + subtotal};
        cartModel.addRow(cartRow);
        
        totalAmount += subtotal;
        totalLabel.setText("TOTAL: Rs. " + String.format("%.2f", totalAmount));
    }
    
    private void checkout() {
        if(cartModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Cart is empty!");
            return;
        }
        
        if(selectedCustomerId == 0) {
            JOptionPane.showMessageDialog(this, "Please select a customer!");
            return;
        }
        
        JOptionPane.showMessageDialog(this, 
            "Sale completed!\n" +
            "Total Amount: Rs. " + String.format("%.2f", totalAmount) + "\n" +
            "Payment: " + paymentCombo.getSelectedItem());
        
        // Clear everything
        cartModel.setRowCount(0);
        totalAmount = 0;
        totalLabel.setText("TOTAL: Rs. 0.00");
        selectedCustomerId = 0;
        customerNameLabel.setText("Name: ");
        customerField.setText("");
    }
}