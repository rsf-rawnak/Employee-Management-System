package JavaFinalProject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Details extends JFrame{
    private Container c;
    private Font f, f1;
    private JButton b1, b2, b3;

    Details(){
        this.setVisible(true);
        this.setTitle("Employee Management System ");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setBounds(200,100,600,500);

        initcompo2();
    }

    public void initcompo2(){
        f = new Font("Arial", Font.BOLD, 14);
        f1 = new Font("Arial", Font.BOLD, 18);
        Color col = new Color(192, 192, 192);
        c = this.getContentPane();
        getContentPane().setBackground(col);

        c.setLayout(null);

        b1 = new JButton("1.Part Time Employee");
        b2 = new JButton("2.Present Employee");
        b3 = new JButton("3.Ex-Employee");

        b1.setBounds(150, 100, 300, 50);
        b1.setFont(f);
        c.add(b1);
        b1.setVisible(true);

        b2.setBounds(150, 200, 300, 50);
        b2.setFont(f);
        c.add(b2);
        b2.setVisible(true);

        b3.setBounds(150, 300, 300, 50);
        b3.setFont(f);
        c.add(b3);
        b3.setVisible(true);

        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                PartTable pt = new PartTable();
                pt.setVisible(true);
            }
        });
        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                PresTable pt = new PresTable();
                pt.setVisible(true);
            }
        });
        b3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                ExTable pt = new ExTable();
                pt.setVisible(true);
            }
        });
    }

}


