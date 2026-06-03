package JavaFinalProject;

import javax.swing.*;



import java.awt.*;

import java.awt.event.ActionEvent;

import java.awt.event.ActionListener;



public class Increase extends JFrame {


    private Container c;

    private JLabel label, label2, label3, label4, label5;

    private Font f, f1;

    private JTextField jtf1, percentage, p1, days, jtf2, jtf3;


    private JButton b1, b2, b3;

    private JPasswordField pf;

    Increase() {

        this.setVisible(true);

        this.setTitle("Employee Management System ");

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.setBounds(200, 20, 600, 500);


        // initcompo5();

        increaseSalary();

    }


    public void increaseSalary() {

        f = new Font("Arial", Font.BOLD, 14);

        f1 = new Font("Arial", Font.BOLD, 18);

        Color col = new Color(192, 192, 192);
        c = this.getContentPane();
        getContentPane().setBackground(col);

        c.setLayout(null);
        //c.setLayout(null);


        c.setLayout(null);

        label4 = new JLabel();

        percentage = new JTextField();

        days = new JTextField();


        b3 = new JButton("Enter");


        //dispose();

        label4.setText("Enter Parcentage ");

        label4.setBounds(30, 40, 300, 50);

        label4.setFont(f);

        c.add(label4);

        jtf2 = new JTextField();

        jtf2.setBounds(180, 40, 80, 30);

        c.add(jtf2);

        b3.setBounds(150, 150, 300, 50);

        b3.setFont(f);

        b3.setVisible(true);

        c.add(b3);

        //dispose();


        b3.addActionListener(new ActionListener() {

            @Override

            public void actionPerformed(ActionEvent e) {

                String s = jtf2.getText();
                int cc = (Integer.valueOf(s));
                try {
                    int h = 123 / cc;
                    negTry(cc);
                } catch (NumberFormatException e1) {
                    //System.out.println(e1);
                    JOptionPane.showMessageDialog(null, "Wrong Formet");
                } catch (IllegalArgumentException e2) {
                    JOptionPane.showMessageDialog(null, "Wrong Formet(string)");
                } catch (ArithmeticException e3) {
                    //System.out.println(e3);
                    JOptionPane.showMessageDialog(null, " Can't provid zero");
                } catch (Exception e9) {
                    JOptionPane.showMessageDialog(null, " Can't provid zero");
                }


            }

        });


    }

    public void negTry(int day) throws Exception {

        if (day < 0) {
            JOptionPane.showMessageDialog(null, "Negative numbers are not allowed");
            dispose();
            jFrame jf = new jFrame();
            jf.setVisible(true);
        }
        else{
            dispose();
            Percent pin = new Percent(jtf2.getText());
            pin.setVisible(true);
        }


    }



}


