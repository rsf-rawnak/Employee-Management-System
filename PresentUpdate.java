package JavaFinalProject;


import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PresentUpdate extends JFrame {

    private Container c,seminarContainer;
    private JLabel label, label2, label3;
    private Font f, f1;
    private JTextField jtf1, id;
    private JButton b1, b2, b3,b4;
    private JPasswordField pf;

    PresentUpdate() {
        this.setVisible(true);
        this.setTitle("Employee Management System ");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setBounds(200, 20, 600, 500);
        initcompo4();
    }

    public void initcompo4() {
        f = new Font("Arial", Font.BOLD, 14);
        f1 = new Font("Arial", Font.BOLD, 18);
        Color col = new Color(192, 192, 192);
        c = this.getContentPane();
        getContentPane().setBackground(col);

        c.setLayout(null);
        label = new JLabel();
        id = new JTextField();
        label.setText("Enter user Id for validation  : ");
        label.setBounds(45, 20, 300, 50);
        label.setFont(f);
        c.add(label);

        jtf1 = new JTextField();
        jtf1.setBounds(320, 30, 100, 30);
        c.add(jtf1);

        b3 = new JButton("Enter");
        b3.setBounds(470, 80, 100, 30);
        b3.setFont(f);
        b3.setVisible(true);
        c.add(b3);

        b1 = new JButton("1.Increase Salary ");
        b2 = new JButton("2.Attended Seminar ");
        b1.setBounds(30, 250, 280, 50);
        b1.setFont(f);
        b2.setBounds(30, 350, 280, 50);
        b2.setFont(f);
        c.add(b1);
        c.add(b2);
        b4 = new JButton("Back");
        b4.setBounds(80, 350, 150, 50);
        b4.setFont(f);
        c.add(b4);b4 = new JButton("Back");
        b4.setBounds(400, 350, 150, 50); // Adjusted position to be in the bottom right corner
        b4.setFont(f);
        c.add(b4);



        b3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = jtf1.getText();
                if (id.equals("201") || id.equals("202") || id.equals("203")) {
                    JOptionPane.showMessageDialog(null, "Valid ID");
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Id");
                    dispose();
                    JFrame jf = new JFrame();
                    jf.setVisible(true);
                }
            }
        });

        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                Increase ins = new Increase();
                ins.setVisible(true);
            }
        });

        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                newFrame();
            }
        });
        b4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                jFrame jf=new jFrame();
                jf.setVisible(true);
            }
        });
    }

   

        public void newFrame() {
            JFrame seminarFrame = new JFrame();
            seminarFrame.setTitle("Seminar Attendance");
            seminarFrame.setBounds(300, 150, 400, 200);
            seminarFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            final int perSeminar = 600;

            //Container seminarContainer = seminarFrame.getContentPane();
            seminarContainer = seminarFrame.getContentPane();
            seminarContainer.setLayout(null); 

            JLabel label2 = new JLabel("Extra earning from a seminar: Taka " + perSeminar);
            label2.setBounds(10, 10, 380, 20); 
            seminarContainer.add(label2);

            JLabel label = new JLabel("Enter the number of seminars attended:");
            label.setBounds(10, 40, 380, 20); 
            seminarContainer.add(label);

            JTextField seminarTextField = new JTextField();
            seminarTextField.setBounds(150, 70, 100, 20); 
            seminarContainer.add(seminarTextField);

            JButton confirmButton = new JButton("Confirm");
            confirmButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        String input = seminarTextField.getText();
                        if (input.isEmpty()) {
                            JOptionPane.showMessageDialog(null, "Please enter the number of seminars attended.");
                            return;
                        }
                        int seminarsAttended = Integer.parseInt(input);
                        if (seminarsAttended < 0) {
                            JOptionPane.showMessageDialog(null, "Number of seminars cannot be negative.");
                        } else {
                            int totalEarnings = seminarsAttended * perSeminar;
                            JOptionPane.showMessageDialog(null, "You have attended " + seminarsAttended + " seminars.\n" +
                                    "You have earned " + totalEarnings + " taka from seminars.");
                            seminarFrame.dispose();
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(null, "Please enter a valid number.");
                    }
                }
            });
            confirmButton.setBounds(150, 100, 100, 30); 
            seminarContainer.add(confirmButton);

            seminarFrame.setVisible(true);
        }
    }

    

    




