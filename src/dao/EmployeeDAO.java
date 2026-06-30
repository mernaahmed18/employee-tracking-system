
package src.dao;

import src.model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmployeeDAO {

    /* ---------- SQL snippets ---------- */
    private static final String INSERT = """
        INSERT INTO employees
              (name,password,role,username,dept_id,hourly_rate,deduction)
        VALUES (?,?,?,?,?,?,?)
    """;
    private static final String UPDATE = """
        UPDATE employees SET
              name=?,password=?,role=?,username=?,
              dept_id=?,hourly_rate=?,deduction=?
        WHERE id=?
    """;
    private static final String DELETE = "DELETE FROM employees WHERE id=?";
    private static final String FIND_ID =
            "SELECT * FROM employees WHERE id=?";
    private static final String FIND_USER =
            "SELECT * FROM employees WHERE username=?";
    private static final String FIND_ALL =
            "SELECT * FROM employees";

    /* ---------- helpers ---------- */

    private Employee map(ResultSet rs) throws SQLException {

        return new Employee(
                rs.getInt("id"),
                rs.getString("username"),
                rs.getString("password"),
                rs.getString("name"),
                rs.getInt("dept_id"),
                rs.getDouble("hourly_rate"),
                rs.getInt("deduction")
        );
    }


    public int create(Employee e) throws SQLException {
        try (Connection c = DBHelper.getConnection();
             PreparedStatement ps =
                     c.prepareStatement(INSERT, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, e.getName());
            ps.setString(2, e.getPassword());
            ps.setString(3, e.getRole() == Employee.Role.ADMIN ? "a" : "e");
            ps.setString(4, e.getUsername());
            if (e.getDept_id() == 0) ps.setNull(5, Types.INTEGER);
            else                    ps.setInt (5, e.getDept_id());
            ps.setDouble(6, e.getHourlyRate());
            ps.setInt(7, e.getDeduction());

            ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) {
                int id = keys.getInt(1);
                return id;
            }
            throw new SQLException("No ID obtained.");
        }
    }

    public void update(Employee e) throws SQLException {
        try (Connection c = DBHelper.getConnection();
             PreparedStatement ps = c.prepareStatement(UPDATE)) {

            ps.setString(1, e.getName());
            ps.setString(2, e.getPassword());
            ps.setString(3, e.getRole() == Employee.Role.ADMIN ? "a" : "e");
            ps.setString(4, e.getUsername());
            if (e.getDept_id() == 0) ps.setNull(5, Types.INTEGER);
            else                    ps.setInt (5, e.getDept_id());
            ps.setDouble(6, e.getHourlyRate());
            ps.setInt(7, e.getDeduction());
            ps.setInt(8, e.getId());

            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        try (Connection c = DBHelper.getConnection();
             PreparedStatement ps = c.prepareStatement(DELETE)) {
            ps.setInt(1,id);
            ps.executeUpdate();
        }
    }

    public Employee findById(int id) throws SQLException {
        try (Connection c = DBHelper.getConnection();
             PreparedStatement ps = c.prepareStatement(FIND_ID)) {
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? map(rs) : null;
        }
    }

    public Employee findByUsername(String u) throws SQLException{
        try (Connection c = DBHelper.getConnection();
             PreparedStatement ps = c.prepareStatement(FIND_USER)) {
            ps.setString(1,u);
            ResultSet rs = ps.executeQuery();
            return rs.next() ? map(rs) : null;
        }
    }

    public List<Employee> findAll() throws SQLException {
        try (Connection c = DBHelper.getConnection();
             PreparedStatement ps = c.prepareStatement(FIND_ALL);
             ResultSet rs = ps.executeQuery()) {
            List<Employee> list = new ArrayList<>();
            while (rs.next()) list.add(map(rs));
            return list;
        }
    }
}
