package src.ui;


import src.dao.AuthService;
import src.model.Person;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private final JTextField userField = new JTextField(15);
    private final JPasswordField passField = new JPasswordField(15);

    public LoginFrame() {
        super("EMS – Login");
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
//        setSize(1200, 800);
        buildUI();
        pack();
        setLocationRelativeTo(null);
    }

    private void buildUI() {
        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(8,8,8,8); g.anchor = GridBagConstraints.WEST;

        g.gridx=0; g.gridy=0; p.add(new JLabel("Username:"), g);
        g.gridx=2; p.add(userField, g);
        g.gridx=0; g.gridy=2; p.add(new JLabel("Password:"), g);
        g.gridx=2; p.add(passField, g);

        JButton login = new JButton("Login");
        login.addActionListener(e -> onLogin());
        g.gridx=0; g.gridy=4; g.gridwidth=4; g.anchor = GridBagConstraints.CENTER;
        p.add(login, g);

        getContentPane().add(p);
    }

    private void onLogin() {
        String u = userField.getText().trim();
        String p = new String(passField.getPassword());
        Person me = AuthService.login(u, p);
        if (me == null) { JOptionPane.showMessageDialog(this,"Invalid credentials"); return; }

            if (me.getRole() == Person.Role.ADMIN)
                new AdminFrame(me).setVisible(true);
            else new EmployeeFrame(me).setVisible(true);

        dispose();
    }
}