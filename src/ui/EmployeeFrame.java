package src.ui;

import src.model.Person;

import javax.swing.*;
import java.awt.*;

public class EmployeeFrame extends JFrame {
    private final Person me;
    public EmployeeFrame(Person u){
        super("EMS – Employee Dashboard ("+u.getUsername()+")");
        this.me = u;
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(800,500); setLocationRelativeTo(null);

        buildTabs();
    }
    private void buildTabs(){
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Attendance", new MyAttendancePanel(me));
        tabs.addTab("Leaves",     new MyLeavePanel(me));
        tabs.addTab("Payroll",    new MyPayrollPanel(me));
        add(tabs, BorderLayout.CENTER);

        JToolBar bar = new JToolBar();
        bar.setFloatable(false);
        bar.add(Box.createHorizontalGlue());          // push next items to far right

        JButton logout = new JButton("Logout");
        logout.addActionListener(e -> {
            if (JOptionPane.showConfirmDialog(this,
                    "Log out?", "Logout",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                new LoginFrame().setVisible(true);
                dispose();
            }
        });
        bar.add(logout);

        add(bar, BorderLayout.NORTH);

    }
}
