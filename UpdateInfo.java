package JavaFinalProject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UpdateInfo extends JFrame {

    private Container c;
    private JLabel label;
    private Font f, f1;
    private JButton b1, b2, b3, b4, b5; // Added buttons for add and remove employee modes

    UpdateInfo() {
        this.setVisible(true);
        this.setTitle("Employee Management System ");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setBounds(200, 20, 600, 500);
        initcompo3();
    }

    public void initcompo3() {
        f = new Font("Arial", Font.BOLD, 14);
        f1 = new Font("Arial", Font.BOLD, 18);
        Color col = new Color(192, 192, 192);
        c = this.getContentPane();
        getContentPane().setBackground(col);
        c.setLayout(null);

        label = new JLabel();
        label.setText("Update Information");
        label.setBounds(200, 15, 400, 100);
        label.setFont(f1);
        c.add(label);

        b1 = new JButton("1.Update Information Present Employee ");
        b2 = new JButton("2.Update Information Part Time Employee ");
        b3 = new JButton("3.Update Information Ex Employee ");
        //b4 = new JButton("4.Add Employee"); // Button for adding employee
        //b5 = new JButton("5.Remove Employee"); // Button for removing employee

        b1.setBounds(30, 80, 500, 50);
        b1.setFont(f);
        b1.setVisible(true);

        b2.setBounds(30, 160, 500, 50);
        b2.setFont(f);
        b2.setVisible(true);

        b3.setBounds(30, 240, 500, 50);
        b3.setFont(f);
        b3.setVisible(true);

       // b4.setBounds(30, 320, 500, 50);
        //b4.setFont(f);
       // b4.setVisible(true);

       // b5.setBounds(30, 400, 500, 50);
        //b5.setFont(f);
       // b5.setVisible(true);

        c.add(b1);
        c.add(b2);
        c.add(b3);
       // c.add(b4);
        //c.add(b5);

        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                PresentUpdate pu = new PresentUpdate();
                pu.setVisible(true);
            }
        });

        // Uncomment the following blocks if needed

        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                PartTimeUpdate ptu = new PartTimeUpdate();
                ptu.setVisible(true);
            }
        });
        b3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                ExUpdate exu = new ExUpdate();
                exu.setVisible(true);
            }
        });
    }
}
