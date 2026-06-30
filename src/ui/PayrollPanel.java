package src.ui;

import src.dao.AttendanceDAO;
import src.dao.EmployeeDAO;
import src.model.Attendance;
import src.model.Employee;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;

public class PayrollPanel extends JPanel {

    private final EmployeeDAO empDao     = new EmployeeDAO();
    private final AttendanceDAO attDao   = new AttendanceDAO();
    private final PayrollTableModel model= new PayrollTableModel();

    public PayrollPanel() {
        setLayout(new BorderLayout(10,10));
        JTable table = new JTable(model);
        add(new JScrollPane(table),BorderLayout.CENTER);

        JButton run = new JButton("Re-calculate");
        run.addActionListener(e -> model.recalculate());
        add(run,BorderLayout.SOUTH);

        model.recalculate();
    }

    /* ---------- table model ---------- */
    private class PayrollTableModel extends AbstractTableModel {
        private final String[] cols = {"EmpID","Name","Hours","Gross","Deduction","Net"};
        private final List<Row> data = new ArrayList<>();

        record Row(int id,String name,double hrs,
                   double gross,double ded,double net){}

        void recalculate() {
            data.clear();
            try {
                List<Employee> emps = empDao.findAll();
                YearMonth ym = YearMonth.now();

                for (Employee e : emps) {
                    LocalDate start = ym.atDay(1);
                    LocalDate end   = ym.atEndOfMonth();

                    /* attendance this month */
                    List<Attendance> all = attDao.findByEmployee(e.getId());
                    double hours = all.stream()
                            .filter(a -> {
                                if (a.getCheckOut() == null) return false;
                                LocalDate d = a.getCheckIn().toLocalDate();
                                return !d.isBefore(start) && !d.isAfter(end);
                            })
                            .mapToDouble(Attendance::workedHours)
                            .sum();


                    double gross = e.getHourlyRate() * hours;
                    double ded   = e.getDeduction();
                    double net   = gross - ded;
                    data.add(new Row(e.getId(),e.getName(),hours,gross,ded,net));
                }
            } catch (Exception ex){ ex.printStackTrace(); }
            fireTableDataChanged();
        }

        @Override public int getRowCount(){ return data.size(); }
        @Override public int getColumnCount(){ return cols.length; }
        @Override public String getColumnName(int c){ return cols[c]; }

        @Override public Object getValueAt(int r,int c){
            Row row=data.get(r);
            return switch(c){
                case 0->row.id();   case 1->row.name();    case 2->row.hrs();
                case 3->row.gross();case 4->row.ded();     case 5->row.net();
                default->"";
            };
        }
    }
}
