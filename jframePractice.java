package JavaFinalProject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class jframePractice extends JFrame {

    private JTextField jtf;
    private JPasswordField pf;

    jframePractice() {
        this.setTitle("Login");
        this.setSize(400, 300);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel lb1 = new JLabel("Username: ");
        lb1.setFont(lb1.getFont().deriveFont(Font.BOLD));
        lb1.setBounds(50, 50, 80, 25);
        panel.add(lb1);

        jtf = new JTextField();
        jtf.setBounds(140, 50, 150, 25);
        panel.add(jtf);

        JLabel plb = new JLabel("Password: ");
        plb.setFont(plb.getFont().deriveFont(Font.BOLD));
        plb.setBounds(50, 90, 80, 25);
        panel.add(plb);

        pf = new JPasswordField();
        pf.setBounds(140, 90, 150, 25);
        panel.add(pf);

        JButton jb1 = new JButton("Login");
        jb1.setBounds(140, 130, 80, 25); // Setting bounds
        panel.add(jb1);

        JButton jb2 = new JButton("Reset");
        jb2.setBounds(230, 130, 80, 25); // Setting bounds
        panel.add(jb2);

        jb1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = jtf.getText();
                String password = new String(pf.getPassword());

                if (username.equals("aaaa") && password.equals("1111")) {
                    jFrame jf = new jFrame();
                    jf.setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(jframePractice.this, "Invalid username or password", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        jb2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Clear username and password fields
                jtf.setText("");
                pf.setText("");
            }
        });


        add(panel);
    }
}


