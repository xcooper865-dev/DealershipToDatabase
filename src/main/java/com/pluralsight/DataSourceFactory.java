package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;
import org.apache.commons.dbcp2.DataSourceConnectionFactory;

public class DataSourceFactory {

    private static final String URL = "jdbc:mysql://localhost:3306/cardealershipdatabase";
    private static final String Username = "Root";
    private static final String Password = "Omarxai1$";

    private static BasicDataSource dataSource;

    public static BasicDataSource getDataSource(){
        if (dataSource == null){
            dataSource = new BasicDataSource();
            dataSource.setUrl(URL);
            dataSource.setUsername(Username);
            dataSource.setPassword(Password);
            dataSource.setDriverClassName("com.mysql.cj.jdbc.Driver");
            dataSource.setInitialSize(2);
            dataSource.setMaxTotal(10);
            dataSource.setMinIdle(1);
            dataSource.setMaxIdle(5);
        }
        return dataSource;
    }
}
