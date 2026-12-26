package com.example;

import java.sql.*;
import java.util.Scanner;

public class PreparedStatementPractices {

    public int insertEmployee(Connection connection, String name, String department, double salary, Date joiningDate)
            throws SQLException {

        if (
                connection == null ||
                        name == null || name.isBlank() ||
                        department == null || department.isBlank() ||
                        joiningDate == null || salary <= 0

        )
            throw new IllegalArgumentException("Invalid argument :");

        String query = "INSERT INTO employee (emp_name, department, salary, joining_date) " +
                "VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, name);
            statement.setString(2, department);
            statement.setDouble(3, salary);
            statement.setDate(4, joiningDate);
            return statement.executeUpdate();
        }
    }

    public void retrieveAllEmployees(Connection connection)
            throws SQLException {
        if (connection == null)
            throw new IllegalArgumentException();

        String query = "select * from employee ";

        try (

                PreparedStatement statement = connection.prepareStatement(query);
                ResultSet resultSet = statement.executeQuery();
        ) {
            if (!resultSet.next()) {
                System.out.println("No Employee Found :");
            }
            while (resultSet.next()) {

                System.out.println(resultSet.getInt("emp_id"));
                System.out.println(resultSet.getString("emp_name"));
                System.out.println(resultSet.getString("department"));
                System.out.println(resultSet.getDouble("salary"));
                System.out.println(resultSet.getDate("joining_date"));
                System.out.println();
            }
        }

    }

    public void retrieveEmployeeById(Connection connection, int id)
            throws SQLException {

        if (connection == null || id <= 0)
            throw new IllegalArgumentException(" Invalid Argument  :");

        String query = "select * " +
                "from employee " +
                "where emp_id = ?";
        try (
                PreparedStatement statement = connection.prepareStatement(query);
        ) {
            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery();
            ) {



                    if (resultSet.next()) {
                        System.out.println("Employee ID: " + resultSet.getInt("emp_id"));
                        System.out.println("Name: " + resultSet.getString("emp_name"));
                        System.out.println("Department: " + resultSet.getString("department"));
                        System.out.println("Salary: " + resultSet.getDouble("salary"));
                        System.out.println("Joining Date: " + resultSet.getDate("joining_date"));
                    } else {
                        System.out.println("No Employee Found : ");
                    }



            }

        }

    }

    public void retrieveEmployeeByDepartment(Connection connection ,String department)
        throws SQLException {
        if(connection == null || department == null)
            throw new IllegalArgumentException("Invalid Argument :");
        String query =
                "select * " +
                        "from employee " +
                        "where department = ?";
        try(PreparedStatement preparedStatement = connection.prepareStatement(query))
        {
            preparedStatement.setString(1,department.toLowerCase());

            try(ResultSet resultSet = preparedStatement.executeQuery()){

                boolean found = false ;

                while (resultSet.next()){
                    found = true;
                    System.out.println();
                    System.out.println(resultSet.getString("emp_name"));
                    System.out.println(resultSet.getString("department"));
                    System.out.println();
                }
                if(!found){
                    System.out.println("No Employee Found for Department : "+department);
                }



            }
        }

    }

    public int updateEmployeeSalary(Connection connection, int emp_ID, double newSalary
    )throws  SQLException{
        if(connection == null || emp_ID<= 0 || newSalary <=0)
            throw  new IllegalArgumentException("Invalid Argument :");

        String query =
                "update employee " +
                        "Set salary = ? " +
                        "where emp_id = ?";


        try(PreparedStatement statement = connection.prepareStatement(query)){
            statement.setInt(1,emp_ID);
            statement.setDouble(2,newSalary);
            return statement.executeUpdate();
        }

    }

    public int deleteEmployeeById(Connection connection ,int emp_id)
        throws SQLException {
        if(connection == null || emp_id <=0)
            throw new IllegalArgumentException("Invalid Argument :");

        String query =
                "Delete from employee " +
                        "where emp_id = ?";

        try(PreparedStatement statement = connection.prepareStatement(query)){
            statement.setInt(1,emp_id);
           return statement.executeUpdate();
        }
    }
}


    class TestInsertEmployee {
        static void main(String[] args) throws SQLException {
            try (
                    Scanner scanner = new Scanner(System.in);
                    Connection connection = DbConnection.getConnection();
            ) {
                System.out.println("Enter the name :  ");
                String name = scanner.next();

                System.out.println("Enter the Department :");
                String department = scanner.next();

                System.out.println("enter the Salary :");
                double salary = scanner.nextDouble();

                Date joiningDate = new Date(System.currentTimeMillis());

                PreparedStatementPractices statementPractices = new PreparedStatementPractices();

                if (statementPractices.insertEmployee(connection, name.toUpperCase(), department.toUpperCase(), salary, joiningDate) == 0) {
                    System.out.println(" No data is inserted :");
                } else {
                    System.out.println(" Data were Inserted :" +
                            "name :" + name + "\n"
                            + "Department :" + department + "\n"
                            + "Salary :" + salary + "\n" +
                            "joiningDate :" + joiningDate.toString()
                    );
                }

            }
        }
    }

    class TestRetrieveAllEmployees {
        static void main(String[] args) throws SQLException {
            try (Connection connection = DbConnection.getConnection()) {

                PreparedStatementPractices practices = new PreparedStatementPractices();
                practices.retrieveAllEmployees(connection);

            }
        }
    }

    class TestRetrieveByIdEmployee{
        static void main(String[] args) throws  SQLException {
            try(Scanner scanner = new Scanner(System.in)){
                System.out.println("Enter the Id for Retrieve :");
                int id = scanner.nextInt();
                try(Connection connection = DbConnection.getConnection()){
                    PreparedStatementPractices statementPractices =
                            new PreparedStatementPractices();
                    statementPractices.retrieveEmployeeById(connection,id);
                }

            }
        }
    }

    class TestRetrieveByDepartment{
        static void main(String[] args)
                throws SQLException
        {
            try(Scanner scanner = new Scanner(System.in)){
                System.out.println("Enter the Department : ");
                String department = scanner.next();
                try(Connection connection = DbConnection.getConnection()){
                    PreparedStatementPractices practices =
                            new PreparedStatementPractices();
                    practices.retrieveEmployeeByDepartment(connection,department.toLowerCase());

                }
            }
        }
    }

    class TestUpdateEmployeeSalary{

        static void main(String[] args) throws  SQLException {
            try(Scanner scanner = new Scanner(System.in)){
                int id = scanner.nextInt();
                double newSalary = scanner.nextDouble();

                try(Connection connection = DbConnection.getConnection()){
                    PreparedStatementPractices practices = new
                            PreparedStatementPractices();
                  int row =  practices.updateEmployeeSalary(connection,id,newSalary);

                  if(row == 0){
                      System.out.println("Amount is not Update For Id :" +id);
                  }
                  else {
                      System.out.println("Amount is update for ID : + " + id);
                  }
                }
            }
        }
    }

    class TestDeleteEmployeeByID{
        static void main(String[] args)
                throws SQLException
        {
            try(Scanner scanner = new Scanner(System.in)){
                int id = scanner.nextInt();
                try(Connection connection=  DbConnection.getConnection()){
                    PreparedStatementPractices practices = new
                            PreparedStatementPractices();
                   int row =  practices.deleteEmployeeById(connection,id);

                   if(row == 0)
                       System.out.println("No Employee Found for id  : "+id);
                   else
                       System.out.println("Employee is Deleted Id : " + id );
                }
            }
        }

    }



    /*
        emp_id int AI PK
    emp_name varchar(100)
    department varchar(50)
    salary decimal(10,2)
    joining_date date

     */
