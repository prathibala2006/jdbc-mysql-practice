package com.example;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class RetrieveEmployee {

    public void displayALlDetails(Connection connection)
            throws SQLException {
        if (connection == null) throw new IllegalArgumentException("Invalid Connection :");

        String query = "select * from employee";

        try (
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(query);
        ) {

            while (resultSet.next()) {


                System.out.println(resultSet.getInt("emp_id"));
                System.out.println(resultSet.getString("emp_name"));
                System.out.println(resultSet.getString("department"));
                System.out.println(resultSet.getDouble("salary"));
                System.out.println(resultSet.getString("joining_date"));

                System.out.println("-------------------------------");
            }
        }
    }

    public void searchById(Connection connection, int id)
            throws SQLException {

        if (connection == null || id <= 0) throw new IllegalArgumentException("invalid argument :");

        String query = String.format(
                "SELECT * FROM employee WHERE emp_id = %d",
                id
        );

        try (
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(query);

        ) {

            if (!resultSet.next()) {
                System.out.println("No Employee found  for ID : " + id);
            } else {

                System.out.println("Employee  found for ID \n" );
                System.out.println(resultSet.getInt("emp_id"));
                System.out.println(resultSet.getString("emp_name"));
                System.out.println(resultSet.getString("department"));
                System.out.println(resultSet.getDouble("salary"));
                System.out.println(resultSet.getDate("joining_date"));

            }
        }
    }

    public void searchByDepartment(Connection connection , String department)
        throws  SQLException {
        if(connection == null || department == null)
            throw new IllegalArgumentException("Invalid Argument: ");

        String query = String.format("select * from employee where department = '%s'",department);
        try(
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(query);
                ){

            boolean found = false;
            while (resultSet.next()){

                found = true;

                System.out.println(resultSet.getInt("emp_id"));
                System.out.println(resultSet.getString("emp_name"));
                System.out.println(resultSet.getString("department"));
                System.out.println(resultSet.getDouble("salary"));
                System.out.println(resultSet.getDate("joining_date"));
                System.out.println();
            }
            if(!found)
                System.out.println("No result found for Department :" + department);
        }
    }
}


class TestRetrieveEmployee {
    static void main(String[] args) {
        try (Connection connection = DbConnection.getConnection()) {

            RetrieveEmployee employee = new RetrieveEmployee();

            employee.displayALlDetails(connection);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

class TestSearchById{
    static void main(String[] args) {
        try(Connection connection = DbConnection.getConnection()){
            RetrieveEmployee employee = new RetrieveEmployee();
            employee.searchById(connection,1);

        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}

class TestSearchByDepartment{
    static void main(String[] args)
    throws SQLException{

        try(    Scanner scanner = new Scanner(System.in);
                Connection connection = DbConnection.getConnection();
                ){

            System.out.println("Enter the Department For Search :");
            String department = scanner.next();
            RetrieveEmployee employee = new RetrieveEmployee();
            employee.searchByDepartment(connection,department);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



/*
CREATE TABLE employee (
    emp_id INT PRIMARY KEY AUTO_INCREMENT,
    emp_name VARCHAR(100) NOT NULL,
    department VARCHAR(50),
    salary DECIMAL(10,2),
    joining_date DATE
);
 */

