package src.ui;

import src.model.Person;

import javax.swing.*;
import java.awt.*;

public class AdminFrame extends JFrame {

    private final CardLayout cl = new CardLayout();
    private final JPanel     cards = new JPanel(cl);
    private final Person current;

    public AdminFrame(Person u) {
        super("EMS – Admin Dashboard ("+u.getUsername()+")");
        this.current = u;

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(960,600); setLocationRelativeTo(null);

        buildToolBar();
        buildCards();
        add(cards, BorderLayout.CENTER);
    }

    private void doLogout() {
        int ok = JOptionPane.showConfirmDialog(
                this,
                "Log out and return to the login screen?",
                "Logout",
                JOptionPane.YES_NO_OPTION);

        if (ok == JOptionPane.YES_OPTION) {
            new LoginFrame().setVisible(true);   // open login window
            dispose();                           // close admin window
        }
    }

    private void buildToolBar() {
        JToolBar tb = new JToolBar(); tb.setFloatable(false);

        addNavBtn(tb,"Employees","EMP");
        addNavBtn(tb,"Attendance","ATT");
        addNavBtn(tb,"Leaves","LEAVE");
        addNavBtn(tb,"Payroll","PAY");
        addNavBtn(tb,"Departments","DEPT");

        tb.add(Box.createHorizontalGlue());      // push next items to the far right

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(e -> doLogout());
        tb.add(logoutBtn);

        add(tb,BorderLayout.NORTH);
    }


    private void addNavBtn(JToolBar tb,String title,String key){
        JButton b = new JButton(title);
        b.addActionListener(e->cl.show(cards, key));
        tb.add(b);
    }

    /* ---------- screens ---------- */
    private void buildCards() {
        cards.add(new EmployeeListPanel(),  "EMP");
        cards.add(new AttendancePanel(),    "ATT");
        cards.add(new LeavePanel(),         "LEAVE");
        cards.add(new PayrollPanel(),       "PAY");
        cards.add(new DepartmentPanel(),    "DEPT");
    }
}
