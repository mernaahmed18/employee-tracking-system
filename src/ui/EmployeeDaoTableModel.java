
package src.ui;

import src.dao.EmployeeDAO;
import src.dao.DepartmentDAO;
import src.model.Employee;
import src.model.Person;

import javax.swing.table.AbstractTableModel;
import java.util.*;

public class EmployeeDaoTableModel extends AbstractTableModel {

    private final String[] cols = {"ID","Username","Name","Department","Rate"};
    private final EmployeeDAO empDao;
    private final DepartmentDAO deptDao;
    private final List<Employee> data = new ArrayList<>();
    private Map<Integer,String> deptNames = Map.of();

    public EmployeeDaoTableModel(EmployeeDAO eDao, DepartmentDAO dDao){
        this.empDao  = eDao;
        this.deptDao = dDao;
    }

    void reload(){
        try {
            data.clear(); data.addAll(empDao.findAll());
            deptNames = deptDao.findAll().stream()
                    .collect(java.util.stream.Collectors.toMap(
                            d -> d.getId(), d -> d.getName()));
            fireTableDataChanged();
        } catch (Exception ex){ ex.printStackTrace(); }
    }

    Employee get(int row){ return data.get(row); }

    /* ----- TableModel ----- */
    public int getRowCount(){ return data.size(); }
    public int getColumnCount(){ return cols.length; }
    public String getColumnName(int c){ return cols[c]; }

    public Object getValueAt(int r,int c){
        Employee e=data.get(r);
        return switch(c){
            case 0 -> e.getId();
            case 1 -> e.getUsername();
            case 2 -> e.getName();
            case 3 -> deptNames.getOrDefault(e.getDept_id(),"-");
            case 4 -> e.getHourlyRate();
            default -> "";
        };
    }
}
