package JavaFinalProject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Percent extends JFrame {
    private Container c;
    private JLabel label5, label2, label3;
    private Font f, f1;
    private JTextField jtf1;
    private JButton b1, backButton;

    Percent(String c) {
        int cc = (Integer.valueOf(c));
        this.setVisible(true);
        this.setTitle("Employee Management System ");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setBounds(200, 20, 600, 500);
        PercentIn(cc);
    }

    public void PercentIn(int per) {
        f = new Font("Arial", Font.BOLD, 14);
        f1 = new Font("Arial", Font.BOLD, 18);

        Color col = new Color(192, 192, 192);
        c = this.getContentPane();
        getContentPane().setBackground(col);
        c.setLayout(null);

        label5 = new JLabel();
        label5.setText(" Parcentage is " + per);
        label5.setBounds(30, 10, 400, 100);
        label5.setFont(f1);
        c.add(label5);

        double sal = 10000 + (10000 * per / 100);
        label2 = new JLabel();
        label2.setText("Increase amount in a month: " + String.format("%.2f", sal));
        label2.setBounds(30, 60, 300, 50);
        label2.setFont(f);
        c.add(label2);

        double perD = sal / 30;
        label3 = new JLabel();
        label3.setText("After Increase amount in a day: " + String.format("%.2f", perD));
        label3.setBounds(30, 80, 300, 50);
        label3.setFont(f);
        c.add(label3);

        label3 = new JLabel();
        label3.setText("Number of Day ");
        label3.setBounds(30, 160, 300, 50);
        label3.setFont(f);
        c.add(label3);

        jtf1 = new JTextField();
        jtf1.setBounds(150, 170, 80, 30);
        c.add(jtf1);

        b1 = new JButton("Enter");
        b1.setBounds(150, 210, 100, 30);
        b1.setFont(f);
        b1.setVisible(true);
        c.add(b1);

        backButton = new JButton("Back");
        backButton.setBounds(300, 210, 100, 30);
        backButton.setFont(f);
        c.add(backButton);

        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int day = Integer.parseInt(jtf1.getText());
                    if (day <= 0) {
                        JOptionPane.showMessageDialog(null, "Day should be a positive non-zero number");
                    } else {
                        double dsal = (sal / 30) * day;
                        JOptionPane.showMessageDialog(null, "After Increase amount in the number of days: " + String.format("%.2f", dsal));
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid number of days");
                }
            }
        });

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                jFrame jf=new jFrame();
                jf.setVisible(true);
            }
        });
    }

}

