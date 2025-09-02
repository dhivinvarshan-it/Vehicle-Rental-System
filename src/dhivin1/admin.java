/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package dhivin1;


import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.TextField;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import net.proteanit.sql.DbUtils;

/**
 *
 * @author skavi
 */
public class admin extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(admin.class.getName());
     private String username;
    public admin(String username) {
    initComponents();
    this.username = username;
   //loadBikeBookingData();  
loadBikeBookingTable(); // assuming you implemented this
    user();                 // ✅ add this to load user data
}

    
 
    
    /**
     * Creates new form admin
     */
    public admin() {
    initComponents();
    user(); 
    loadBikeBookingTable(); // ✅ load user data even when no username is passed
}
 private void user() {
    PreparedStatement ps;
    ResultSet rs;
    String query = "SELECT * FROM users";

    try {
        ps = myconnection.getConnection().prepareStatement(query);
        rs = ps.executeQuery();
        user.setModel(DbUtils.resultSetToTableModel(rs));
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error loading users: " + e.getMessage());
    }
}
 // At the top of your class
private JTextField bookingNameField;
private JTextField vehicleNameField;
private JTextField bikeNameField;
private JTextField quantityField;
private JTextField dateField;
private JTextField rentField;
private JTextField nameField;
private JTextField emailField;
private JTextField phoneField;
private JTextField passwordField;
private JTextField confirmPasswordField;
private JTextField  userIdField;
private JTable bikeBookingTable;
private JTextField vehicleIdField = new JTextField(10);



  private void loadBikeBookingTable() {
        PreparedStatement ps;
        ResultSet rs;
        String query = "SELECT * FROM bike_booking";

        try {
            ps = myconnection.getConnection().prepareStatement(query);
            rs = ps.executeQuery();
            details.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading bookings: " + e.getMessage());
        }
    }
 private void addUser() {
    try {
        // Create text fields
        JTextField nameField = new JTextField(10);
        JTextField emailField = new JTextField(10);
        JTextField phoneField = new JTextField(10);
        JTextField passwordField = new JTextField(10);
        JTextField confirmPasswordField = new JTextField(10);

        // Create the input panel
        JPanel panel = new JPanel(new java.awt.GridLayout(0, 1));
        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Phone:"));
        panel.add(phoneField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        panel.add(new JLabel("Confirm Password:"));
        panel.add(confirmPasswordField);

        // Show dialog
        int result = JOptionPane.showConfirmDialog(null, panel, "Enter User Details", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            // Insert into database
            String query = "INSERT INTO users (name, email, phone, password, confirmpassword) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = myconnection.getConnection().prepareStatement(query);
            ps.setString(1, nameField.getText());
            ps.setString(2, emailField.getText());
            ps.setString(3, phoneField.getText());
            ps.setString(4, passwordField.getText());
            ps.setString(5, confirmPasswordField.getText());
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "User added successfully!");
            user(); // refresh table
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Add failed: " + e.getMessage());
    }
}

private void setupDeleteUserPanel(JPanel panel) {
    userIdField = new JTextField(10); 
    panel.add(new JLabel("Enter User ID:"));
    panel.add(userIdField);
}


private void deleteUser() {
    try {
        String userIdText = userIdField.getText().trim();
        System.out.println("User ID entered: " + userIdText); // Debug

        if (userIdText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a user ID to delete.");
            return;
        }

        int userId = Integer.parseInt(userIdText);

        String query = "DELETE FROM users WHERE id = ?";
        PreparedStatement ps = myconnection.getConnection().prepareStatement(query);
        ps.setInt(1, userId);

        int rowsAffected = ps.executeUpdate();

        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(this, "User deleted!");
        } else {
            JOptionPane.showMessageDialog(this, "No user found with that ID.");
        }

        user(); // refresh table
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "User ID must be a valid number.");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Delete failed: " + e.getMessage());
    }
}





