package src.dao;

import src.model.Employee;
import src.model.HR;
import src.model.Person;

import java.sql.*;

public class AuthService {

    /** returns the user if creds match, else null */
    public static Person login(String u, String p) {
        try (Connection conn= DBHelper.getConnection()){
            String sql = "SELECT * FROM employees WHERE username = ? AND password = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, u);
            stmt.setString(2, p);
            ResultSet rs = stmt.executeQuery();

            if (!rs.next())
                return null;

            int id = rs.getInt("id");
            String username = rs.getString("username");
            String password = rs.getString("password");
            String name = rs.getString("name");
            String role = rs.getString("role");
            int dept_id = rs.getInt("dept_id");
            double hourlyRate = rs.getDouble("hourly_rate");
            int deduction = rs.getInt("deduction");

            if(role.equals("a"))
                return new HR(id, username, password, name);
            else
                return new Employee(id, username, password, name, dept_id, hourlyRate, deduction);

        } catch(SQLException ex) {
            ex.printStackTrace();
        }
        return null;
    }
}

