package fraud;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;
import java.sql.*;

public class FraudSystem {

    // ===============================
    // MODEL
    // ===============================
    public static class Transaction {
        public String userId;
        public double amount;
        public String location;
        public long timestamp;

        public Transaction(String userId, double amount, String location, long timestamp) {
            this.userId = userId;
            this.amount = amount;
            this.location = location;
            this.timestamp = timestamp;
        }
    }

    public static class FraudRecord {
        public String userId;
        public double amount;
        public String location;
        public long timestamp;
        public boolean isFraud;

        public FraudRecord(String userId, double amount, String location, long timestamp, boolean isFraud) {
            this.userId = userId;
            this.amount = amount;
            this.location = location;
            this.timestamp = timestamp;
            this.isFraud = isFraud;
        }

        @Override
        public String toString() {
            return userId + " | ₹" + amount + " | " + location + " | Fraud: " + isFraud;
        }
    }

    // ===============================
    // RULES
    // ===============================
    public static class FraudRules {
        public static Predicate<Transaction> fraudCheck =
                tx -> tx.amount > 50000 || tx.location.equalsIgnoreCase("Unknown");
    }

    // ===============================
    // SAVE
    // ===============================
    public static void saveToDB(FraudRecord record) {
        try {
            Connection con = DBConnection.getConnection();
            if (con == null) return;

            String sql = "INSERT INTO transactions(user_id, amount, location, timestamp, is_fraud) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, record.userId);
            pst.setDouble(2, record.amount);
            pst.setString(3, record.location);
            pst.setLong(4, record.timestamp);
            pst.setBoolean(5, record.isFraud);

            pst.executeUpdate();

        } catch (Exception e) {
            System.out.println("Insert Error: " + e.getMessage());
        }
    }

    // ===============================
    // FETCH ALL
    // ===============================
    public static Object[][] getAllTransactions() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM transactions";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            List<Object[]> list = new ArrayList<>();

            while (rs.next()) {
                list.add(new Object[]{
                        rs.getInt("id"),
                        rs.getString("user_id"),
                        rs.getDouble("amount"),
                        rs.getString("location"),
                        rs.getBoolean("is_fraud")
                });
            }

            return list.toArray(new Object[0][]);

        } catch (Exception e) {
            return new Object[0][0];
        }
    }

    // ===============================
    // SEARCH USER
    // ===============================
    public static Object[][] searchUser(String userId) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM transactions WHERE user_id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, userId);

            ResultSet rs = pst.executeQuery();
            List<Object[]> list = new ArrayList<>();

            while (rs.next()) {
                list.add(new Object[]{
                        rs.getInt("id"),
                        rs.getDouble("amount"),
                        rs.getString("location"),
                        rs.getBoolean("is_fraud")
                });
            }

            return list.toArray(new Object[0][]);

        } catch (Exception e) {
            return new Object[0][0];
        }
    }

    // ===============================
    // STATS
    // ===============================
    public static String getStats() {
        try {
            Connection con = DBConnection.getConnection();

            String total = "SELECT COUNT(*) FROM transactions";
            String fraud = "SELECT COUNT(*) FROM transactions WHERE is_fraud=1";

            PreparedStatement p1 = con.prepareStatement(total);
            PreparedStatement p2 = con.prepareStatement(fraud);

            ResultSet r1 = p1.executeQuery();
            ResultSet r2 = p2.executeQuery();

            r1.next();
            r2.next();

            int totalCount = r1.getInt(1);
            int fraudCount = r2.getInt(1);

            return "Total Transactions: " + totalCount +
                    "\nFraud Cases: " + fraudCount;

        } catch (Exception e) {
            return "Error fetching stats";
        }
    }
}
