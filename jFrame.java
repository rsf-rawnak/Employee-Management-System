package JavaFinalProject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class jFrame extends JFrame {

    private Container c;
    private JLabel label;
    private Font f, f1;
    private JButton b1, b2, b3;

    jFrame() {
        this.setVisible(true);
        this.setTitle("Employee Management System ");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setBounds(200, 100, 600, 500);

        initcompo1();

    }

    public void initcompo1() {
        f = new Font("Arial", Font.BOLD, 18);
        f1 = new Font("Arial", Font.BOLD, 24);
        Color col = new Color(192, 192, 192);
        c = this.getContentPane();
        getContentPane().setBackground(col);

        c.setLayout(null);
        label = new JLabel();
        label.setText("Employee Management System");
        label.setBounds(120, 50, 500, 100); // Adjusted bounds for the label
        label.setFont(f1); // Larger font size
        c.add(label);

        b1 = new JButton("1.Employee Details");
        b2 = new JButton("2.Update Information");
        b3 = new JButton("3.Exit");

        int buttonWidth = 300;
        int buttonHeight = 40;
        int buttonSpacing = 20;
        int initialY = 200;

        // Adjusted button sizes and positions
        b1.setBounds((getWidth() - buttonWidth) / 2, initialY, buttonWidth, buttonHeight);
        b1.setFont(f);
        b2.setBounds((getWidth() - buttonWidth) / 2, initialY + buttonHeight + buttonSpacing, buttonWidth, buttonHeight);
        b2.setFont(f);
        b3.setBounds((getWidth() - buttonWidth) / 2, initialY + 2 * (buttonHeight + buttonSpacing), buttonWidth, buttonHeight);
        b3.setFont(f);

        c.add(b1);
        c.add(b2);
        c.add(b3);

        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                Details d = new Details();
                d.setVisible(true);
            }
        });
        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                UpdateInfo d = new UpdateInfo();
                d.setVisible(true);
            }
        });
        b3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                JOptionPane.showMessageDialog(null, "Thank you.");
            }
        });

    }
}


