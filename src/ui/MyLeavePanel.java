package src.ui;

import src.dao.LeaveRequestDAO;
import src.model.LeaveRequest;
import src.model.Person;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MyLeavePanel extends JPanel {

    private final LeaveRequestDAO dao = new LeaveRequestDAO();
    private final Person me;
    private final MyLeaveTable model = new MyLeaveTable();
    private final JTable table = new JTable(model);

    public MyLeavePanel(Person me) {
        this.me = me;

        setLayout(new BorderLayout(10,10));
        add(new JScrollPane(table),BorderLayout.CENTER);

        JButton req = new JButton("Request Leave");
        req.addActionListener(e -> requestLeave());
        add(req,BorderLayout.SOUTH);

        model.reload();
    }

    /* ---------- handler ---------- */
    private void requestLeave() {
        try {
            LocalDate start = LocalDate.parse(
                    JOptionPane.showInputDialog(this,"Start (YYYY-MM-DD):"));
            LocalDate end   = LocalDate.parse(
                    JOptionPane.showInputDialog(this,"End   (YYYY-MM-DD):"));
            String why = JOptionPane.showInputDialog(this,"Reason:");
            dao.create(new LeaveRequest(0, me.getId(),start,end,why, "PENDING"));
            model.reload();
        } catch (Exception ignored) {}
    }

    /* ---------- table model ---------- */
    private class MyLeaveTable extends AbstractTableModel {
        private final String[] cols = {"From","To","Reason","Status"};
        private final List<LeaveRequest> data = new ArrayList<>();

        void reload() {
            try { data.clear(); data.addAll(dao.findByEmployee(me.getId())); }
            catch (Exception ex){ ex.printStackTrace(); }
            fireTableDataChanged();
        }

        @Override public int getRowCount(){ return data.size(); }
        @Override public int getColumnCount(){ return cols.length; }
        @Override public String getColumnName(int c){ return cols[c]; }

        @Override public Object getValueAt(int r,int c){
            LeaveRequest l=data.get(r);
            return switch(c){
                case 0 -> l.getStartDate();
                case 1 -> l.getEndDate();
                case 2 -> l.getReason();
                case 3 -> l.getStatus();
                default -> "";
            };
        }
    }
}
