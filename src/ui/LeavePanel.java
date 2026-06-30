package src.ui;

import src.dao.LeaveRequestDAO;
import src.model.LeaveRequest;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class LeavePanel extends JPanel {

    private final LeaveRequestDAO dao = new LeaveRequestDAO();
    private final LeaveDaoTableModel model = new LeaveDaoTableModel(dao);
    private final JTable table = new JTable(model);

    public LeavePanel() {
        setLayout(new BorderLayout(10,10));
        add(new JScrollPane(table),BorderLayout.CENTER);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEADING));
        JButton req =     new JButton("Request");
        JButton approve = new JButton("Approve");
        JButton reject  = new JButton("Reject");
        JButton del     = new JButton("Delete");
        btns.add(req);btns.add(approve);btns.add(reject);btns.add(del);
        add(btns,BorderLayout.SOUTH);

        req.addActionListener(e -> onRequest());
        approve.addActionListener(e -> onStatus("APPROVED"));
        reject.addActionListener(e -> onStatus("REJECTED"));
        del.addActionListener(e -> onDelete());

        model.reload();
    }

    private void onRequest() {
        try {
            int emp   = Integer.parseInt(JOptionPane.showInputDialog(this,"Employee ID:"));
            LocalDate s = LocalDate.parse(JOptionPane.showInputDialog(this,"Start (YYYY-MM-DD):"));
            LocalDate e = LocalDate.parse(JOptionPane.showInputDialog(this,"End   (YYYY-MM-DD):"));
            String why = JOptionPane.showInputDialog(this,"Reason:");
            dao.create(new LeaveRequest(0, emp,s,e,why, "PENDING"));
            model.reload();
        } catch (Exception ignored) {}
    }
    private void onStatus(String status) {
        int view = table.getSelectedRow(); if (view==-1) return;
        model.get(table.convertRowIndexToModel(view)).ifPresent(lr -> {
            lr.setStatus(status);
            try { dao.update(lr); } catch (Exception ignored) {}
            model.reload();
        });
    }
    private void onDelete() {
        int view = table.getSelectedRow(); if (view==-1) return;
        model.get(table.convertRowIndexToModel(view)).ifPresent(lr -> {
            try { dao.delete(lr.getId()); } catch (Exception ignored) {}
            model.reload();
        });
    }
}
