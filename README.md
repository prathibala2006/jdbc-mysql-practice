# JDBC MySQL Practice

A hands-on learning repository covering **Java Database Connectivity (JDBC)** using Java 8 and MySQL.

This repository contains practical exercises, SQL scripts, and Java programs designed to understand JDBC concepts through real-world coding tasks.

## Technologies Used

- Java 8
- JDBC
- MySQL
- Maven
- IntelliJ IDEA
- Git & GitHub

## Project Structure

```text
jdbc-mysql-practice/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── example/
│                   ├── connection/
│                   ├── crud/
│                   ├── preparedstatement/
│                   ├── callablestatement/
│                   ├── cursors/
│                   ├── batchprocessing/
│                   ├── transactions/
│                   ├── metadata/
│                   └── rowset/
│
├── sql/
│   ├── database.sql
│   ├── procedures.sql
│   └── functions.sql
│
├── pom.xml
├── .gitignore
└── README.md
```

## Learning Roadmap

### 1. JDBC Fundamentals and CRUD Operations
- JDBC architecture and database connectivity
- DriverManager and Connection
- Creating and dropping tables
- Statement interface
- Dynamic input using Scanner
- Dynamic SQL using String.format()
- INSERT, SELECT, UPDATE and DELETE operations

### 2. PreparedStatement and SQL Security
- Statement vs PreparedStatement
- PreparedStatement lifecycle
- Parameter binding
- SQL injection attacks
- Secure database operations

### 3. CallableStatement and Stored Procedures
- Stored procedures
- IN, OUT and INOUT parameters
- Stored functions
- CallableStatement
- Working with MySQL cursors
- Processing stored procedure result sets

### 4. Batch Processing and Data Types
- Batch updates
- executeUpdate()
- executeQuery()
- execute()
- executeBatch()
- java.util.Date vs java.sql.Date
- BLOB and CLOB

### 5. Connection Management
- DriverManager vs DataSource
- Connection pooling
- Properties files
- JDBC resource management
- try-with-resources

### 6. Transaction Management
- Commit and rollback
- Savepoints
- ACID properties
- Concurrency problems
- Transaction isolation levels

### 7. JDBC Metadata
- DatabaseMetaData
- ResultSetMetaData
- ParameterMetaData

### 8. Advanced JDBC Concepts
- ResultSet types and navigation
- ResultSet holdability
- RowSet and its types
- RowId
- Fetch size and maximum rows
- CSV and Excel integration

### 9. JDBC Mini Projects
- Employee Management System
- Banking Management System

## Database Setup

Create the practice database in MySQL:

```sql
CREATE DATABASE jdbc_practice;

USE jdbc_practice;
```

Create the employee table:

```sql
CREATE TABLE employee (
    emp_id INT PRIMARY KEY AUTO_INCREMENT,
    emp_name VARCHAR(100) NOT NULL,
    department VARCHAR(50),
    salary DECIMAL(10,2),
    joining_date DATE
);
```

## JDBC Configuration

Update the database connection details in your local configuration.

```java
String URL = "jdbc:mysql://localhost:3306/jdbc_practice";
String USERID = "your_username";
String PASSWORD = "your_password";
```

Never commit actual database credentials to GitHub.

## Learning Approach

Every topic is practiced through:

1. Understanding the concept.
2. Writing Java programs.
3. Executing SQL queries.
4. Testing different scenarios.
5. Handling exceptions and debugging.
6. Improving coding standards.
7. Committing completed tasks to GitHub.

## Progress

- [x] GitHub repository initialized
- [x] JDBC project structure started
- [x] MySQL database connection implementation
- [ ] Dynamic employee insertion using Statement
- [ ] Employee retrieval using ResultSet
- [ ] Employee update and deletion
- [ ] PreparedStatement CRUD
- [ ] SQL injection prevention
- [ ] CallableStatement and cursors
- [ ] Batch processing
- [ ] Transaction management
- [ ] JDBC metadata
- [ ] Advanced JDBC
- [ ] JDBC mini projects

## Author

**Prathibala P**

GitHub: [prathibala2006](https://github.com/prathibala2006)

---

*Learning JDBC through consistent hands-on practice with Java 8 and MySQL.*
