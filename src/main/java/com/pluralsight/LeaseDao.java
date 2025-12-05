package com.pluralsight;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class LeaseDao {

    private final DataSource dataSource;

    public LeaseDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public boolean saveLeaseContract(LeaseContract contract) throws Exception {
        // SQL to insert a lease contract into the leaseContract table
        String sql = "INSERT INTO leaseContract(vin, customerName, customerPhone, leaseDate, expectedEndValue, leaseFee) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            // Use getVehicleSold() from Contract/LeaseContract to access the Vehicle object
            preparedStatement.setString(1, contract.getVehicleSold().getVin());
            preparedStatement.setString(2, contract.getName());
            preparedStatement.setString(3, contract.getPhone());
            preparedStatement.setString(4, contract.getDate());
            preparedStatement.setDouble(5, contract.getExpectedEndValue());
            preparedStatement.setDouble(6, contract.getLeaseFee());

            // Execute insert, returns true if exactly one row was affected
            return preparedStatement.executeUpdate() == 1;
        }
    }
}
