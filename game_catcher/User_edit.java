package game_catcher;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import java.sql.*;
import javax.swing.*;

public class User_edit extends JFrame {
	private static final long serialVersionUID = 1L;
	private JLabel lb1=new JLabel("Team Profile");
	private JTextField tf1=new JTextField();
	private JTextField tf2=new JTextField();
	private JTextField tf3=new JTextField();
	private JLabel lb=new JLabel("Status ");
	private JLabel lb5=new JLabel("Team name ");
	private JLabel lb6=new JLabel("Region ");
	private JLabel lb7=new JLabel("Contact no ");
	private JButton b1=new JButton("Update");
	private JButton b2=new JButton("<--");
	ButtonGroup bg1=new ButtonGroup();
	JRadioButton rb1;
	JRadioButton rb2;
    String status="Active";
public User_edit(String team,String region,String no,String code) {
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	setBounds(450, 190, 350, 500);                    //creating frame
	setLayout(null);
	getContentPane().setBackground(Color.GRAY);
	
	add(lb1);
	lb1.setFont(new Font("Times New Roman",Font.PLAIN,25));
	lb1.setBounds(118,40,180,30);
	lb1.setForeground(Color.BLACK);
	add(lb5);
	lb5.setFont(new Font("Times New Roman",Font.BOLD,15));
	lb5.setBounds(70,130,180,30);
	lb5.setForeground(Color.BLACK);
	
	add(lb6);
	lb6.setFont(new Font("Times New Roman",Font.BOLD,15));
	lb6.setBounds(70,200,180,30);
	lb6.setForeground(Color.BLACK);
	
	add(lb7);
	lb7.setFont(new Font("Times New Roman",Font.BOLD,15));
	lb7.setBounds(70,260,180,30);
	lb7.setForeground(Color.BLACK);
	
    tf1.setText(team);
    tf1.setBounds(170,130,150,30);
    add(tf1);
    tf2.setText(region);
    tf2.setBounds(170,200,150,30);
    add(tf2);
    tf3.setText(no);
    tf3.setBounds(170,260,150,30);
    add(tf3);
    
    add(lb);
   	lb.setFont(new Font("Times New Roman",Font.BOLD,15));
   	lb.setBounds(70,340,180,30);
   	lb.setForeground(Color.BLACK);
   	
	rb1=new JRadioButton("Active");
   	rb1.setBounds(168,340,74,25);
   	rb1.setBackground(Color.gray);
   	rb1.addActionListener(new ActionListener() {
   		public void actionPerformed(ActionEvent ae) {
   				status="Active";
   		}
   	});
   	
   	add(rb1);
   	rb2=new JRadioButton("Not Active");
   	rb2.setBackground(Color.gray);   	
   	rb2.setBounds(243,335,82,35);
   	rb2.addActionListener(new ActionListener() {
   		public void actionPerformed(ActionEvent ae) {
   				status="Not Active";
   		}
   	});
   	add(rb2);
   	bg1.add(rb1);
    bg1.add(rb2);
    
       add(b1);
       b1.setBounds(130,377,80,50);
       b1.addActionListener(new ActionListener() {
       	public void actionPerformed(ActionEvent ae) {
       		try {
       			Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
       	                "root", "Current-Root-Password");
       			Statement s1=con.createStatement();
       			String sqlins="update sign_up set teamname='"+tf1.getText()+"',region='"+tf2.getText()+"',phone_no='"+tf3.getText()+"',status='"+status+"' where scode="+code+" ;";
       		    s1.execute(sqlins);
       		}catch(SQLException sqle) {
       			System.out.println(sqle);
       		}
       		dispose();
       		User_profile up=new User_profile(code);
     			up.setTitle("Team Profile");
     			up.setVisible(true);
       	}
       });
   	
   	add(b2);
   	b2.setFont(new Font("Tahoma",Font.PLAIN,13));
   	b2.setForeground(Color.black);
   	b2.setBounds(5,5,60,50);
   	b2.addActionListener(new ActionListener() {
   		public void actionPerformed(ActionEvent ae) {
   			dispose();
       		User_profile up=new User_profile(code);
     			up.setTitle("Team Profile");
     			up.setVisible(true);
   		}
   	});
}
}
