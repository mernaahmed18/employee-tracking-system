package src.dao;

import src.model.Attendance;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AttendanceDAO {

    /* SQL */
    private static final String INSERT = """
        INSERT INTO attendance
              (employee_id,check_in,check_out)
        VALUES (?,?,?)
    """;
    private static final String UPDATE = """
        UPDATE attendance SET
              employee_id=?, check_in=?, check_out=?
        WHERE id=?
    """;
    private static final String DELETE = "DELETE FROM attendance WHERE id=?";
    private static final String FIND_ID =
            "SELECT * FROM attendance WHERE id=?";
    private static final String FIND_ALL =
            "SELECT * FROM attendance";
    private static final String FIND_EMP =
            "SELECT * FROM attendance WHERE employee_id=?";
    private static final String FIND_EMP_DATE = """
        SELECT * FROM attendance
        WHERE employee_id=? AND DATE(check_in)=?
    """;

    /* mapper */
    private Attendance map(ResultSet rs) throws SQLException {
        Timestamp outTs = rs.getTimestamp("check_out");
        LocalDateTime outDt = outTs != null ? outTs.toLocalDateTime() : null;
        return new Attendance(
                rs.getInt("id"),
                rs.getInt("employee_id"),
                rs.getTimestamp("check_in").toLocalDateTime(),
                outDt
        );
    }

    public int create(Attendance a) throws SQLException {
        try (Connection c = DBHelper.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     INSERT, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt   (1, a.getEmployeeId());
            ps.setTimestamp(2, Timestamp.valueOf(a.getCheckIn()));
            if (a.getCheckOut() != null) {
                ps.setTimestamp(3, Timestamp.valueOf(a.getCheckOut()));
            } else {
                ps.setNull(3, Types.TIMESTAMP);
            }

            ps.executeUpdate();
            ResultSet k = ps.getGeneratedKeys();
            if (k.next()) return k.getInt(1);
            throw new SQLException("No id generated");
        }
    }

    public void update(Attendance a) throws SQLException {
        try(Connection c=DBHelper.getConnection();
            PreparedStatement ps=c.prepareStatement(UPDATE)){
            ps.setInt(1,a.getEmployeeId());
            ps.setTimestamp(2,Timestamp.valueOf(a.getCheckIn()));
            if (a.getCheckOut() != null) {
                ps.setTimestamp(3, Timestamp.valueOf(a.getCheckOut()));
            } else {
                ps.setNull(3, Types.TIMESTAMP);
            }
            ps.setInt(4,a.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        try(Connection c=DBHelper.getConnection();
            PreparedStatement ps=c.prepareStatement(DELETE)){
            ps.setInt(1,id); ps.executeUpdate();
        }
    }

    public Optional<Attendance> findById(int id)
            throws SQLException {
        try(Connection c=DBHelper.getConnection();
            PreparedStatement ps=c.prepareStatement(FIND_ID)){
            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();
            return rs.next()?Optional.of(map(rs)):Optional.empty();
        }
    }

    public List<Attendance> findByEmployee(int empId)
            throws SQLException {
        try(Connection c=DBHelper.getConnection();
            PreparedStatement ps=c.prepareStatement(FIND_EMP)){
            ps.setInt(1,empId);
            ResultSet rs=ps.executeQuery();
            List<Attendance> list=new ArrayList<>();
            while(rs.next()) list.add(map(rs));
            return list;
        }
    }

    public List<Attendance> findByEmployeeAndDate(int emp,
                                                            LocalDate day)
            throws SQLException {
        try(Connection c=DBHelper.getConnection();
            PreparedStatement ps=c.prepareStatement(FIND_EMP_DATE)){
            ps.setInt(1,emp);
            ps.setDate(2,Date.valueOf(day));
            ResultSet rs=ps.executeQuery();
            List<Attendance> list=new ArrayList<>();
            while(rs.next()) list.add(map(rs));
            return list;
        }
    }

    public List<Attendance> findAll() throws SQLException {
        try(Connection c=DBHelper.getConnection();
            PreparedStatement ps=c.prepareStatement(FIND_ALL);
            ResultSet rs=ps.executeQuery()){
            List<Attendance> list=new ArrayList<>();
            while(rs.next()) list.add(map(rs));
            return list;
        }
    }
}
