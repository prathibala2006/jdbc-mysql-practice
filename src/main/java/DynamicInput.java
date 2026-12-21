import com.example.DbConnection;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

class DynamicInput {

    public int insertData(
            Connection connection,
            String name,
            String department,
            double salary)
            throws SQLException {
        if (connection == null) throw new IllegalArgumentException("Connection i empty");

        String query = String.format(
                "INSERT INTO employee (emp_name, department, salary) " +
                        "VALUES ('%s', '%s', %.2f)",
                name, department, salary
        );

        try (Statement statement = connection.createStatement()) {
            return statement.executeUpdate(query);

        }

    }


}

class Test {
    static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in);
             Connection connection = DbConnection.getConnection()
        ) {
            System.out.println("Enter EmployeeName : ");
            String name = scanner.next();

            System.out.println("Enter Department :");
            String Department = scanner.next();

            System.out.println("Enter Salary :");
            double salary = scanner.nextDouble();

            DynamicInput input = new DynamicInput();
            int row = input.insertData(connection, name, Department, salary);

            System.out.println("Row Inserted :" + row);

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }
}

