package com.pluralsight;

import javax.sql.DataSource;

public class Main {
    public static void main(String[] args) {
        DataSource dataSource = DataSourceFactory.getDataSource();

        // pass the datasource to UserInterface/DAOs
        UserInterface ui = new UserInterface(dataSource);
        ui.display();

        }
    }
