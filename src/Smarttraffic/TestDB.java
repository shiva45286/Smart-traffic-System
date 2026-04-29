package Smarttraffic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TestDB {

    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/traffic_db?useSSL=false&serverTimezone=UTC";
            String user = "root";
            String password = "shiva123"; // ⚠️ replace if wrong

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.println("✅ Database Connected Successfully!");
            return con;

        } catch (Exception e) {
            System.out.println("❌ DB Connection Error: " + e.getMessage());
            return null;
        }
    }

    // ✅ main method
    public static void main(String[] args) {
        Connection con = getConnection();

        if (con != null) {
            System.out.println("✅ CONNECTION SUCCESSFUL");

            try {
                // ===============================
                // INSERT DATA
                // ===============================
                String insertSQL = "INSERT INTO violations(vehicle_id, speed, zone, fine, timestamp) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(insertSQL);

                pst.setString(1, "TEST123");
                pst.setDouble(2, 105);
                pst.setString(3, "Pune");
                pst.setInt(4, 2000);
                pst.setLong(5, System.currentTimeMillis());

                int rows = pst.executeUpdate();

                if (rows > 0) {
                    System.out.println("✅ Data inserted successfully!");
                }

                // ===============================
                // FETCH DATA
                // ===============================
                String selectSQL = "SELECT * FROM violations";
                PreparedStatement pst2 = con.prepareStatement(selectSQL);
                ResultSet rs = pst2.executeQuery();

                System.out.println("\n📊 Data from Database:");
                while (rs.next()) {
                    System.out.println(
                            rs.getString("vehicle_id") + " | " +
                                    rs.getDouble("speed") + " | " +
                                    rs.getString("zone") + " | " +
                                    rs.getInt("fine")
                    );
                }

            } catch (Exception e) {
                System.out.println("❌ Error: " + e.getMessage());
            }

        } else {
            System.out.println("❌ CONNECTION FAILED");
        }
    }
}