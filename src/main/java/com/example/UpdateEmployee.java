package com.example;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class UpdateEmployee {

    public int updateSalary(Connection connection, int empId, double salary)
            throws SQLException {


        if (connection == null || empId <= 0 || salary <= 0)
            throw new IllegalArgumentException("Invalid Argument :");

        String query = String.format(
                "UPDATE employee SET salary = %.2f WHERE emp_id = %d",
                salary, empId
        );

        try (Statement statement = connection.createStatement()) {

            return statement.executeUpdate(query);
        }
    }

    public int deleteEmployee(Connection connection , int empId)
        throws SQLException {
        if(connection == null || empId <=0 )
            throw  new IllegalArgumentException("Invalid Argument: ");

        String query = String.format(
                "DELETE FROM employee WHERE emp_id = %d",
                empId
        );

        try(Statement statement = connection.createStatement()){

            return statement.executeUpdate(query);
        }

    }

}

class TestUpdateSalary{
    static void main(String[] args) throws  SQLException{
        try(Connection connection = DbConnection.getConnection()){

            RetrieveEmployee employee = new RetrieveEmployee() ;
            int id = 1;

            System.out.println("Current Employee Salary : ");
            employee.searchById(connection,id);

            System.out.println();

            UpdateEmployee updateEmployee = new UpdateEmployee();

            double salary = 30000;

                    updateEmployee.updateSalary(connection,id,salary);
            System.out.println("Salary is Updated :");

            employee.searchById(connection,id);


        }catch (Exception e ) {
            e.printStackTrace();
        }
    }
}

class TestDeleteEmployee {
    static void main(String[] args) {
        try(Connection connection = DbConnection.getConnection()){
            int id = 1;
            UpdateEmployee employee = new UpdateEmployee();
            if( employee.deleteEmployee(connection,id) == 0){
                System.out.println("No Found No Deleted ID" +id);
            }
            else {
                System.out.println("Id is Deleted :" +  id);
            }


        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}

