package src.dao;

import java.sql.*;

public class DBHelper {
    static final String URL="jdbc:mysql://localhost:33061/employee_system"; //change as needed
    static final String USER="root"; // change as needed
    static final String PASS="password"; // change as needed

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
