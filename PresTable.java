package JavaFinalProject;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PresTable extends JFrame implements DemoTab{
    JTable table;
    private Container c;
    private  String[] columnNames={"Id","Name","Salary","Department","Designaton","Type"};
    private String rows [][] ={{"201", "Mahnoor", "10000", "CSE", "EEE", "Employee"},{"202", "Rabeya"," 20000", "Civi", "Pharma", "Employee"},{"203", "Shohana", "3000", "EEE", "Law", "Employee"}};
    private JScrollPane js;
    private Font f1;
    private JButton jb1,jb2;


    PresTable(){

        this.setBounds(200,200,750,450);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setVisible(true);



        initcompo3();

    }
    @Override
    public void initcompo3(){
        Color col = new Color(192, 192, 192);
        c = this.getContentPane();
        getContentPane().setBackground(col);

        c.setLayout(null);

        table = new JTable(rows,columnNames);
        js=new JScrollPane(table);
        js.setBounds(10,10,710 ,200);
        c.add(js);

        f1=new Font("Arial",Font.BOLD,18);

        table = new JTable(rows,columnNames);
        js=new JScrollPane(table);
        js.setBounds(10,10,710 ,200);
        c.add(js);

        jb1=new JButton("Finish");
        jb1.setBounds(380,290,100,50);
        jb1.setVisible(true);
        jb1.setFont(f1);
        c.add(jb1);

        jb2=new JButton("Back");
        jb2.setBounds(530,290,100,50);
        jb2.setVisible(true);
        jb2.setFont(f1);
        c.add(jb2);

        jb1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                JOptionPane.showMessageDialog(null,"Thank you");
                return;
            }
        });
        jb2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                jFrame jf=new jFrame();
                jf.setVisible(true);
            }
        });




    }
}

