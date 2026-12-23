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

    public int updateEmployeeName(Connection connection , int empId, String newName)
        throws SQLException {
        if(connection == null || empId <= 0 || newName == null || newName.trim().isBlank())
            throw  new IllegalArgumentException("Invalid Argument :");

        String query = String.format(
         "update employee set emp_name = '%s' where emp_id = %d",
                newName,empId
        );

        try(Statement statement = connection.createStatement()){
            return statement.executeUpdate(query);
        }
    }

    public int updateDepartment(Connection connection , int empId , String department )
            throws  SQLException
    {
        if(connection == null || empId <= 0 || department == null || department.trim().isBlank())
            throw  new IllegalArgumentException("Invalid Argument :");

        String query = String.format(
                "UPDATE employee SET department = '%s' WHERE emp_id = %d",
                department, empId
        );
        try(Statement statement = connection.createStatement()){
            return statement.executeUpdate(query);
        }

    }

    public int updateEmployeeDetails(
            Connection connection,
            int empId,
            String newName,
            String department,
            double salary
    ) throws SQLException {

        if (connection == null || empId <= 0 ||
                newName == null || newName.isBlank() ||
                department == null || department.isBlank() ||
                salary <= 0) {

            throw new IllegalArgumentException("Invalid Argument");
        }

        String query = String.format(
                "UPDATE employee SET emp_name = '%s', department = '%s', salary = %.2f WHERE emp_id = %d",
                newName, department, salary, empId
        );

        try (Statement statement = connection.createStatement()) {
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

class TestUpdateName {
    static void main(String[] args) throws  SQLException {
        try(
                Scanner scanner = new Scanner(System.in);
                Connection connection = DbConnection.getConnection();
        ){
            System.out.println("Enter the Id for UpdateName ");
            int  id = scanner.nextInt();
            System.out.println("Enter the NewName for Update  :");
            String newName = scanner.next();
            UpdateEmployee employee = new UpdateEmployee();
           if(employee.updateEmployeeName(connection,id,newName) == 0 ){
               System.out.println("Invalid Id :");
           }
           else {
               System.out.println("Name is Updated :");
           }


        }
    }
}

class TestUpdateDepartment{
    static void main(String[] args) throws  SQLException {
        try(
                Scanner scanner = new Scanner(System.in);
                Connection connection = DbConnection.getConnection();

                ){

            System.out.println("Enter the ID UpdateDepartment :");
            int id = scanner.nextInt();
            System.out.println("Enter the Department for Update :");
            String department = scanner.next();
            UpdateEmployee employee = new UpdateEmployee();
           if(employee.updateDepartment(connection,id,department) == 0){
               System.out.println(" Invalid Id :");
           }else {
               System.out.println("Department is Updated :"+ department);
           }
        }
    }
}

class TestUpdateEmployeeDetails {

    public static void main(String[] args) {

        try (
                Scanner scanner = new Scanner(System.in);
                Connection connection = DbConnection.getConnection()
        ) {

            System.out.println("Enter Employee ID:");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Enter New Name:");
            String name = scanner.nextLine();

            System.out.println("Enter New Department:");
            String department = scanner.nextLine();

            System.out.println("Enter New Salary:");
            double salary = scanner.nextDouble();

            UpdateEmployee employee = new UpdateEmployee();

            int rows = employee.updateEmployeeDetails(
                    connection, id, name, department, salary
            );

            if (rows == 0) {
                System.out.println("Employee ID not found.");
            } else {
                System.out.println("Employee details updated successfully.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

