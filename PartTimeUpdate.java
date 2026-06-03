package JavaFinalProject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PartTimeUpdate extends JFrame {
    private Container c;
    private JLabel label, hoursLabel, resultLabel;
    private JTextField hoursField;
    private JButton calculateButton, backButton;

    PartTimeUpdate() {
        this.setVisible(true);
        this.setTitle("Part Time Employee Update");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setBounds(200, 20, 600, 500);
        initcompo();
    }

    public void initcompo() {
        Font f = new Font("Arial", Font.BOLD, 14);
        Font f1 = new Font("Arial", Font.BOLD, 18);
        Color col = new Color(192, 192, 192);
        c = this.getContentPane();
        getContentPane().setBackground(col);
        c.setLayout(null);

        label = new JLabel();
        label.setText("Part Time Employee Update");
        label.setBounds(150, 15, 400, 100);
        label.setFont(f1);
        c.add(label);

        hoursLabel = new JLabel("Enter Hours of Work:");
        hoursLabel.setFont(f);
        hoursLabel.setBounds(50, 120, 150, 30);
        c.add(hoursLabel);

        hoursField = new JTextField();
        hoursField.setBounds(200, 120, 200, 30);
        c.add(hoursField);

        calculateButton = new JButton("Calculate Total Salary");
        calculateButton.setBounds(200, 180, 200, 30);
        calculateButton.setFont(f);
        c.add(calculateButton);

        resultLabel = new JLabel("");
        resultLabel.setBounds(200, 230, 200, 30);
        resultLabel.setFont(f);
        c.add(resultLabel);

        backButton = new JButton("Back");
        backButton.setBounds(200, 270, 200, 30);
        backButton.setFont(f);
        c.add(backButton);

        calculateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String hoursText = hoursField.getText();
                try {
                    double hours = Double.parseDouble(hoursText);
                    double hourlySalary = 10.0; // Example hourly salary, you can change this
                    double totalSalary = hours * hourlySalary;
                    resultLabel.setText("Total Salary: $" + totalSalary);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Please enter a valid number for hours.");
                }
            }
        });

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); // Close the current frame
                UpdateInfo ui = new UpdateInfo(); // Go back to the main update info frame
                ui.setVisible(true);
            }
        });
    }
}

