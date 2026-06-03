package JavaFinalProject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ExUpdate extends JFrame {
    private Container c;
    private JLabel label;
    private Font f, f1;
    private JTextArea feedbackArea;
    private JButton submitButton, viewFeedbackButton, backButton;
    private ArrayList<String> feedbackList;

    ExUpdate() {
        this.setVisible(true);
        this.setTitle("Feedback for Ex Employees");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setBounds(200, 20, 600, 500);
        initcompo();
    }

    public void initcompo() {
        f = new Font("Arial", Font.BOLD, 14);
        f1 = new Font("Arial", Font.BOLD, 18);
        Color col = new Color(192, 192, 192);
        c = this.getContentPane();
        getContentPane().setBackground(col);
        c.setLayout(null);

        label = new JLabel();
        label.setText("Provide Your Feedback");
        label.setBounds(200, 15, 400, 100);
        label.setFont(f1);
        c.add(label);

        feedbackArea = new JTextArea();
        feedbackArea.setBounds(30, 120, 500, 250);
        feedbackArea.setFont(f);
        c.add(feedbackArea);

        submitButton = new JButton("Submit Feedback");
        submitButton.setBounds(200, 380, 200, 30);
        submitButton.setFont(f);
        c.add(submitButton);

        viewFeedbackButton = new JButton("View All Feedback");
        viewFeedbackButton.setBounds(200, 420, 200, 30);
        viewFeedbackButton.setFont(f);
        c.add(viewFeedbackButton);

        backButton = new JButton("Back");
        backButton.setBounds(30, 420, 100, 30);
        backButton.setFont(f);
        c.add(backButton);

        feedbackList = new ArrayList<>();

        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String feedback = feedbackArea.getText();
                if (!feedback.isEmpty()) {
                    feedbackList.add(feedback);
                    JOptionPane.showMessageDialog(null, "Feedback submitted successfully!");
                    feedbackArea.setText("");
                } else {
                    JOptionPane.showMessageDialog(null, "Please provide your feedback before submitting.");
                }
            }
        });

        viewFeedbackButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!feedbackList.isEmpty()) {
                    String feedbacks = String.join("\n", feedbackList);
                    JOptionPane.showMessageDialog(null, "All Feedbacks:\n" + feedbacks);
                } else {
                    JOptionPane.showMessageDialog(null, "No feedback available yet.");
                }
            }
        });

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose(); // Close the current frame
                jFrame jf=new jFrame();
                jf.setVisible(true);
            }
        });
    }
}

