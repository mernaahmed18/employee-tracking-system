package src.ui;

import src.dao.AttendanceDAO;
import src.dao.EmployeeDAO;
import src.model.Attendance;
import src.model.Employee;
import src.model.Person;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

public class MyPayrollPanel extends JPanel {

    private final AttendanceDAO attDao = new AttendanceDAO();
    private final EmployeeDAO   empDao = new EmployeeDAO();
    private final Person me;
    private final PayTableModel model = new PayTableModel();
    private final JTable table = new JTable(model);

    public MyPayrollPanel(Person me) {
        this.me = me;
        setLayout(new BorderLayout(10,10));
        add(new JScrollPane(table),BorderLayout.CENTER);

        JButton refresh = new JButton("Refresh");
        refresh.addActionListener(e -> model.reload());
        add(refresh,BorderLayout.SOUTH);

        model.reload();
    }

    /* ---------- table model ---------- */
    private class PayTableModel extends AbstractTableModel {
        private final String[] cols = {"Month","Hours","Gross","Deduction","Net"};
        private Object[][] row = new Object[1][cols.length];

        void reload() {
            try {
                Employee e = empDao.findById(me.getId());
                YearMonth ym = YearMonth.now();
                LocalDate start = ym.atDay(1);
                LocalDate end   = ym.atEndOfMonth();

                /* attendance this month */
                List<Attendance> all = attDao.findByEmployee(me.getId());
                double hours = all.stream()
                        .filter(a -> {
                            LocalDate d = a.getCheckIn().toLocalDate();
                            return !d.isBefore(start) && !d.isAfter(end);
                        })
                        .mapToDouble(Attendance::workedHours)
                        .sum();

                double gross = e.getHourlyRate() * hours;
                double ded   = e.getDeduction();
                double net   = gross- ded;

                row[0] = new Object[]{ ym, hours, gross, ded, net };
            } catch (Exception ex){ ex.printStackTrace(); }

            fireTableDataChanged();
        }

        @Override public int getRowCount(){ return 1; }
        @Override public int getColumnCount(){ return cols.length; }
        @Override public String getColumnName(int c){ return cols[c]; }
        @Override public Object getValueAt(int r,int c){ return row[0][c]; }
    }
}
