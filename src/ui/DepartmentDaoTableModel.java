
package src.ui;

import src.dao.DepartmentDAO;
import src.model.Department;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

class DepartmentDaoTableModel extends AbstractTableModel {

    private final String[] cols={"ID","Name"};
    private final DepartmentDAO dao;
    private final List<Department> data=new ArrayList<>();

    DepartmentDaoTableModel(DepartmentDAO dao){ this.dao=dao; }

    void reload(){
        try{ data.clear(); data.addAll(dao.findAll()); fireTableDataChanged(); }
        catch(Exception ex){ ex.printStackTrace(); }
    }

    Department get(int r){ return data.get(r); }

    @Override public int getRowCount(){ return data.size(); }
    @Override public int getColumnCount(){ return cols.length; }
    @Override public String getColumnName(int c){ return cols[c]; }

    @Override public Object getValueAt(int r,int c){
        Department d=data.get(r);
        return c==0?d.getId():d.getName();
    }
}
