package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection{
   public static final String URL = "jdbc:mysql://localhost:3306/jdbc_practice";
   public static final String USERID ="jdbc_user";
   public static final String PASSWORD = "12345";

   public static Connection getConnection() throws SQLException {
       return DriverManager.getConnection(URL,USERID,PASSWORD);
   }
}

class Test {
    static void main(String[] args) {
        try(Connection connection = DbConnection.getConnection()){
            System.out.println("Database Connected Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}