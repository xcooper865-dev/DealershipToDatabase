package com.pluralsight;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleDao {
    private final DataSource dataSource;

    public VehicleDao(DataSource dataSource) { this.dataSource = dataSource; }

    public List<Vehicle> getAllVehicles() throws SQLException {
        String query = "SELECT vin, make, model, year, color, price, dealershipID, sold FROM vehicles";
        List<Vehicle> list = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public Vehicle getByVin(String vin) throws SQLException {
        String sql = "SELECT vin, make, model, year, color, price, dealershipID, sold FROM vehicles WHERE vin = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, vin);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapRow(rs) : null;
            }
        }
    }

    public List<Vehicle> findByPriceRange(double min, double max) throws SQLException {
        String sql = "SELECT vin, make, model, year, color, price, dealershipID, sold FROM vehicles WHERE price BETWEEN ? AND ?";
        List<Vehicle> list = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, min);
            ps.setDouble(2, max);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        }
        return list;
    }

    public boolean addVehicle(Vehicle v) throws SQLException {
        String sql = "INSERT INTO vehicles(vin, make, model, year, color, price, dealershipID, sold) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, v.getVin());
            ps.setString(2, v.getMake());
            ps.setString(3, v.getModel());
            ps.setInt(4, v.getYear());
            ps.setString(5, v.getColor());
            ps.setDouble(6, v.getPrice());
            ps.setInt(7, v.getDealershipId());
            ps.setBoolean(8, v.isSold());
            return ps.executeUpdate() == 1;
        }
    }

    public boolean removeVehicle(String vin) throws SQLException {
        String sql = "DELETE FROM vehicles WHERE vin = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, vin);
            return ps.executeUpdate() == 1;
        }
    }

    private Vehicle mapRow(ResultSet rs) throws SQLException {
        return new Vehicle(
                rs.getString("vin"),
                rs.getString("make"),
                rs.getString("model"),
                rs.getInt("year"),
                rs.getString("color"),
                rs.getDouble("price"),
                rs.getInt("dealershipID"),
                rs.getBoolean("sold")
        );
    }
}
