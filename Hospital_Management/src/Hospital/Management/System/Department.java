package Hospital.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Department extends JFrame {
Department(){

    JPanel panel= new JPanel();
    panel.setBounds(5,5,1525,830);
    panel.setLayout(null);
    panel.setBackground(new Color(90,156,163));
    add(panel);

    JTable table = new JTable();
    table.setBounds(10,40,600,350);
    table.setBackground(new Color(90,156,163));
    table.setFont(new Font("Times New Roman", Font.BOLD,17));
    table.setGridColor(Color.BLACK);
    panel.add(table);

    try{
        conn c = new conn();
        String q = "select * from Department";
        ResultSet resultSet= c.statement.executeQuery(q);
        table.setModel(DbUtils.resultSetToTableModel(resultSet));
    } catch (Exception e) {
        e.printStackTrace();
    }

    JLabel label1 = new JLabel ("Department");
    label1.setBounds(115,11,105,20);
    label1.setFont(new Font("Times New Roman",Font.BOLD,14));
    panel.add(label1);

    JLabel label2 = new JLabel ("Phone Number");
    label2.setBounds(380,11,105,20);
    label2.setFont(new Font("Times New Roman",Font.BOLD,14));
    panel.add(label2);

    JButton b1 = new JButton("Back");
    b1.setBounds(400,420,130,30);
    b1.setForeground(Color.BLACK);
    b1.setBackground(Color.GRAY);
    b1.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    panel.add(b1);
    b1.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
           setVisible(false);
        }
    });




    //setUndecorated(true);
    setSize(700,500);
    setLayout(null);
    setLocation(350,250);
    setVisible(true);
}



    public static void main(String[]args){
        new Department();
    }
}
