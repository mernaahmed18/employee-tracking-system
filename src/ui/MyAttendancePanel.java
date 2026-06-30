package src.ui;

import src.dao.AttendanceDAO;
import src.model.Attendance;
import src.model.Person;

import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class MyAttendancePanel extends JPanel {

    private final AttendanceDAO dao = new AttendanceDAO();
    private final Person        me;
    private final MyAttTableModel model = new MyAttTableModel();
    private final JTable table   = new JTable(model);
    private final JButton toggle = new JButton();          // one dynamic button

    public MyAttendancePanel(Person me) {
        this.me = me;

        setLayout(new BorderLayout(10, 10));
        add(new JScrollPane(table), BorderLayout.CENTER);

        /* ---- single button panel ---- */
        JPanel btn = new JPanel();
        btn.add(toggle);
        add(btn, BorderLayout.SOUTH);

        toggle.addActionListener(e -> onToggle());

        model.reload();          // will also set initial caption
    }

    /* ---------- button behaviour ---------- */
    private void onToggle() {
        try {
            Optional<Attendance> open = latestOpenShift();
            if (open.isEmpty()) {
                /* start a new shift */
                dao.create(new Attendance(
                        0,
                        me.getId(),
                        LocalDateTime.now(),
                        null));       // checkout initially null
            } else {
                /* close existing shift */
                Attendance a = open.get();
                a.setCheckOut(LocalDateTime.now());
                dao.update(a);
            }
        } catch (Exception ignored) { }

        model.reload();          // refresh table + button caption
    }

    private Optional<Attendance> latestOpenShift() throws Exception {
        return dao.findByEmployee(me.getId()).stream()
                .filter(a -> a.getCheckOut() == null)
                .max(Comparator.comparing(Attendance::getCheckIn));
    }

    private void updateButtonCaption() {
        try {
            toggle.setText(latestOpenShift().isPresent() ? "Check-Out"
                    : "Check-In");
        } catch (Exception ex) { toggle.setText("Check-In"); }
    }

    /* ---------- table model ---------- */
    private class MyAttTableModel extends AbstractTableModel {

        private final String[] cols = {"Check-In", "Check-Out", "Hours"};
        private final List<Attendance> data = new ArrayList<>();
        private final DateTimeFormatter fmt =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        void reload() {
            try {
                data.clear();
                data.addAll(dao.findByEmployee(me.getId()));
            } catch (Exception ex) { ex.printStackTrace(); }
            fireTableDataChanged();
            updateButtonCaption();          // keep button in sync
        }

        @Override public int getRowCount()      { return data.size(); }
        @Override public int getColumnCount()   { return cols.length; }
        @Override public String getColumnName(int c) { return cols[c]; }

        @Override public Object getValueAt(int r, int c) {
            Attendance a = data.get(r);
            return switch (c) {
                case 0 -> fmt.format(a.getCheckIn());
                case 1 -> a.getCheckOut() != null ? fmt.format(a.getCheckOut()) : "N/A";
                case 2 -> a.getCheckOut() != null ? (Duration.between(a.getCheckIn(), a.getCheckOut()).toMinutes() / 60.0) : 0.0;
                default -> "";
            };
        }
    }
}
