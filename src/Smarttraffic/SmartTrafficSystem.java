package Smarttraffic;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class SmartTrafficSystem {

    // ===============================
    // Data Model
    // ===============================
    public static class VehicleEvent {
        public String vehicleId;
        public double speed;
        public String zone;
        public boolean isEmergencyVehicle;
        public long timestamp;

        public VehicleEvent(String vehicleId, double speed, String zone,
                            boolean isEmergencyVehicle, long timestamp) {
            this.vehicleId = vehicleId;
            this.speed = speed;
            this.zone = zone;
            this.isEmergencyVehicle = isEmergencyVehicle;
            this.timestamp = timestamp;
        }
    }

    public static class ViolationRecord {
        public String vehicleId;
        public double speed;
        public String zone;
        public int fine;
        public long timestamp;

        public ViolationRecord(String vehicleId, double speed, String zone, int fine, long timestamp) {
            this.vehicleId = vehicleId;
            this.speed = speed;
            this.zone = zone;
            this.fine = fine;
            this.timestamp = timestamp;
        }

        @Override
        public String toString() {
            return "Vehicle: " + vehicleId +
                    " | Speed: " + speed +
                    " | Zone: " + zone +
                    " | Fine: ₹" + fine;
        }
    }

    // ===============================
    // Rules Engine
    // ===============================
    public static class TrafficRules {

        public static Predicate<VehicleEvent> violationFilter =
                event -> event.speed > 80 && !event.isEmergencyVehicle;

        public static Function<Double, Integer> fineCalculator = speed -> {
            if (speed > 120) return 5000;
            else if (speed > 100) return 2000;
            else return 1000;
        };
    }

    // ===============================
    // Save to DB (returns boolean)
    // ===============================
    public static boolean saveViolationToDB(ViolationRecord violation) {
        try {
            Connection con = TestDB.getConnection();

            if (con == null) {
                return false;
            }

            String sql = "INSERT INTO violations(vehicle_id, speed, zone, fine, timestamp) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, violation.vehicleId);
            pst.setDouble(2, violation.speed);
            pst.setString(3, violation.zone);
            pst.setInt(4, violation.fine);
            pst.setLong(5, violation.timestamp);

            pst.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("❌ DB Error: " + e.getMessage());
            return false;
        }
    }
}