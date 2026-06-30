package src.ui;

import src.dao.EmployeeDAO;
import src.dao.DepartmentDAO;
import src.model.Employee;

import javax.swing.*;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.sql.SQLException;

public class EmployeeListPanel extends JPanel {

    private final EmployeeDAO    empDao  = new EmployeeDAO();
    private final DepartmentDAO  deptDao = new DepartmentDAO();

    private final EmployeeDaoTableModel model = new EmployeeDaoTableModel(empDao, deptDao);
    private final JTable table = new JTable(model);

    public EmployeeListPanel() {
        setLayout(new BorderLayout(10, 10));

        table.setRowSorter(new TableRowSorter<>(model));
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEADING));
        JButton add    = new JButton("Add");
        JButton edit   = new JButton("Edit");
        JButton delete = new JButton("Delete");

        add.addActionListener(e -> {
            try {
                onAdd();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });
        edit.addActionListener(e -> {
            try {
                onEdit();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });
        delete.addActionListener(e -> onDelete());

        buttons.add(add); buttons.add(edit); buttons.add(delete);
        add(buttons, BorderLayout.SOUTH);

        model.reload();                       // initial fetch
    }

    /* ---------- handlers ---------- */
    private void onAdd() throws SQLException {
        EmployeeDialog dlg = new EmployeeDialog(deptDao.findAll());
        if (dlg.showDialog(getParent())) {
            try { empDao.create(dlg.toEmployee(0)); } catch (Exception ignored) {}
            model.reload();
        }
    }

    private void onEdit() throws SQLException {
        int view = table.getSelectedRow(); if (view == -1) return;
        Employee emp = model.get(table.convertRowIndexToModel(view));
        EmployeeDialog dlg = new EmployeeDialog(deptDao.findAll(), emp);
        if (dlg.showDialog(getParent())) {
            try { empDao.update(dlg.toEmployee(emp.getId())); } catch (Exception ignored) {}
            model.reload();
        }
    }

    private void onDelete() {
        int view = table.getSelectedRow(); if (view == -1) return;
        Employee emp = model.get(table.convertRowIndexToModel(view));
        if (JOptionPane.showConfirmDialog(this,
                "Delete employee "+emp.getName()+"?","Delete",
                JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION) {
            try { empDao.delete(emp.getId()); } catch (Exception ignored) {}
            model.reload();
        }
    }
}
