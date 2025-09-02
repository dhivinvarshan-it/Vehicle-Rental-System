package dhivin1;

import java.sql.*;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import java.sql.DriverManager;
public class BikeBookingHelper {

  public static String addBikeBooking(String username, String bike, JSpinner spinner, JTextField dateField, int pricePerDay) {
    String date = dateField.getText().trim();
    int quantity = (int) spinner.getValue();

    if (!isValidDate(date) || quantity <= 0) {
        return bike + ": Invalid date or quantity.\n";
    }

    try {
        Class.forName("com.mysql.cj.jdbc.Driver");

        // ✅ Try-with-resources block with proper braces and complete statements
        try (java.sql.Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/vehiclerental", "root", "dhivin27")) {

            // Check existing bookings
            java.sql.PreparedStatement checkStmt = con.prepareStatement(
                "SELECT SUM(quantity) FROM bike_booking WHERE vehiclename = ? AND date = ?");
            checkStmt.setString(1, bike);
            checkStmt.setString(2, date);
            java.sql.ResultSet rs = checkStmt.executeQuery();

            int existingCount = 0;
            if (rs.next()) {
                existingCount = rs.getInt(1);
                if (rs.wasNull()) {
                    existingCount = 0;
                }
            }

            if (existingCount + quantity > 2) {
                return bike + " is already booked on " + date + " for the selected quantity.\n";
            }

            // Insert new booking
            int totalRent = quantity * pricePerDay;
           java.sql.PreparedStatement insertStmt = con.prepareStatement(
    "INSERT INTO bike_booking (name, vehiclename, quantity, date, rent) VALUES (?, ?, ?, ?, ?)");


            insertStmt.setString(1, username); // ✅ use username
            insertStmt.setString(2, bike);
            insertStmt.setInt(3, quantity);
            insertStmt.setString(4, date);
            insertStmt.setInt(5, totalRent);
            insertStmt.executeUpdate();

            return bike + " booked successfully!\nDate: " + date + "\nQuantity: " + quantity + "\nRent: ₹" + totalRent + "\n\n";
        
        }

    } catch (Exception e) {
        return "Booking failed for " + bike + ": " + e.getMessage() + "\n";
    }
}


    private static boolean isValidDate(String date) {
        try {
            java.time.LocalDate.parse(date); // Format: yyyy-MM-dd
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
