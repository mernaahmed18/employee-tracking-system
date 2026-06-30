package src.ui;

import src.model.Employee;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.util.List;

public class EmployeeDialog extends JDialog {

    private final JTextField username = new JTextField(15);
    private final JTextField name     = new JTextField(15);
    private final JPasswordField pass = new JPasswordField(15);
    private final JComboBox<String> deptBox;
    private final JFormattedTextField rate =
            new JFormattedTextField(java.text.NumberFormat.getNumberInstance());
    private final JFormattedTextField ded =
            new JFormattedTextField(java.text.NumberFormat.getIntegerInstance());

    private boolean ok=false;

    public EmployeeDialog(List<src.model.Department> departments){
        this(departments,null);
    }
    public EmployeeDialog(List<src.model.Department> departments, Employee existing){
        setTitle(existing==null?"Add Employee":"Edit Employee");
        setModal(true);
        deptBox = new JComboBox<>(departments.stream()
                .map(d->d.getId()+" – "+d.getName()).toArray(String[]::new));
        buildUI(existing);
        pack(); setLocationRelativeTo(null);
    }

    private void buildUI(Employee e){
        JPanel p=new JPanel(new GridBagLayout());
        GridBagConstraints g=new GridBagConstraints();
        g.insets=new Insets(4,4,4,4); g.anchor=GridBagConstraints.WEST;

        int y=0;
        g.gridy=y; g.gridx=0; p.add(new JLabel("Username:"),g);
        g.gridx=1; p.add(username,g);

        g.gridy=++y; g.gridx=0; p.add(new JLabel("Password:"),g);
        g.gridx=1; p.add(pass,g);

        g.gridy=++y; g.gridx=0; p.add(new JLabel("Name:"),g);
        g.gridx=1; p.add(name,g);

        g.gridy=++y; g.gridx=0; p.add(new JLabel("Department:"),g);
        g.gridx=1; p.add(deptBox,g);

        g.gridy=++y; g.gridx=0; p.add(new JLabel("Hourly rate:"),g);
        rate.setColumns(8); g.gridx=1; p.add(rate,g);

        g.gridy=++y; g.gridx=0; p.add(new JLabel("Deduction:"),g);
        ded.setColumns(4); g.gridx=1; p.add(ded,g);

        /* buttons */
        JPanel btn=new JPanel();
        JButton okB=new JButton("OK"), cancel=new JButton("Cancel");
        okB.addActionListener(e2->onOK()); cancel.addActionListener(e2->dispose());
        btn.add(okB); btn.add(cancel);

        getContentPane().add(p,BorderLayout.CENTER);
        getContentPane().add(btn,BorderLayout.SOUTH);

        if(e!=null){            // pre-fill on edit
            username.setText(e.getUsername());
            pass.setText(e.getPassword());
            name.setText(e.getName());
            for(int i=0;i<deptBox.getItemCount();i++)
                if(deptBox.getItemAt(i).startsWith(e.getDept_id()+" ")) deptBox.setSelectedIndex(i);
            rate.setValue(e.getHourlyRate());
            ded.setValue(e.getDeduction());
        }
    }

    private void onOK(){
        if(username.getText().isBlank()||name.getText().isBlank()){
            JOptionPane.showMessageDialog(this,"Username and Name required"); return;
        }
        ok=true; dispose();
    }

    public boolean showDialog(Component parent){ setVisible(true); return ok; }

    /* ---------- Build Employee POJO ---------- */
    public Employee toEmployee(int id){
        int deptId = Integer.parseInt(deptBox.getSelectedItem().toString().split(" ")[0]);
        return new Employee(
                id,
                username.getText().trim(),
                new String(pass.getPassword()),
                name.getText().trim(),                      // default role employee
                deptId,
                Double.parseDouble(rate.getText().replace(",","")),
                Integer.parseInt(ded.getText().replace(",",""))
        );
    }
}
