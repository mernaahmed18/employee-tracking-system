
package src.ui;

import src.dao.LeaveRequestDAO;
import src.model.LeaveRequest;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LeaveDaoTableModel extends AbstractTableModel {

    private final String[] cols = {"ID","EmpID","From","To","Reason","Status"};
    private final LeaveRequestDAO dao;
    private final List<LeaveRequest> data = new ArrayList<>();

    public LeaveDaoTableModel(LeaveRequestDAO dao){ this.dao = dao; }

    public void reload(){
        try { data.clear(); data.addAll(dao.findAll()); fireTableDataChanged(); }
        catch (Exception ex){ ex.printStackTrace(); }
    }

    public Optional<LeaveRequest> get(int r){ return r<0||r>=data.size()?Optional.empty():Optional.of(data.get(r)); }

    @Override public int getRowCount(){ return data.size(); }
    @Override public int getColumnCount(){ return cols.length; }
    @Override public String getColumnName(int c){ return cols[c]; }

    @Override public Object getValueAt(int r,int c){
        LeaveRequest l=data.get(r);
        return switch(c){
            case 0->l.getId();       case 1->l.getEmployeeId();
            case 2->l.getStartDate();case 3->l.getEndDate();
            case 4->l.getReason();   case 5->l.getStatus();
            default -> "";
        };
    }
}
