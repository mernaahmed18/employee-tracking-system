
package src.ui;

import src.dao.AttendanceDAO;
import src.model.Attendance;

import javax.swing.table.AbstractTableModel;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AttendanceDaoTableModel extends AbstractTableModel {

    private final String[] cols = { "ID","EmpID","Check-In","Check-Out" };
    private final AttendanceDAO dao;
    private final List<Attendance> data = new ArrayList<>();
    private final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public AttendanceDaoTableModel(AttendanceDAO dao){ this.dao = dao; }

    public void reload() {
        try { data.clear(); data.addAll(dao.findAll()); fireTableDataChanged(); }
        catch (Exception ex) { ex.printStackTrace(); }
    }

    public Optional<Attendance> get(int row){ return row<0||row>=data.size()?Optional.empty():Optional.of(data.get(row)); }

    @Override public int getRowCount(){ return data.size(); }
    @Override public int getColumnCount(){ return cols.length; }
    @Override public String getColumnName(int c){ return cols[c]; }

    @Override public Object getValueAt(int r,int c){
        Attendance a = data.get(r);
        return switch(c){
            case 0 -> a.getId();
            case 1 -> a.getEmployeeId();
            case 2 -> fmt.format(a.getCheckIn());
            case 3 -> a.getCheckOut() != null ? fmt.format(a.getCheckOut()) : "N/A";
            default -> "";
        };
    }
}
