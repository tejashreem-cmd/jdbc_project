package org.example;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDemo {
    public static void main(String[] args) {
        System.out.println("Program starts...");

        try{
            DataSource ds = DBConfig.getConnection();
            Connection connection = ds.getConnection();
            System.out.println("Connected to database successfully");
        }
        catch(SQLException e){
            e.printStackTrace();
            System.out.println("Connection failed");
        }
        System.out.println("Program ends...");
    }
}
