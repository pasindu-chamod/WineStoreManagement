import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class WineManagement extends JFrame {
    
    JTextField t1, t2, t3, t4, t5, t6, t7, searchField;
    JComboBox<String> typeCombo, countryCombo;
    JTextArea descArea;
    JTable table;
    DefaultTableModel model;
    
    public WineManagement() {
        setTitle("Wine Inventory Management");
        getContentPane().setBackground(new Color(20, 20, 25));
        setLayout(null);
        
        // Header
        JLabel header = new JLabel("WINE COLLECTION MANAGEMENT");
        header.setFont(new Font("Arial", Font.BOLD, 28));
        header.setForeground(new Color(212, 175, 55));
        header.setBounds(220, 20, 600, 40);
        add(header);
        
        // Left Panel - Form
        JPanel formPanel = new JPanel();
        formPanel.setBackground(new Color(30, 30, 40));
        formPanel.setBounds(20, 70, 400, 500);
        formPanel.setLayout(null);
        formPanel.setBorder(BorderFactory.createLineBorder(new Color(212, 175, 55, 100)));
        
        // Form Fields
        int y = 20;
        
        JLabel l1 = new JLabel("Wine Code:");
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("Arial", Font.PLAIN, 14));
        l1.setBounds(20, y, 100, 25);
        formPanel.add(l1);
        
        t1 = new JTextField();
        t1.setBounds(130, y, 240, 30);
        t1.setBackground(new Color(45, 45, 55));
        t1.setForeground(Color.WHITE);
        t1.setCaretColor(Color.WHITE);
        formPanel.add(t1);
        
        y += 40;
        JLabel l2 = new JLabel("Wine Name:");
        l2.setForeground(Color.WHITE);
        l2.setFont(new Font("Arial", Font.PLAIN, 14));
        l2.setBounds(20, y, 100, 25);
        formPanel.add(l2);
        
        t2 = new JTextField();
        t2.setBounds(130, y, 240, 30);
        t2.setBackground(new Color(45, 45, 55));
        t2.setForeground(Color.WHITE);
        t2.setCaretColor(Color.WHITE);
        formPanel.add(t2);
        
        y += 40;
        JLabel l3 = new JLabel("Brand:");
        l3.setForeground(Color.WHITE);
        l3.setFont(new Font("Arial", Font.PLAIN, 14));
        l3.setBounds(20, y, 100, 25);
        formPanel.add(l3);
        
        t3 = new JTextField();
        t3.setBounds(130, y, 240, 30);
        t3.setBackground(new Color(45, 45, 55));
        t3.setForeground(Color.WHITE);
        t3.setCaretColor(Color.WHITE);
        formPanel.add(t3);
        
        y += 40;
        JLabel l4 = new JLabel("Type:");
        l4.setForeground(Color.WHITE);
        l4.setFont(new Font("Arial", Font.PLAIN, 14));
        l4.setBounds(20, y, 100, 25);
        formPanel.add(l4);
        
        String[] types = {"Red", "White", "Rose", "Sparkling", "Dessert"};
        typeCombo = new JComboBox<>(types);
        typeCombo.setBounds(130, y, 240, 30);
        typeCombo.setBackground(new Color(45, 45, 55));
        typeCombo.setForeground(Color.WHITE);
        formPanel.add(typeCombo);
        
        y += 40;
        JLabel l5 = new JLabel("Country:");
        l5.setForeground(Color.WHITE);
        l5.setFont(new Font("Arial", Font.PLAIN, 14));
        l5.setBounds(20, y, 100, 25);
        formPanel.add(l5);
        
        String[] countries = {"France", "Italy", "Spain", "USA", "Australia", 
                             "New Zealand", "Argentina", "Chile", "Germany", "Portugal"};
        countryCombo = new JComboBox<>(countries);
        countryCombo.setBounds(130, y, 240, 30);
        countryCombo.setBackground(new Color(45, 45, 55));
        countryCombo.setForeground(Color.WHITE);
        formPanel.add(countryCombo);
        
        y += 40;
        JLabel l6 = new JLabel("Year:");
        l6.setForeground(Color.WHITE);
        l6.setFont(new Font("Arial", Font.PLAIN, 14));
        l6.setBounds(20, y, 100, 25);
        formPanel.add(l6);
        
        t4 = new JTextField();
        t4.setBounds(130, y, 240, 30);
        t4.setBackground(new Color(45, 45, 55));
        t4.setForeground(Color.WHITE);
        t4.setCaretColor(Color.WHITE);
        formPanel.add(t4);
        
        y += 40;
        JLabel l7 = new JLabel("Alcohol %:");
        l7.setForeground(Color.WHITE);
        l7.setFont(new Font("Arial", Font.PLAIN, 14));
        l7.setBounds(20, y, 100, 25);
        formPanel.add(l7);
        
        t5 = new JTextField();
        t5.setBounds(130, y, 240, 30);
        t5.setBackground(new Color(45, 45, 55));
        t5.setForeground(Color.WHITE);
        t5.setCaretColor(Color.WHITE);
        formPanel.add(t5);
        
        y += 40;
        JLabel l8 = new JLabel("Price (Rs.):");
        l8.setForeground(Color.WHITE);
        l8.setFont(new Font("Arial", Font.PLAIN, 14));
        l8.setBounds(20, y, 100, 25);
        formPanel.add(l8);
        
        t6 = new JTextField();
        t6.setBounds(130, y, 240, 30);
        t6.setBackground(new Color(45, 45, 55));
        t6.setForeground(Color.WHITE);
        t6.setCaretColor(Color.WHITE);
        formPanel.add(t6);
        
        y += 40;
        JLabel l9 = new JLabel("Stock:");
        l9.setForeground(Color.WHITE);
        l9.setFont(new Font("Arial", Font.PLAIN, 14));
        l9.setBounds(20, y, 100, 25);
        formPanel.add(l9);
        
        t7 = new JTextField();
        t7.setBounds(130, y, 240, 30);
        t7.setBackground(new Color(45, 45, 55));
        t7.setForeground(Color.WHITE);
        t7.setCaretColor(Color.WHITE);
        formPanel.add(t7);
        
        // Buttons with proper colors
        JButton addBtn = createNeonButton("ADD", 30, 420, new Color(46, 125, 50));
        JButton updateBtn = createNeonButton("UPDATE", 110, 420, new Color(255, 152, 0));
        JButton deleteBtn = createNeonButton("DELETE", 190, 420, new Color(244, 67, 54));
        JButton clearBtn = createNeonButton("CLEAR", 270, 420, new Color(158, 158, 158));
        
        formPanel.add(addBtn);
        formPanel.add(updateBtn);
        formPanel.add(deleteBtn);
        formPanel.add(clearBtn);
        
        add(formPanel);
        
        // Right Panel - Table
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBounds(440, 70, 520, 500);
        tablePanel.setBackground(new Color(30, 30, 40));
        tablePanel.setBorder(BorderFactory.createLineBorder(new Color(212, 175, 55, 100)));
        
        // Search bar
        JPanel searchPanel = new JPanel();
        searchPanel.setBackground(new Color(30, 30, 40));
        searchField = new JTextField(20);
        searchField.setBackground(new Color(45, 45, 55));
        searchField.setForeground(Color.WHITE);
        searchField.setCaretColor(Color.WHITE);
        
        JButton searchBtn = new JButton("Search");
        searchBtn.setBackground(new Color(212, 175, 55));
        searchBtn.setForeground(Color.BLACK);
        
        JLabel searchLabel = new JLabel("Search: ");
        searchLabel.setForeground(Color.WHITE);
        
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchBtn);
        
        tablePanel.add(searchPanel, BorderLayout.NORTH);
        
        // Table
        String[] columns = {"ID", "Code", "Name", "Type", "Year", "Price", "Stock"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        table.setBackground(new Color(45, 45, 55));
        table.setForeground(Color.WHITE);
        table.setSelectionBackground(new Color(212, 175, 55, 100));
        table.setGridColor(new Color(60, 60, 70));
        table.setRowHeight(25);
        
        // Add mouse listener to table
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if(row != -1) {
                    fillFormFromTable(row);
                }
            }
        });
        
        JScrollPane sp = new JScrollPane(table);
        sp.getViewport().setBackground(new Color(45, 45, 55));
        tablePanel.add(sp, BorderLayout.CENTER);
        
        add(tablePanel);
        
        // Button actions
        addBtn.addActionListener(e -> addWine());
        updateBtn.addActionListener(e -> updateWine());
        deleteBtn.addActionListener(e -> deleteWine());
        clearBtn.addActionListener(e -> clearFields());
        searchBtn.addActionListener(e -> searchWines());
        
        loadWines();
        
        setSize(1000, 620);
        setLocationRelativeTo(null);
    }
    
    private JButton createNeonButton(String text, int x, int y, Color color) {
        JButton button = new JButton(text);
        button.setBounds(x, y, 80, 35);
        button.setBackground(color);
        
        // Set text color based on background for better contrast
        if(color.equals(new Color(244, 67, 54))) { // Red - Delete button
            button.setForeground(Color.WHITE);
        } else if(color.equals(new Color(255, 152, 0))) { // Orange - Update button
            button.setForeground(Color.BLACK);
        } else if(color.equals(new Color(46, 125, 50))) { // Green - Add button
            button.setForeground(Color.WHITE);
        } else if(color.equals(new Color(158, 158, 158))) { // Gray - Clear button
            button.setForeground(Color.BLACK);
        }
        
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setFont(new Font("Arial", Font.BOLD, 12));
        return button;
    }
    
    private void fillFormFromTable(int row) {
        t1.setText(model.getValueAt(row, 1).toString()); // Code
        t2.setText(model.getValueAt(row, 2).toString()); // Name
    }
    
    private void addWine() {
        try {
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(
                "INSERT INTO wines(wine_code, wine_name, brand, type, country, year, " +
                "alcohol_percentage, price, stock) VALUES(?,?,?,?,?,?,?,?,?)"
            );
            pst.setString(1, t1.getText());
            pst.setString(2, t2.getText());
            pst.setString(3, t3.getText());
            pst.setString(4, typeCombo.getSelectedItem().toString());
            pst.setString(5, countryCombo.getSelectedItem().toString());
            pst.setInt(6, Integer.parseInt(t4.getText()));
            pst.setDouble(7, Double.parseDouble(t5.getText()));
            pst.setDouble(8, Double.parseDouble(t6.getText()));
            pst.setInt(9, Integer.parseInt(t7.getText()));
            
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Wine Added Successfully!");
            clearFields();
            loadWines();
            con.close();
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
    
    private void updateWine() {
        int row = table.getSelectedRow();
        if(row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a wine to update!");
            return;
        }
        
        try {
            int id = Integer.parseInt(model.getValueAt(row, 0).toString());
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(
                "UPDATE wines SET wine_code=?, wine_name=?, brand=?, type=?, country=?, " +
                "year=?, alcohol_percentage=?, price=?, stock=? WHERE wine_id=?"
            );
            pst.setString(1, t1.getText());
            pst.setString(2, t2.getText());
            pst.setString(3, t3.getText());
            pst.setString(4, typeCombo.getSelectedItem().toString());
            pst.setString(5, countryCombo.getSelectedItem().toString());
            pst.setInt(6, Integer.parseInt(t4.getText()));
            pst.setDouble(7, Double.parseDouble(t5.getText()));
            pst.setDouble(8, Double.parseDouble(t6.getText()));
            pst.setInt(9, Integer.parseInt(t7.getText()));
            pst.setInt(10, id);
            
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Wine Updated Successfully!");
            clearFields();
            loadWines();
            con.close();
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
    
    private void deleteWine() {
        int row = table.getSelectedRow();
        if(row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a wine to delete!");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this wine?");
        if(confirm == JOptionPane.YES_OPTION) {
            try {
                int id = Integer.parseInt(model.getValueAt(row, 0).toString());
                Connection con = DatabaseConnection.getConnection();
                PreparedStatement pst = con.prepareStatement("DELETE FROM wines WHERE wine_id=?");
                pst.setInt(1, id);
                
                pst.executeUpdate();
                JOptionPane.showMessageDialog(this, "Wine Deleted Successfully!");
                clearFields();
                loadWines();
                con.close();
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }
    }
    
    private void searchWines() {
        try {
            model.setRowCount(0);
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(
                "SELECT * FROM wines WHERE wine_code LIKE ? OR wine_name LIKE ?"
            );
            pst.setString(1, "%" + searchField.getText() + "%");
            pst.setString(2, "%" + searchField.getText() + "%");
            ResultSet rs = pst.executeQuery();
            
            while(rs.next()) {
                Object[] row = {
                    rs.getInt("wine_id"),
                    rs.getString("wine_code"),
                    rs.getString("wine_name"),
                    rs.getString("type"),
                    rs.getInt("year"),
                    "Rs." + rs.getDouble("price"),
                    rs.getInt("stock")
                };
                model.addRow(row);
            }
            con.close();
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
    
    private void loadWines() {
        try {
            model.setRowCount(0);
            Connection con = DatabaseConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM wines ORDER BY wine_id DESC");
            
            while(rs.next()) {
                Object[] row = {
                    rs.getInt("wine_id"),
                    rs.getString("wine_code"),
                    rs.getString("wine_name"),
                    rs.getString("type"),
                    rs.getInt("year"),
                    "Rs." + rs.getDouble("price"),
                    rs.getInt("stock")
                };
                model.addRow(row);
            }
            con.close();
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
    
    private void clearFields() {
        t1.setText("");
        t2.setText("");
        t3.setText("");
        t4.setText("");
        t5.setText("");
        t6.setText("");
        t7.setText("");
        typeCombo.setSelectedIndex(0);
        countryCombo.setSelectedIndex(0);
        table.clearSelection();
    }
}