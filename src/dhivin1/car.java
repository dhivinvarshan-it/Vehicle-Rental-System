
package dhivin1;
//////
//////
import dhivin1.login;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import dhivin1.BookingReceipt;

public class car extends javax.swing.JFrame {
///////*
////// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
////// * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
////// */


    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(bike.class.getName());

    // Other component declarations...
    private String username;
    
    public car(){
        this(0);
    }

    public car(String username) {
        this.username = username;
        initComponents();
        //display(username);
    }
      private car(int i) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
      
    private boolean isValidDate(String dateStr) {
        try {
            LocalDate.parse(dateStr); // format: yyyy-MM-dd
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
        private void addCarBooking(String car,  JSpinner spinner, JTextField dateField, int pricePerDay) {
        String date = dateField.getText();
        int quantity = (int) spinner.getValue();

        if (!isValidDate(date) || quantity <= 0) {
            JOptionPane.showMessageDialog(this, "Invalid date or quantity for " + car);
            return;
        }

        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/vehiclerental", "root", "dhivin27")) {
            PreparedStatement checkStmt = con.prepareStatement("SELECT SUM(quantity) FROM car_booking WHERE bikename = ? AND date = ?");
            checkStmt.setString(1, car);
            checkStmt.setString(2, date);
            ResultSet rs = checkStmt.executeQuery();
            rs.next();
            int existingCount = rs.getInt(1);

            if (existingCount + quantity > 2) {
                JOptionPane.showMessageDialog(this, car + " is already booked on " + date + " for the selected quantity.");
                return;
            }

            int totalRent = quantity * pricePerDay;

            PreparedStatement insertStmt = con.prepareStatement("INSERT INTO bike_booking (bikename, quantity, date, rent) VALUES (?, ?, ?, ?)");
            insertStmt.setString(1, car);
            insertStmt.setInt(2, quantity);
            insertStmt.setString(3, date);
            insertStmt.setInt(4, totalRent);
            insertStmt.executeUpdate();

            JOptionPane.showMessageDialog(this, car + " booked successfully! Rent: ₹" + totalRent);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Booking failed for " + car + "\n" + e.getMessage());
        }
    }
    
 


 @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jSpinnerCreta = new javax.swing.JSpinner();
        jSpinnerPolo = new javax.swing.JSpinner();
        jSpinnerPunch = new javax.swing.JSpinner();
        jSpinnerWrangler = new javax.swing.JSpinner();
        jSpinnerScorpio = new javax.swing.JSpinner();
        jSpinnerFortuner = new javax.swing.JSpinner();
        jTextFieldCretaDate = new javax.swing.JTextField();
        jTextFieldScorpioDate = new javax.swing.JTextField();
        jTextFieldFortunerDate = new javax.swing.JTextField();
        jTextField4PoloDate = new javax.swing.JTextField();
        jTextFieldPunchDate = new javax.swing.JTextField();
        jTextFieldWranglerDate = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        Punch = new javax.swing.JButton();
        Sccorpio = new javax.swing.JButton();
        Polo = new javax.swing.JButton();
        Fortuner = new javax.swing.JButton();
        Wrangle = new javax.swing.JButton();
        Creta = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1570, 850));

        jPanel1.setPreferredSize(new java.awt.Dimension(1540, 850));
        jPanel1.setLayout(null);

        jButton1.setIcon(new javax.swing.ImageIcon("C:\\Users\\skavi\\Downloads\\book-now (1).png")); // NOI18N
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1);
        jButton1.setBounds(1516, 0, 20, 10);
        jPanel1.add(jSpinnerCreta);
        jSpinnerCreta.setBounds(230, 400, 70, 22);
        jPanel1.add(jSpinnerPolo);
        jSpinnerPolo.setBounds(750, 400, 80, 20);
        jPanel1.add(jSpinnerPunch);
        jSpinnerPunch.setBounds(1310, 400, 64, 22);
        jPanel1.add(jSpinnerWrangler);
        jSpinnerWrangler.setBounds(260, 750, 64, 22);
        jPanel1.add(jSpinnerScorpio);
        jSpinnerScorpio.setBounds(1310, 750, 64, 22);
        jPanel1.add(jSpinnerFortuner);
        jSpinnerFortuner.setBounds(760, 740, 64, 22);

        jTextFieldCretaDate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldCretaDateActionPerformed(evt);
            }
        });
        jPanel1.add(jTextFieldCretaDate);
        jTextFieldCretaDate.setBounds(230, 360, 180, 22);

        jTextFieldScorpioDate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldScorpioDateActionPerformed(evt);
            }
        });
        jPanel1.add(jTextFieldScorpioDate);
        jTextFieldScorpioDate.setBounds(1310, 720, 180, 22);

        jTextFieldFortunerDate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldFortunerDateActionPerformed(evt);
            }
        });
        jPanel1.add(jTextFieldFortunerDate);
        jTextFieldFortunerDate.setBounds(760, 710, 180, 22);

        jTextField4PoloDate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField4PoloDateActionPerformed(evt);
            }
        });
        jPanel1.add(jTextField4PoloDate);
        jTextField4PoloDate.setBounds(750, 362, 190, 20);

        jTextFieldPunchDate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldPunchDateActionPerformed(evt);
            }
        });
        jPanel1.add(jTextFieldPunchDate);
        jTextFieldPunchDate.setBounds(1310, 370, 170, 22);

        jTextFieldWranglerDate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldWranglerDateActionPerformed(evt);
            }
        });
        jPanel1.add(jTextFieldWranglerDate);
        jTextFieldWranglerDate.setBounds(260, 720, 210, 20);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(java.awt.Color.white);
        jLabel1.setText("Date :");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(1100, 710, 110, 40);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("How Many car's :");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(1100, 740, 220, 30);

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jLabel4.setForeground(java.awt.Color.white);
        jLabel4.setText("How Many Car's :");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(1110, 400, 190, 20);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel5.setForeground(java.awt.Color.white);
        jLabel5.setText("Date :");
        jPanel1.add(jLabel5);
        jLabel5.setBounds(1110, 370, 140, 20);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jLabel6.setForeground(java.awt.Color.white);
        jLabel6.setText("How many Car's :");
        jPanel1.add(jLabel6);
        jLabel6.setBounds(570, 740, 190, 30);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jLabel7.setForeground(java.awt.Color.white);
        jLabel7.setText("How many Car's :");
        jPanel1.add(jLabel7);
        jLabel7.setBounds(70, 750, 190, 30);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jLabel2.setForeground(java.awt.Color.white);
        jLabel2.setText("How many Car's :");
        jPanel1.add(jLabel2);
        jLabel2.setBounds(40, 400, 200, 20);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jLabel9.setForeground(java.awt.Color.white);
        jLabel9.setText("How many Car's :");
        jPanel1.add(jLabel9);
        jLabel9.setBounds(560, 400, 190, 20);

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel10.setForeground(java.awt.Color.white);
        jLabel10.setText("Date :");
        jPanel1.add(jLabel10);
        jLabel10.setBounds(70, 710, 100, 30);

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel14.setForeground(java.awt.Color.white);
        jLabel14.setText("Date :");
        jPanel1.add(jLabel14);
        jLabel14.setBounds(40, 360, 120, 20);

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel15.setForeground(java.awt.Color.white);
        jLabel15.setText("Date :");
        jPanel1.add(jLabel15);
        jLabel15.setBounds(560, 360, 110, 30);

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel16.setForeground(java.awt.Color.white);
        jLabel16.setText("Date :");
        jPanel1.add(jLabel16);
        jLabel16.setBounds(570, 710, 110, 30);

        jButton2.setIcon(new javax.swing.ImageIcon("C:\\Users\\skavi\\Downloads\\white-house (1).png")); // NOI18N
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton2);
        jButton2.setBounds(0, 0, 130, 100);

        Punch.setText("ADD Punch");
        Punch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PunchActionPerformed(evt);
            }
        });
        jPanel1.add(Punch);
        Punch.setBounds(1390, 400, 91, 23);

        Sccorpio.setText("Add Scorpio");
        Sccorpio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SccorpioActionPerformed(evt);
            }
        });
        jPanel1.add(Sccorpio);
        Sccorpio.setBounds(1380, 750, 110, 23);

        Polo.setText("ADD Polo");
        Polo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PoloActionPerformed(evt);
            }
        });
        jPanel1.add(Polo);
        Polo.setBounds(840, 399, 100, 23);

        Fortuner.setText("ADD Fortuner");
        Fortuner.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                FortunerActionPerformed(evt);
            }
        });
        jPanel1.add(Fortuner);
        Fortuner.setBounds(830, 739, 110, 23);

        Wrangle.setText("ADD Wrangler");
        Wrangle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                WrangleActionPerformed(evt);
            }
        });
        jPanel1.add(Wrangle);
        Wrangle.setBounds(336, 749, 130, 23);

        Creta.setText("ADD Creta");
        Creta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CretaActionPerformed(evt);
            }
        });
        jPanel1.add(Creta);
        Creta.setBounds(314, 399, 100, 23);

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel11.setForeground(java.awt.Color.white);
        jLabel11.setText("Mahindra Scorpio ‖ Seating: 7 Seater ‖ Price: ₹2,000/day");
        jPanel1.add(jLabel11);
        jLabel11.setBounds(1050, 670, 500, 30);

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel12.setForeground(java.awt.Color.white);
        jLabel12.setText("Toyota Fortuner‖ Seating: 7 Seater ‖ Price: ₹2,000/day ");
        jPanel1.add(jLabel12);
        jLabel12.setBounds(570, 666, 480, 30);

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel13.setForeground(java.awt.Color.white);
        jLabel13.setText("Jeep Wrangler‖ Seating: 5 Seater ‖ Price: ₹2,000/day");
        jPanel1.add(jLabel13);
        jLabel13.setBounds(70, 666, 470, 30);

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel17.setForeground(java.awt.Color.white);
        jLabel17.setText("Tata Punch ‖ Seating: 5 Seater ‖ Price: ₹1,000/day ");
        jPanel1.add(jLabel17);
        jLabel17.setBounds(1110, 310, 440, 40);

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel18.setForeground(java.awt.Color.white);
        jLabel18.setText("Volkswagen Polo  ‖ Seating: 5 Seater ‖ Price: ₹1,000/day");
        jPanel1.add(jLabel18);
        jLabel18.setBounds(580, 310, 500, 40);

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel19.setForeground(java.awt.Color.white);
        jLabel19.setText("Hyundai Creta ‖ Seating: 5 Seater ‖ Price: ₹1,000/day");
        jPanel1.add(jLabel19);
        jLabel19.setBounds(60, 310, 530, 40);

        jLabel20.setIcon(new javax.swing.ImageIcon("C:\\Users\\skavi\\Downloads\\Caar.png")); // NOI18N
        jPanel1.add(jLabel20);
        jLabel20.setBounds(0, 0, 1540, 850);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 19, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 12, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextFieldWranglerDateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldWranglerDateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldWranglerDateActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
      home h1 = new home();
       h1.setVisible(true);// TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jTextField4PoloDateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField4PoloDateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField4PoloDateActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed


    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextFieldCretaDateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldCretaDateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldCretaDateActionPerformed

    private void CretaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CretaActionPerformed
 String result = BookingReceipt.addCarBooking(username, "Creta", jSpinnerCreta, jTextFieldCretaDate, 1000);
        JOptionPane.showMessageDialog(this, result);
        new booking(username).setVisible(true);
        this.dispose();        // TODO add your handling code here:
    }//GEN-LAST:event_CretaActionPerformed

    private void PoloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PoloActionPerformed
 String result = BookingReceipt.addCarBooking(username, "Polo", jSpinnerPolo, jTextField4PoloDate, 1000);
        JOptionPane.showMessageDialog(this, result);
        new booking(username).setVisible(true);
        this.dispose();         // TODO add your handling code here:
    }//GEN-LAST:event_PoloActionPerformed

    private void jTextFieldPunchDateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldPunchDateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldPunchDateActionPerformed

    private void PunchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PunchActionPerformed
 String result = BookingReceipt.addCarBooking(username, "Punch", jSpinnerPunch, jTextFieldPunchDate, 1000);
        JOptionPane.showMessageDialog(this, result);
        new booking(username).setVisible(true);
        this.dispose();         // TODO add your handling code here:
    }//GEN-LAST:event_PunchActionPerformed

    private void WrangleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_WrangleActionPerformed
 String result = BookingReceipt.addCarBooking(username, "Wrangle", jSpinnerWrangler, jTextFieldWranglerDate, 2000);
        JOptionPane.showMessageDialog(this, result);
        new booking(username).setVisible(true);
        this.dispose();         // TODO add your handling code here:
    }//GEN-LAST:event_WrangleActionPerformed

    private void jTextFieldFortunerDateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldFortunerDateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldFortunerDateActionPerformed

    private void FortunerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_FortunerActionPerformed
 String result = BookingReceipt.addCarBooking(username, "Fortuner", jSpinnerFortuner, jTextFieldFortunerDate, 2000);
        JOptionPane.showMessageDialog(this, result);
        new booking(username).setVisible(true);
        this.dispose();         // TODO add your handling code here:
    }//GEN-LAST:event_FortunerActionPerformed

    private void jTextFieldScorpioDateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldScorpioDateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldScorpioDateActionPerformed

    private void SccorpioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SccorpioActionPerformed
 String result = BookingReceipt.addCarBooking(username, "Scorpio", jSpinnerScorpio, jTextFieldScorpioDate, 2000);
        JOptionPane.showMessageDialog(this, result);
        new booking(username).setVisible(true);
        this.dispose();         // TODO add your handling code here:
    }//GEN-LAST:event_SccorpioActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

    }

    private static class carCheckBoxes {

        public carCheckBoxes() {
        }

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Creta;
    private javax.swing.JButton Fortuner;
    private javax.swing.JButton Polo;
    private javax.swing.JButton Punch;
    private javax.swing.JButton Sccorpio;
    private javax.swing.JButton Wrangle;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JSpinner jSpinnerCreta;
    private javax.swing.JSpinner jSpinnerFortuner;
    private javax.swing.JSpinner jSpinnerPolo;
    private javax.swing.JSpinner jSpinnerPunch;
    private javax.swing.JSpinner jSpinnerScorpio;
    private javax.swing.JSpinner jSpinnerWrangler;
    private javax.swing.JTextField jTextField4PoloDate;
    private javax.swing.JTextField jTextFieldCretaDate;
    private javax.swing.JTextField jTextFieldFortunerDate;
    private javax.swing.JTextField jTextFieldPunchDate;
    private javax.swing.JTextField jTextFieldScorpioDate;
    private javax.swing.JTextField jTextFieldWranglerDate;
    // End of variables declaration//GEN-END:variables

}
