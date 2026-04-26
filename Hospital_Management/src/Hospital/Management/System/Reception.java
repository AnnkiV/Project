package Hospital.Management.System;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Reception  extends JFrame{
	
	
	Reception(){
		
		JPanel panel = new JPanel();
		panel.setLayout(null);
		panel.setBounds(5,160,1525,670);
		panel.setBackground(new Color(109,164,170));
		add(panel);
		
		JPanel panel1 = new JPanel();
		panel1.setLayout(null);
		panel1.setBounds(5,5,1525,150);
		panel1.setBackground(new Color(109,164,170));
		add(panel1);
		
		//ImageIcon imageIcon =new ImageIcon(Login.class.getResource("icon/logo.png"));
		ImageIcon imageIcon1 = new ImageIcon("src/icon/dr.png");
		Image image1 = imageIcon1.getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT);
		ImageIcon i1 = new ImageIcon(image1);
		JLabel label1=new JLabel(i1);
		label1.setBounds(1300,0,200,250);
		panel1.add(label1);
		
		ImageIcon imageIcon2 = new ImageIcon("src/icon/amb.png");
		Image image2 = imageIcon2.getImage().getScaledInstance(300, 100, Image.SCALE_DEFAULT);
		ImageIcon i2 = new ImageIcon(image2);
		JLabel label2=new JLabel(i2);
		label2.setBounds(1000,50,300,100);
		panel1.add(label2);
		
		JButton btn1 = new JButton("Add new Patient");
		btn1.setBounds(30,15,200,30);
		btn1.setBackground(new Color(246,215,118));
		panel1.add(btn1);
		btn1.addActionListener(new ActionListener() {//for backend
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				new new_Patient();
			}
		});
		
		JButton btn2 = new JButton("Room");
		btn2.setBounds(30,58,200,30);
		btn2.setBackground(new Color(246,215,118));
		panel1.add(btn2);
		btn2.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
                   new Room();
			}
		});
		
		JButton btn3 = new JButton("Department");
		btn3.setBounds(30,100,200,30);
		btn3.setBackground(new Color(246,215,118));
		panel1.add(btn3);
		btn3.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				new Department();
			}
		});
		
		JButton btn4 = new JButton("All Employee info");
		btn4.setBounds(270,15,200,30);
		btn4.setBackground(new Color(246,215,118));
		panel1.add(btn4);
		btn4.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				new Employee_info();
			}
		});
		
		JButton btn5 = new JButton("Patient Info");
		btn5.setBounds(270,58,200,30);
		btn5.setBackground(new Color(246,215,118));
		panel1.add(btn5);
		btn5.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				
			}
		});
		
		JButton btn6 = new JButton("Patient Discharge");
		btn6.setBounds(270,100,200,30);
		btn6.setBackground(new Color(246,215,118));
		panel1.add(btn6);
		btn6.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				
			}
		});
		
		JButton btn7 = new JButton("Update Patient Detail");
		btn7.setBounds(510,15,200,30);
		btn7.setBackground(new Color(246,215,118));
		panel1.add(btn7);
		btn7.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				
			}
		});
		
		JButton btn8 = new JButton("Hospital Ambulance");
		btn8.setBounds(510,58,200,30);
		btn8.setBackground(new Color(246,215,118));
		panel1.add(btn8);
		btn8.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				
			}
		});
		
		JButton btn9 = new JButton("Search Room");
		btn9.setBounds(510,100,200,30);
		btn9.setBackground(new Color(246,215,118));
		panel1.add(btn9);
		btn9.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				
			}
		});
		
		JButton btn10 = new JButton("Logout");
		btn10.setBounds(750,15,200,30);
		btn10.setBackground(new Color(246,215,118));
		panel1.add(btn10);
		btn10.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// TODO Auto-generated method stub
				
			}
		});
		
		
		
		setSize(500,500);
		getContentPane().setBackground(Color.WHITE);
		setLayout(null);
		setVisible(true);
	}
	
	public static void main(String[]args) {
		new Reception();
	}

}
 