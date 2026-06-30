package src.dao;

import src.model.LeaveRequest;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LeaveRequestDAO {

    /* SQL */
    private static final String INSERT = """
        INSERT INTO leave_requests
              (employee_id,start_date,end_date,reason,status)
        VALUES (?,?,?,?,?)
    """;
    private static final String UPDATE = """
        UPDATE leave_requests SET
              employee_id=?, start_date=?, end_date=?, reason=?, status=?
        WHERE id=?
    """;
    private static final String DELETE = "DELETE FROM leave_requests WHERE id=?";
    private static final String FIND_ID =
            "SELECT * FROM leave_requests WHERE id=?";
    private static final String FIND_EMP =
            "SELECT * FROM leave_requests WHERE employee_id=?";
    private static final String FIND_ALL =
            "SELECT * FROM leave_requests";

    /* mapper */
    private LeaveRequest map(ResultSet rs) throws SQLException {
        return new LeaveRequest(
                rs.getInt("id"),
                rs.getInt("employee_id"),
                rs.getDate("start_date").toLocalDate(),
                rs.getDate("end_date").toLocalDate(),
                rs.getString("reason"),
                rs.getString("status")
        );
    }

    public int create(LeaveRequest lr) throws SQLException {
        try(Connection c=DBHelper.getConnection();
            PreparedStatement ps=c.prepareStatement(
                    INSERT,Statement.RETURN_GENERATED_KEYS)){
            ps.setInt(1,lr.getEmployeeId());
            ps.setDate(2,Date.valueOf(lr.getStartDate()));
            ps.setDate(3,Date.valueOf(lr.getEndDate()));
            ps.setString(4,lr.getReason());
            ps.setString(5,lr.getStatus());
            ps.executeUpdate();
            ResultSet k=ps.getGeneratedKeys();
            if(k.next()) return k.getInt(1);
            throw new SQLException("No id generated");
        }
    }

    public void update(LeaveRequest lr) throws SQLException {
        try(Connection c=DBHelper.getConnection();
            PreparedStatement ps=c.prepareStatement(UPDATE)){
            ps.setInt(1,lr.getEmployeeId());
            ps.setDate(2,Date.valueOf(lr.getStartDate()));
            ps.setDate(3,Date.valueOf(lr.getEndDate()));
            ps.setString(4,lr.getReason());
            ps.setString(5,lr.getStatus());
            ps.setInt(6,lr.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        try(Connection c=DBHelper.getConnection();
            PreparedStatement ps=c.prepareStatement(DELETE)){
            ps.setInt(1,id); ps.executeUpdate();
        }
    }

    public Optional<LeaveRequest> findById(int id)
            throws SQLException {
        try(Connection c=DBHelper.getConnection();
            PreparedStatement ps=c.prepareStatement(FIND_ID)){
            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();
            return rs.next()?Optional.of(map(rs)):Optional.empty();
        }
    }

    public List<LeaveRequest> findByEmployee(int emp)
            throws SQLException {
        try(Connection c=DBHelper.getConnection();
            PreparedStatement ps=c.prepareStatement(FIND_EMP)){
            ps.setInt(1,emp);
            ResultSet rs=ps.executeQuery();
            List<LeaveRequest> list=new ArrayList<>();
            while(rs.next()) list.add(map(rs));
            return list;
        }
    }

    public List<LeaveRequest> findAll() throws SQLException {
        try(Connection c=DBHelper.getConnection();
            PreparedStatement ps=c.prepareStatement(FIND_ALL);
            ResultSet rs=ps.executeQuery()){
            List<LeaveRequest> list=new ArrayList<>();
            while(rs.next()) list.add(map(rs));
            return list;
        }
    }
}
