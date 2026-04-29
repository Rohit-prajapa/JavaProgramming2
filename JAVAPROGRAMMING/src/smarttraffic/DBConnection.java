package smarttraffic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DBConnection {

    // Database Details
    private static final String URL =
            "jdbc:mysql://localhost:3306/smarttraffic_db";

    private static final String USER = "root";
    private static final String PASSWORD = "admin@123";

    // Get Connection
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =
                    DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Database Connected Successfully!");

            return con;

        } catch (Exception e) {
            System.out.println("Connection Failed!");
            e.printStackTrace();
            return null;
        }
    }

    // Insert Vehicle Event
    public static void saveVehicleEvent(
            String vehicleId,
            double speed,
            String zone,
            boolean emergency
    ) {
        try {
            Connection con = getConnection();

            String sql =
                    "INSERT INTO vehicle_events(vehicle_id,speed,zone,is_emergency_vehicle) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, vehicleId);
            ps.setDouble(2, speed);
            ps.setString(3, zone);
            ps.setBoolean(4, emergency);

            ps.executeUpdate();

            System.out.println("Vehicle Event Saved!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Insert Violation Record
    public static void saveViolation(
            String vehicleId,
            double speed,
            String zone,
            int fine
    ) {
        try {
            Connection con = getConnection();

            String sql =
                    "INSERT INTO violation_records(vehicle_id,speed,zone,fine) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, vehicleId);
            ps.setDouble(2, speed);
            ps.setString(3, zone);
            ps.setInt(4, fine);

            ps.executeUpdate();

            System.out.println("Violation Saved!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Show Total Fine
    public static void showTotalFine() {
        try {
            Connection con = getConnection();

            String sql =
                    "SELECT SUM(fine) AS total FROM violation_records";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Total Fine = ₹" + rs.getInt("total"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Show All Violations
    public static void showViolations() {
        try {
            Connection con = getConnection();

            String sql =
                    "SELECT * FROM violation_records";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getString("vehicle_id") + " | " +
                                rs.getDouble("speed") + " | " +
                                rs.getString("zone") + " | ₹" +
                                rs.getInt("fine")
                );
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}