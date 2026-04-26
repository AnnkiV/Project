package Hospital.Management.System;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.*;
import java.util.Date;

import javax.swing.*;
/*import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JTextField;*/

public class new_Patient extends JFrame implements ActionListener{
	
	JComboBox comboBox;
	
	JTextField textFieldNumber, textName, textFieldDisease, textFieldDeposit;
	
	JRadioButton r1,r2;
	
	Choice c1;
	
	JLabel date;
	
	JButton b1,b2;
	
	
	new_Patient(){
		
		JPanel panel = new JPanel();
		panel.setBounds(5,5,1525,1000);
		panel.setBackground(new Color(90,156,169));
		panel.setLayout(null);
		add(panel);
		
		ImageIcon imageIcon = new ImageIcon("src/icon/patient.png");
		Image image = imageIcon.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
		ImageIcon i = new ImageIcon(image);
		JLabel label=new JLabel(i);
		label.setBounds(550,150,200,200);
		panel.add(label);
		
		JLabel labelName = new JLabel ("NEW PATIENT FORM");
		labelName.setBounds(118,11,260,53);
		labelName.setFont(new Font("Times New Roman",Font.BOLD, 20));
		panel.add(labelName);
		
		JLabel labelID = new JLabel ("ID :");
		labelID.setBounds(35,76,200,14);
		labelID.setFont(new Font("Times New Roman",Font.BOLD, 14));
		labelID.setForeground(Color.WHITE);
		panel.add(labelID);
		
		comboBox = new JComboBox(new String[] {"Aadhar Card","Voter ID","Driving License"});
		comboBox.setBounds(271,73,150,20);
		comboBox.setBackground(Color.GRAY);
		comboBox.setForeground(Color.BLACK);
		comboBox.setFont(new Font("Times New Roman",Font.BOLD,14));
		comboBox.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		panel.add(comboBox);
		
		JLabel labelNumber = new JLabel ("NUMBER :");
		labelNumber.setBounds(35,111,200,14);
		labelNumber.setFont(new Font("Times New Roman",Font.BOLD, 14));
		labelNumber.setForeground(Color.WHITE);
		panel.add(labelNumber);
		
		textFieldNumber = new JTextField();
		textFieldNumber.setBounds(271,111,150,20);
		textFieldNumber.setBackground(Color.GRAY);
		textFieldNumber.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		panel.add(textFieldNumber);
		
		JLabel labelName1 = new JLabel("NAME :");
		labelName1.setBounds(35,151,200,14);
		labelName1.setFont(new Font("Times New Roman",Font.BOLD,14));
		labelName1.setForeground(Color.WHITE);
		panel.add(labelName1);
		
		textName = new JTextField();
		textName.setBounds(271,151,200,20);
		textName.setBackground(Color.GRAY);
		textName.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		panel.add(textName);
		
		JLabel labelGender = new JLabel("GENDER :");
		labelGender.setBounds(35,191,200,14);
		labelGender.setFont(new Font("Times New Roman",Font.BOLD,14));
		labelGender.setForeground(Color.WHITE);
		panel.add(labelGender);
		
		r1 = new JRadioButton("Male");
		r1.setFont(new Font("Times New Roman",Font.BOLD,14));
		r1.setForeground(Color.WHITE);
		r1.setBackground(new Color(109,164,170));
		r1.setBounds(271,191,80,15);
		panel.add(r1);
		
		r2 = new JRadioButton("Female");
		r2.setFont(new Font("Times New Roman",Font.BOLD,14));
		r2.setForeground(Color.WHITE);
		r2.setBackground(new Color(109,164,170));
		r2.setBounds(350,191,80,15);
		panel.add(r2);
		
		JLabel labelDisease = new JLabel("DISEASE :");
		labelDisease.setBounds(35,231,200,14);
		labelDisease.setFont(new Font("Times New Roman",Font.BOLD,14));
		labelDisease.setForeground(Color.WHITE);
		panel.add(labelDisease);
		
		textFieldDisease = new JTextField();
		textFieldDisease.setBounds(271,231,150,20);
		textFieldDisease.setBackground(Color.GRAY);
		textFieldDisease.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		panel.add(textFieldDisease);
		
		JLabel labelRoom = new JLabel("ROOM :");
		labelRoom.setBounds(35,274,200,14);
		labelRoom.setFont(new Font("Times New Roman",Font.BOLD,14));
		labelRoom.setForeground(Color.WHITE);
		panel.add(labelRoom);
		
		//Room Choice
		c1 = new Choice();
		try {
			conn c = new conn();
			ResultSet resultSet = c.statement.executeQuery("select * from Room");
			while(resultSet.next()) {
				c1.add(resultSet.getString("Room_no"));
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		c1.setBounds(271,274,150,20);
		c1.setFont(new Font("Times New Roman",Font.BOLD,14));
		c1.setForeground(Color.WHITE);
		c1.setBackground(new Color(3,45,48));
		panel.add(c1);
		
		JLabel labelDate = new JLabel("TIME :");
		labelDate.setBounds(35,316,200,14);
		labelDate.setFont(new Font("Times New Roman",Font.BOLD,14));
		labelDate.setForeground(Color.WHITE);
		panel.add(labelDate);
		
		// to import real time
		
		Date date1 = new Date();
		
		date = new JLabel(""+date1);
		date.setBounds(271,316,250,14);
		date.setForeground(Color.WHITE);
		date.setFont(new Font("Times New Roman",Font.BOLD,14));
		panel.add(date);
		
		JLabel labelDeposit = new JLabel("DEPOSIT :");
		labelDeposit.setBounds(35,359,200,17);
		labelDeposit.setFont(new Font("Times New Roman",Font.BOLD,14));
		labelDeposit.setForeground(Color.WHITE);
		panel.add(labelDeposit);
		
		textFieldDeposit = new JTextField();
		textFieldDeposit.setBounds(271,359,150,20);
		textFieldDeposit.setBackground(Color.GRAY);
		textFieldDeposit.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		panel.add(textFieldDeposit);
		
		b1 = new JButton("ADD");
		b1.setBounds(100,430,120,30);
		b1.setForeground(Color.BLACK);
		b1.setBackground(Color.GRAY);
		b1.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		b1.addActionListener(this);
		panel.add(b1);
		
		b2 = new JButton("BACK");
		b2.setBounds(260,430,120,30);
		b2.setForeground(Color.BLACK);
		b2.setBackground(Color.GRAY);		
		b2.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		b2.addActionListener(this);
		panel.add(b2);
		  
		
		
		//setUndecorated(true);
		
		setSize(850,550);
		setLayout(null);
		setLocation(300,250);
		setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource() == b1) {
			conn c = new conn();
			String radioBTN = null;
			if(r1.isSelected()) {
				radioBTN = "Male";
			}
			else if(r2.isSelected()) {
				radioBTN = "Female";
			}
			String s1 = (String)comboBox.getSelectedItem();
			String s2 = textFieldNumber.getText();
			String s3 = textName.getText();
			String s4 = radioBTN;
			String s5 = textFieldDisease.getText();
			String s6 = c1.getSelectedItem();

			String s8 = textFieldDeposit.getText();
			
			try {
				String q = "insert into Patient_Info values ('"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"','"+s6+"','" +s8+ "')";
				String q1 = "update room set Available = 'Occupied' where Room_no = "+s6;
				c.statement.executeUpdate(q);
				c.statement.executeUpdate(q1);
				JOptionPane.showMessageDialog(null,"Added successfully");
				setVisible(false);
			}
			catch(Exception E) {
				E.printStackTrace();
			}
		}
		else {
			setVisible(false);
		}
	}
	
	public static void main(String[]args) {
		new new_Patient();
	}

	

}
 