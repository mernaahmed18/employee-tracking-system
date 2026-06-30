package src.dao;

import src.model.Department;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DepartmentDAO {

    private static final String INSERT = "INSERT INTO department(name) VALUES(?)";
    private static final String UPDATE = "UPDATE department SET name=? WHERE id=?";
    private static final String DELETE = "DELETE FROM department WHERE id=?";
    private static final String FIND_ID = "SELECT * FROM department WHERE id=?";
    private static final String FIND_ALL = "SELECT * FROM department";

    private Department map(ResultSet rs) throws SQLException {
        return new Department(rs.getInt("id"), rs.getString("name"));
    }

    public int create(Department d) throws SQLException {
        try (Connection c=DBHelper.getConnection();
             PreparedStatement ps=c.prepareStatement(INSERT,Statement.RETURN_GENERATED_KEYS)){
            ps.setString(1,d.getName());
            ps.executeUpdate();
            ResultSet k=ps.getGeneratedKeys();
            if(k.next()) return k.getInt(1);
            throw new SQLException("No id");
        }
    }
    public void update(Department d) throws SQLException {
        try(Connection c=DBHelper.getConnection();
            PreparedStatement ps=c.prepareStatement(UPDATE)){
            ps.setString(1,d.getName());
            ps.setInt(2,d.getId());
            ps.executeUpdate();
        }
    }
    public void delete(int id) throws SQLException {
        try(Connection c=DBHelper.getConnection();
            PreparedStatement ps=c.prepareStatement(DELETE)){
            ps.setInt(1,id); ps.executeUpdate();
        }
    }
    public Department findById(int id)throws SQLException{
        try(Connection c=DBHelper.getConnection();
            PreparedStatement ps=c.prepareStatement(FIND_ID)){
            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();
            return rs.next()? map(rs):null;
        }
    }
    public List<Department> findAll() throws SQLException{
        try(Connection c=DBHelper.getConnection();
            PreparedStatement ps=c.prepareStatement(FIND_ALL);
            ResultSet rs=ps.executeQuery()){
            List<Department> l=new ArrayList<>();
            while(rs.next()) l.add(map(rs));
            return l;
        }
    }
}