private void deleteVehicle() {
    try {
        if (details == null) {
            JOptionPane.showMessageDialog(this, "Table is not initialized!");
            return;
        }

        int selectedRow = details.getSelectedRow(); // get selected row

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a row to delete.");
            return;
        }

        String idText = details.getValueAt(selectedRow, 0).toString();
        int bookingId = Integer.parseInt(idText);

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this booking?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        String query = "DELETE FROM bike_booking WHERE id = ?";
        PreparedStatement ps = myconnection.getConnection().prepareStatement(query);
        ps.setInt(1, bookingId);
        int rowsAffected = ps.executeUpdate();

        if (rowsAffected > 0) {
            JOptionPane.showMessageDialog(this, "Booking deleted successfully!");
            loadBikeBookingTable(); // refresh table data
        } else {
            JOptionPane.showMessageDialog(this, "No booking found with this ID.");
        }

    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Invalid booking ID.");
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Delete failed: " + e.getMessage());
    }
}




  
  private void addBooking() {
    try {
        String query = "INSERT INTO bike_booking (name, vehiclename, quantity, date, rent) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = myconnection.getConnection().prepareStatement(query);
        ps.setString(1, bookingNameField.getText());
        ps.setString(2, bikeNameField.getText());
        ps.setInt(3, Integer.parseInt(quantityField.getText()));
        ps.setDate(4, java.sql.Date.valueOf(dateField.getText()));
        ps.setInt(5, Integer.parseInt(rentField.getText()));
        ps.executeUpdate();
        JOptionPane.showMessageDialog(this, "Booking added successfully!");
        loadBikeBookingTable(); // refresh table
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Add failed: " + e.getMessage());
    }
}
 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        SearchProduct = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        details = new javax.swing.JTable();
        AddUser = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        user = new javax.swing.JTable();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        SearchProduct.setPreferredSize(new java.awt.Dimension(1540, 850));
        SearchProduct.setLayout(null);

        details.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(details);

        SearchProduct.add(jScrollPane1);
        jScrollPane1.setBounds(140, 230, 452, 402);

        AddUser.setText("Add Vehicle");
        AddUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddUserActionPerformed(evt);
            }
        });
        SearchProduct.add(AddUser);
        AddUser.setBounds(180, 640, 133, 23);

        user.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(user);

        SearchProduct.add(jScrollPane2);
        jScrollPane2.setBounds(960, 230, 452, 402);

        jButton4.setText("Add User ");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        SearchProduct.add(jButton4);
        jButton4.setBounds(970, 640, 143, 23);

        jButton5.setText("Delete Vehicle");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        SearchProduct.add(jButton5);
        jButton5.setBounds(430, 640, 125, 23);

        jButton6.setText("Delete User");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        SearchProduct.add(jButton6);
        jButton6.setBounds(1230, 640, 129, 23);

        jButton1.setText("Login");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        SearchProduct.add(jButton1);
        jButton1.setBounds(740, 680, 72, 23);

        jLabel1.setFont(new java.awt.Font("Broadway", 3, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Welcome Back Admin...!!!");
        SearchProduct.add(jLabel1);
        jLabel1.setBounds(560, 140, 554, 74);

        jLabel2.setIcon(new javax.swing.ImageIcon("C:\\Users\\skavi\\Downloads\\Admin.png")); // NOI18N
        SearchProduct.add(jLabel2);
        jLabel2.setBounds(0, 0, 1540, 850);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(SearchProduct, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 18, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(SearchProduct, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 81, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        deleteVehicle();
        //deleteUser();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton5ActionPerformed

    private void AddUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddUserActionPerformed
     JTextField bookingNameField = new JTextField(15);
    JTextField vehicleNameField = new JTextField(15);
    JTextField quantityField = new JTextField(5);
    JTextField dateField = new JTextField(10);
    JTextField rentField = new JTextField(10);

    JPanel formPanel = new JPanel();
    formPanel.setLayout(new GridLayout(5, 2, 10, 10));

    formPanel.add(new JLabel("Name:"));
    formPanel.add(bookingNameField);
    formPanel.add(new JLabel("Bike Name:"));
    formPanel.add(vehicleNameField);
    formPanel.add(new JLabel("Quantity:"));
    formPanel.add(quantityField);
    formPanel.add(new JLabel("Date (yyyy-mm-dd):"));
    formPanel.add(dateField);
    formPanel.add(new JLabel("Rent:"));
    formPanel.add(rentField);

    int result = JOptionPane.showConfirmDialog(this, formPanel, "Add Booking", JOptionPane.OK_CANCEL_OPTION);

    if (result == JOptionPane.OK_OPTION) {
        try {
            String name = bookingNameField.getText().trim();
            String vehiclename = vehicleNameField.getText().trim(); // ✅ Corrected this line
            int quantity = Integer.parseInt(quantityField.getText().trim());
            java.sql.Date date = java.sql.Date.valueOf(dateField.getText().trim());
            int rent = Integer.parseInt(rentField.getText().trim());

            String query = "INSERT INTO bike_booking (name, vehiclename, quantity, date, rent) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = myconnection.getConnection().prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, vehiclename);
            ps.setInt(3, quantity);
            ps.setDate(4, date);
            ps.setInt(5, rent);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Booking added successfully!");
            loadBikeBookingTable(); // refresh your JTable

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Add failed: " + e.getMessage());
        }
    }     //   addBooking();        // TODO add your handling code here:
    }//GEN-LAST:event_AddUserActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed

       

addUser();        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
login h=new login();
h.setVisible(true);// TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
userIdField = new JTextField(10); // create the input field

    JPanel panel = new JPanel();
    panel.add(new JLabel("Enter User ID:"));
    panel.add(userIdField);

    int result = JOptionPane.showConfirmDialog(null, panel, "Delete User", JOptionPane.OK_CANCEL_OPTION);

    if (result == JOptionPane.OK_OPTION) {
        deleteUser();  // now safely call deleteUser after input
    }      // TODO add your handling code here:
    }//GEN-LAST:event_jButton6ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new admin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddUser;
    private javax.swing.JPanel SearchProduct;
    private javax.swing.JTable details;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable user;
    // End of variables declaration//GEN-END:variables
}
