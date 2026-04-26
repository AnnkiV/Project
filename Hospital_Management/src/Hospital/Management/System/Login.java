package Hospital.Management.System;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import javax.swing.*;

public class Login extends JFrame implements ActionListener{
	
	JTextField textField;
	JPasswordField pwdField;
	JButton b1,b2;
	
	Login(){
		JLabel namelabel =new JLabel("Username");
		namelabel.setBounds(40,20,100,30);
		namelabel.setFont(new Font("Times New Roman",Font.BOLD,20));
		namelabel.setForeground(Color.BLACK);
		add(namelabel);
		
		JLabel password = new JLabel("Password");
		password.setBounds(40,70,100,30);
		password.setFont(new Font("Times New Roman",Font.BOLD,20));
		password.setForeground(Color.BLACK);
		add(password);
		
		textField = new JTextField();
		textField.setBounds(150, 20, 150, 30);
		textField.setFont(new Font("Times New Roman",Font.PLAIN,20));
		textField.setBackground(new Color(255,179,0));
		textField.setBackground(new Color(0,255,255));
		textField.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		add(textField);
		
		pwdField = new JPasswordField();
		pwdField.setBounds(150,70,150,30);
		pwdField.setFont(new Font("Times of Roman",Font.PLAIN,15));
		pwdField.setForeground(new Color(255,0,0));
		pwdField.setBackground(new Color(255,179,0));
		pwdField.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		add(pwdField);
		
		//ImageIcon imageIcon =new ImageIcon(Login.class.getResource("icon/logo.png"));
		ImageIcon imageIcon = new ImageIcon("src/icon/logo.png");
		Image i1 = imageIcon.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
		ImageIcon imageIcon1 = new ImageIcon(i1);
		JLabel label=new JLabel(imageIcon1);
		label.setBounds(320,-30,400,300);
		add(label);
		
		b1 = new JButton ("Login");
		b1.setBounds(40,140,120,30);
		b1.setFont(new Font("Times New Roman",Font.BOLD,15));
		b1.setForeground(Color.BLACK);
		b1.setBackground(Color.GRAY);
		b1.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		b1.addActionListener(this);
		add(b1);
		
		b2 = new JButton ("Cancel");
		b2.setBounds(180,140,120,30);
		b2.setFont(new Font("Times New Roman",Font.BOLD,15));
		b2.setForeground(Color.BLACK);
		b2.setBackground(Color.GRAY);
		b2.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		b1.addActionListener(this);
		add(b2);
		
		
		getContentPane().setBackground(new Color(109,164,170));
		setSize(750,300);
		setLocation(400,270);
		setLayout(null);
		setVisible(true);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource()== b1) {
			try {
				conn c = new conn();
				String user = textField.getText();
				String password = pwdField.getText();
				
				String q = "select * from login where ID = '" +user+"' and PW ='" +password+ "'";
				ResultSet resultSet = c.statement.executeQuery(q);
				
				if(resultSet.next()) {
					new Reception();
					setVisible(false);
				}
				else {
					JOptionPane.showMessageDialog(null, "Invalid");
				}
				
				
			}
			catch(Exception E) {
				E.printStackTrace();
			}
		}
		else {
			System.exit(10);
		}
	}
	
	public static void main(String[]args) {
		new Login();

	}

	

}
