package src.ui;

import src.dao.DepartmentDAO;
import src.model.Department;

import javax.swing.*;
import java.awt.*;

public class DepartmentPanel extends JPanel {

    private final DepartmentDAO dao = new DepartmentDAO();
    private final DepartmentDaoTableModel model = new DepartmentDaoTableModel(dao);
    private final JTable table = new JTable(model);

    public DepartmentPanel() {
        setLayout(new BorderLayout(10,10));
        add(new JScrollPane(table),BorderLayout.CENTER);

        JPanel btns=new JPanel(new FlowLayout(FlowLayout.LEADING));
        JButton add=new JButton("Add"), edit=new JButton("Edit"), del=new JButton("Delete");
        btns.add(add); btns.add(edit); btns.add(del); add(btns,BorderLayout.SOUTH);

        add.addActionListener(e->onAdd());
        edit.addActionListener(e->onEdit());
        del.addActionListener(e->onDelete());

        model.reload();
    }

    private void onAdd(){
        String name = JOptionPane.showInputDialog(this,"Department name:");
        if(name==null||name.isBlank()) return;
        try{ dao.create(new Department(0, name.trim())); }catch(Exception ignored){}
        model.reload();
    }

    private void onEdit(){
        int view=table.getSelectedRow(); if(view==-1) return;
        Department d = model.get(table.convertRowIndexToModel(view));
        String name = JOptionPane.showInputDialog(this,"New name:",d.getName());
        if(name==null||name.isBlank()) return;
        d.setName(name.trim());
        try{ dao.update(d); }catch(Exception ignored){}
        model.reload();
    }

    private void onDelete(){
        int view=table.getSelectedRow(); if(view==-1) return;
        Department d = model.get(table.convertRowIndexToModel(view));
        if(JOptionPane.showConfirmDialog(this,"Delete "+d.getName()+"?","Delete",
                JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){
            try{ dao.delete(d.getId()); }catch(Exception ignored){}
            model.reload();
        }
    }
}
