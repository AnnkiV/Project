package Hospital.Management.System;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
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
        table.setBackground(new Color(90,156,163));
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





        setSize(1000,600);
        setLocation(350,230);
        setLayout(null);
        setVisible(true);

    }

    public static void main(String[] args){
        new Employee_info();
    }
}
