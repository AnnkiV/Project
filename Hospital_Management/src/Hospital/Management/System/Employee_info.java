package Hospital.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Employee_info extends JFrame {

    Employee_info(){
        JPanel panel = new JPanel();
        panel.setBounds(5,5,1525,830);
        panel.setLayout(null);
        panel.setBackground(new Color(109,164,170));
        add(panel);

        JTable table = new JTable();
        table.setBounds(10,34,1000,150);
        table.setBackground(new Color(109,164,170));
        table.setFont(new Font("Times New Roman", Font.BOLD,17));
        table.setGridColor(Color.BLACK);

        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        try {
            conn c = new conn();
            String q = "select * from Emp_Info";
            ResultSet resultSet = c.statement.executeQuery(q);

            // FIRST set model
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

            // THEN modify columns
            table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

            table.getColumnModel().getColumn(0).setPreferredWidth(50);
            table.getColumnModel().getColumn(1).setPreferredWidth(150);
            table.getColumnModel().getColumn(2).setPreferredWidth(50);
            table.getColumnModel().getColumn(3).setPreferredWidth(120);
            table.getColumnModel().getColumn(4).setPreferredWidth(100);
            table.getColumnModel().getColumn(5).setPreferredWidth(200);
            table.getColumnModel().getColumn(6).setPreferredWidth(150);

        } catch (Exception e) {
            e.printStackTrace();
        }

        panel.add(table);

      /*  try{
            conn c = new conn();
            String q = "select * from Emp_Info";
            ResultSet resultSet= c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
        }*/

        JLabel label1 = new JLabel("ID");
        label1.setBounds(35,9,70,20);
        label1.setFont(new Font("Times New Roman", Font.BOLD,14));
        panel.add(label1);

        JLabel label2 = new JLabel("Name");
        label2.setBounds(155,9,70,20);
        label2.setFont(new Font("Times New Roman", Font.BOLD,14));
        panel.add(label2);

        JLabel label3 = new JLabel("Age");
        label3.setBounds(275,9,70,20);
        label3.setFont(new Font("Times New Roman", Font.BOLD,14));
        panel.add(label3);

        JLabel label4 = new JLabel("Phone No");
        label4.setBounds(360,9,70,20);
        label4.setFont(new Font("Times New Roman", Font.BOLD,14));
        panel.add(label4);

        JLabel label5 = new JLabel("Salary");
        label5.setBounds(500,9,70,20);
        label5.setFont(new Font("Times New Roman", Font.BOLD,14));
        panel.add(label5);

        JLabel label6 = new JLabel("Email");
        label6.setBounds(635,9,70,20);
        label6.setFont(new Font("Times New Roman", Font.BOLD,14));
        panel.add(label6);

        JLabel label7 = new JLabel("Aadhar No");
        label7.setBounds(850,9,70,20);
        label7.setFont(new Font("Times New Roman", Font.BOLD,14));
        panel.add(label7);

        JButton b = new JButton("Back");
        b.setBounds(400,420,130,30);
        b.setForeground(Color.BLACK);
        b.setBackground(Color.GRAY);
        b.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        panel.add(b);
        b.addActionListener(new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });






        setUndecorated(true);
        setSize(1000,600);
        setLocation(350,230);
        setLayout(null);
        setVisible(true);

    }

    public static void main(String[] args){
        new Employee_info();
    }
}
