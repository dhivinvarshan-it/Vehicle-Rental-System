package dhivin1;

import java.sql.*;
import javax.swing.JSpinner;
import javax.swing.JTextField;

public class BookingReceipt {

    public static String addCarBooking(String username, String car, JSpinner spinner, JTextField dateField, int pricePerDay) {
        String date = dateField.getText().trim();
        int quantity = (int) spinner.getValue();

        if (!isValidDate(date) || quantity <= 0) {
            return car + ": Invalid date or quantity.\n";
        }

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (java.sql.Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/vehiclerental", "root", "dhivin27")) {

                // Check existing bookings for the same car and date
                java.sql.PreparedStatement checkStmt = con.prepareStatement(
                "SELECT SUM(quantity) FROM bike_booking WHERE vehiclename = ? AND date = ?");
                checkStmt.setString(1, car);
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
                    return car + " is already booked on " + date + " for the selected quantity.\n";
                }

                // Insert booking
                int totalRent = quantity * pricePerDay;
                  java.sql.PreparedStatement insertStmt = con.prepareStatement(
    "INSERT INTO bike_booking (name, vehiclename, quantity, date, rent) VALUES (?, ?, ?, ?, ?)");

                insertStmt.setString(1, username);
                insertStmt.setString(2, car);
                insertStmt.setInt(3, quantity);
                insertStmt.setString(4, date);
                insertStmt.setInt(5, totalRent);
                insertStmt.executeUpdate();

                return car + " booked successfully!\nDate: " + date + "\nQuantity: " + quantity + "\nRent: ₹" + totalRent + "\n\n";
            }

        } catch (Exception e) {
            return "Booking failed for " + car + ": " + e.getMessage() + "\n";
        }
    }

    private static boolean isValidDate(String date) {
        try {
            java.time.LocalDate.parse(date); // Expects yyyy-MM-dd
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
