package src.ui;

import src.dao.AttendanceDAO;
import src.model.Attendance;
import src.ui.AttendanceDaoTableModel;

import javax.swing.*;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.time.LocalDateTime;
import java.util.Optional;

public class AttendancePanel extends JPanel {

    private final AttendanceDAO dao = new AttendanceDAO();
    private final AttendanceDaoTableModel model = new AttendanceDaoTableModel(dao);
    private final JTable table = new JTable(model);

    public AttendancePanel() {
        setLayout(new BorderLayout(10, 10));

        table.setRowSorter(new TableRowSorter<>(model));
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEADING));
        JButton checkIn  = new JButton("Check-In");
        JButton checkOut = new JButton("Check-Out");
        JButton delete   = new JButton("Delete");

        checkIn.addActionListener(e -> onCheckIn());
        checkOut.addActionListener(e -> onCheckOut());
        delete.addActionListener(e -> onDelete());

        buttons.add(checkIn); buttons.add(checkOut); buttons.add(delete);
        add(buttons, BorderLayout.SOUTH);

        model.reload();               // initial fetch
    }

    /* ---------- handlers ---------- */
    private void onCheckIn() {
        String empStr = JOptionPane.showInputDialog(this, "Employee ID?");
        if (empStr == null || empStr.isBlank()) return;
        try {
            int empId = Integer.parseInt(empStr.trim());
            dao.create(new Attendance(0, empId,
                    LocalDateTime.now(),
                    null));          // checkout is initially null
            model.reload();
        } catch (Exception ex) { /* silently ignore bad input */ }
    }

    private void onCheckOut() {
        int view = table.getSelectedRow(); if (view == -1) return;
        Optional<Attendance> opt = model.get(table.convertRowIndexToModel(view));
        opt.ifPresent(att -> {
            if (att.getCheckOut() != null) {
                JOptionPane.showMessageDialog(this, "Already checked-out");
                return;
            }
            att.setCheckOut(LocalDateTime.now());
            try { dao.update(att); model.reload(); }
            catch (Exception ignored) { }
        });
    }

    private void onDelete() {
        int view = table.getSelectedRow(); if (view == -1) return;
        model.get(table.convertRowIndexToModel(view))
                .ifPresent(att -> { try { dao.delete(att.getId()); } catch (Exception ignored) {} });
        model.reload();
    }
}