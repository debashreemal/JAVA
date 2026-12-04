package com.techforge.jdbc;
import java.sql.*;

public class VehicleDAO {

    public void displayAll() {

        String sql = "SELECT Vehicle_id, Brand, Chais_number, Total_challans, "
                   + "Challan_category, Challan_category_amount, Total_amount, "
                   + "Vehicle_owner_name, Vehicle_owner_mobile_no "
                   + "FROM Car_challan_details ORDER BY Vehicle_id";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // Header: 9 columns = 9 placeholders
            System.out.printf("%-12s %-15s %-18s %-15s %-20s %-25s %-12s %-25s %-15s%n",
                    "VEHICLE_ID", "BRAND", "CHASSIS_NO", "TOTAL_CHALLANS",
                    "CHALLAN_CATEGORY", "CATEGORY_AMOUNT", "TOTAL_AMOUNT",
                    "OWNER_NAME", "OWNER_MOBILE");

            // Rows: read all 9 columns
            while (rs.next()) {
                System.out.printf("%-12d %-15s %-18s %-15d %-20s %-25s %-12s %-25s %-15s%n",
                        rs.getInt("Vehicle_id"),
                        rs.getString("Brand"),
                        rs.getString("Chais_number"),
                        rs.getInt("Total_challans"),
                        rs.getString("Challan_category"),
                        rs.getBigDecimal("Challan_category_amount"),
                        rs.getBigDecimal("Total_amount"),
                        rs.getString("Vehicle_owner_name"),
                        rs.getString("Vehicle_owner_mobile_no"));
            }

        } catch (SQLException e) {
            VehicleDAO.error(e);
        }
    }

    private static void error(SQLException e) {
        System.err.println("Error: " + e.getMessage());
        System.err.println("SQL State: " + e.getSQLState());
        System.err.println("Error Code: " + e.getErrorCode());
    }

    public void add(int Vehicle_id, String Brand, int Chais_number, int Total_challans, String Challan_category, int Challan_category_amount, int Total_amount, String Vehicle_owner_name, int Vehicle_owner_mobile_no) {

        String sql = "INSERT INTO Car_challan_details(Vehicle_id, Brand, Chais_number, Total_challans, Challan_category, Challan_category_amount, Total_amount, Vehicle_owner_name, Vehicle_owner_mobile_no) 
                    VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection c = DBConnection.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);) {
            ps.setInt(1,Vehicle id);
            ps.setInt(2,Vehicle id);
            ps.setInt(1,Vehicle id);
            ps.setInt(1,Vehicle id);
            ps.setInt(1,Vehicle id);
            ps.setInt(1,Vehicle id);
            ps.setInt(1,Vehicle id);

        } catch (SQLException e) {
            VehicleDAO.error(e);
        }
    }

    private static void error(SQLException e) {
        System.err.println("Error: " + e.getMessage());
        System.err.println("SQL State: " + e.getSQLState());
        System.err.println("Error Code: " + e.getErrorCode());
    }
}