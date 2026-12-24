package com.example;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class PreparedStatementPractices {
    public int insertEmployee(
            Connection connection,
            String name,
            String department,
            double salary,
            Date joiningDate
    ) throws SQLException{

        if(
                connection == null ||
                        name == null || name.isBlank() ||
                        department ==null || department.isBlank() ||
                        joiningDate == null || salary <=0

        )
            throw  new IllegalArgumentException("Invalid argument :");

        String query = "INSERT INTO employee (emp_name, department, salary, joining_date) " +
                "VALUES (?, ?, ?, ?)";
        try(PreparedStatement statement = connection.prepareStatement(query)){
            statement.setString(1,name);
            statement.setString(2,department);
            statement.setDouble(3,salary);
            statement.setDate(4,joiningDate);
            return statement.executeUpdate();
        }
    }

}

class TestInsertEmployee {
    static void main(String[] args)  throws  SQLException{
        try(
                Scanner scanner = new Scanner(System.in);
                Connection connection = DbConnection.getConnection();
                ){
            System.out.println("Enter the name :  ");
            String name = scanner.next();

            System.out.println("Enter the Department :");
            String department = scanner.next();

            System.out.println("enter the Salary :");
            double salary = scanner.nextDouble();

            Date joiningDate = new Date(System.currentTimeMillis());

            PreparedStatementPractices statementPractices = new PreparedStatementPractices();

            if(statementPractices.insertEmployee(connection,name.toUpperCase(),department.toUpperCase(),salary,joiningDate) == 0){
                System.out.println(" No data is inserted :");
            }
            else {
                System.out.println(" Data were Inserted :" +
                        "name :" +name +"\n"
                        +"Department :" + department +"\n"
                        +"Salary :" + salary  +"\n" +
                        "joiningDate :" + joiningDate.toString()
                );
            }

        }
    }
}
