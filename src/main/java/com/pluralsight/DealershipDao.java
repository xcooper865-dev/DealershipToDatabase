package com.pluralsight;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DealershipDao {
    private final DataSource dataSource;

    public DealershipDao (DataSource dataSource){this.dataSource = dataSource;}
    public Dealership getDealershipByID(int id) throws Exception{
        String sql = "SELECT dealershipId, name, address, phone FROM dealership WHERE dealershipId = ?";
        try(Connection connection = dataSource.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1,id);
            try(ResultSet resultSet = preparedStatement.executeQuery()){
                if (resultSet.next()) {
                    return new Dealership(resultSet.getInt("dealershipID"), resultSet.getString("name"), resultSet.getString("address"), resultSet.getString("phone"));
                }else {
                    return null;
                }
            }
        }
    }
}
