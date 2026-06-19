import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class CustomerManagement extends JFrame {
    
    JTextField t1, t2, t3, t4;
    JCheckBox verifiedCheck;
    JButton saveBtn, clearBtn;
    
    public CustomerManagement() {
        setTitle("Customer Management - 21+ Only");
        getContentPane().setBackground(new Color(20, 20, 25));
        setLayout(null);
        
        // Header
        JLabel header = new JLabel("CUSTOMER REGISTRATION (21+)");
        header.setFont(new Font("Arial", Font.BOLD, 28));
        header.setForeground(new Color(212, 175, 55));
        header.setBounds(120, 30, 500, 40);
        add(header);
        
        // Form fields
        int y = 100;
        
        // Name
        JLabel l1 = new JLabel("Full Name:");
        l1.setForeground(Color.WHITE);
        l1.setFont(new Font("Arial", Font.PLAIN, 16));
        l1.setBounds(100, y, 120, 25);
        add(l1);
        
        t1 = new JTextField();
        t1.setBounds(220, y, 250, 35);
        t1.setBackground(new Color(45, 45, 55));
        t1.setForeground(Color.WHITE);
        t1.setCaretColor(Color.WHITE);
        t1.setFont(new Font("Arial", Font.PLAIN, 14));
        add(t1);
        
        y += 50;
        // Age
        JLabel l2 = new JLabel("Age:");
        l2.setForeground(Color.WHITE);
        l2.setFont(new Font("Arial", Font.PLAIN, 16));
        l2.setBounds(100, y, 120, 25);
        add(l2);
        
        t2 = new JTextField();
        t2.setBounds(220, y, 250, 35);
        t2.setBackground(new Color(45, 45, 55));
        t2.setForeground(Color.WHITE);
        t2.setCaretColor(Color.WHITE);
        t2.setFont(new Font("Arial", Font.PLAIN, 14));
        add(t2);
        
        y += 50;
        // Phone
        JLabel l3 = new JLabel("Phone:");
        l3.setForeground(Color.WHITE);
        l3.setFont(new Font("Arial", Font.PLAIN, 16));
        l3.setBounds(100, y, 120, 25);
        add(l3);
        
        t3 = new JTextField();
        t3.setBounds(220, y, 250, 35);
        t3.setBackground(new Color(45, 45, 55));
        t3.setForeground(Color.WHITE);
        t3.setCaretColor(Color.WHITE);
        t3.setFont(new Font("Arial", Font.PLAIN, 14));
        add(t3);
        
        y += 50;
        // Email
        JLabel l4 = new JLabel("Email:");
        l4.setForeground(Color.WHITE);
        l4.setFont(new Font("Arial", Font.PLAIN, 16));
        l4.setBounds(100, y, 120, 25);
        add(l4);
        
        t4 = new JTextField();
        t4.setBounds(220, y, 250, 35);
        t4.setBackground(new Color(45, 45, 55));
        t4.setForeground(Color.WHITE);
        t4.setCaretColor(Color.WHITE);
        t4.setFont(new Font("Arial", Font.PLAIN, 14));
        add(t4);
        
        y += 50;
        // ID Verification
        verifiedCheck = new JCheckBox("ID Verified (21+ confirmed)");
        verifiedCheck.setBounds(220, y, 250, 30);
        verifiedCheck.setForeground(new Color(212, 175, 55));
        verifiedCheck.setBackground(new Color(20, 20, 25));
        verifiedCheck.setFont(new Font("Arial", Font.BOLD, 14));
        add(verifiedCheck);
        
        // Buttons with proper colors
        saveBtn = new JButton("SAVE CUSTOMER");
        saveBtn.setBounds(150, 380, 150, 45);
        saveBtn.setBackground(new Color(46, 125, 50));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFont(new Font("Arial", Font.BOLD, 14));
        saveBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        saveBtn.addActionListener(e -> saveCustomer());
        add(saveBtn);
        
        clearBtn = new JButton("CLEAR");
        clearBtn.setBounds(320, 380, 150, 45);
        clearBtn.setBackground(new Color(158, 158, 158));
        clearBtn.setForeground(Color.BLACK);
        clearBtn.setFont(new Font("Arial", Font.BOLD, 14));
        clearBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        clearBtn.addActionListener(e -> clearFields());
        add(clearBtn);
        
        // Warning label
        JLabel warning = new JLabel("WARNING: Only register customers 21 years or older");
        warning.setForeground(new Color(255, 152, 0));
        warning.setFont(new Font("Arial", Font.BOLD, 12));
        warning.setBounds(150, 450, 400, 20);
        add(warning);
        
        setSize(650, 520);
        setLocationRelativeTo(null);
    }
    
    private void saveCustomer() {
        try {
            int age = Integer.parseInt(t2.getText());
            if(age < 21) {
                JOptionPane.showMessageDialog(this, 
                    "Customer must be 21 or older!", 
                    "Age Restriction", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if(!verifiedCheck.isSelected()) {
                JOptionPane.showMessageDialog(this, 
                    "Please verify customer ID!", 
                    "ID Verification Required", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            Connection con = DatabaseConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(
                "INSERT INTO customers(customer_name, age, phone, email, id_verified, member_since) " +
                "VALUES(?,?,?,?,?,CURDATE())"
            );
            pst.setString(1, t1.getText());
            pst.setInt(2, age);
            pst.setString(3, t3.getText());
            pst.setString(4, t4.getText());
            pst.setBoolean(5, verifiedCheck.isSelected());
            
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Customer Registered Successfully!");
            clearFields();
            con.close();
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
    
    private void clearFields() {
        t1.setText("");
        t2.setText("");
        t3.setText("");
        t4.setText("");
        verifiedCheck.setSelected(false);
    }
}