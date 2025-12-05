package com.pluralsight;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class SalesDao {
    private final DataSource dataSource;
    public SalesDao(DataSource dataSource){this.dataSource = dataSource;}


    public boolean saveSalesContract(SalesContract contract) throws Exception{
        String sql ="INSERT INTO salesContract(vin, customerName, customerPhone, saleDate, salePrice) VALUES (?, ?, ?, ?, ?)";

        try(Connection connection =dataSource.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setString(1,contract.getVehicleSold().getVin());
            preparedStatement.setString(2,contract.getName());
            preparedStatement.setString(3,contract.getPhone());
            preparedStatement.setString(4,contract.getDate());
            preparedStatement.setDouble(5,contract.getTotalPrice());
            return preparedStatement.executeUpdate()==1;
        }
    }
}
