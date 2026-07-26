package game_catcher;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
public class Register extends JFrame {
	private static final long serialVersionUID = 1L;
	private JButton b1=new JButton("<--");
	private JButton b2=new JButton("submit");
	private JLabel lb1=new JLabel("Team name");
	private JLabel lb2=new JLabel("Phone number");
	private JLabel lb3;
	private JTextField tf1=new JTextField(40);
	private JTextField tf2=new JTextField(40);
	private JOptionPane jop=new JOptionPane();
	
	public Register(String t_code,String scode,String team) {
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(450, 190, 350, 500);                    //creating frame
		setLayout(null);
		getContentPane().setBackground(Color.GRAY);
		
		add(b1);
		add(b2);
		add(lb1);
		add(lb2);
		add(tf1);
		add(tf2);
		
		lb3=new JLabel(team);
		lb3.setFont(new Font("Times New Roman",Font.PLAIN,25));
		lb3.setForeground(Color.black);
		lb3.setBounds(105,40,180,30);
		add(lb3);
		
		b1.setFont(new Font("Tahoma",Font.PLAIN,13));
		b1.setForeground(Color.black);
		b1.setBounds(5,5,60,50);
		b1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ae) {
				Tournament re=new Tournament(scode);
				re.setTitle("Tournament");
				re.setVisible(true);
			}
		});
		lb1.setFont(new Font("Tahoma",Font.PLAIN,15));
		lb2.setFont(new Font("Tahoma",Font.PLAIN,15));
		lb1.setForeground(Color.black);
		lb2.setForeground(Color.black);
		lb1.setBounds(30,120,90,40);
		tf1.setBounds(140,130,120,25);
		lb2.setBounds(30,230,100,40);
		tf2.setBounds(140,232,120,25);
		b1.setFont(new Font("Tahoma",Font.PLAIN,15));
		b1.setForeground(Color.black);
		b2.setBounds(120,350,80,50);
		b2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ae) {
				String team=tf1.getText();
				String no=tf2.getText();
				try {
					Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
			                "root", "Current-Root-Password");
					
				    PreparedStatement st=(PreparedStatement) con.prepareStatement("insert into registration values(?,?,?,?)");
				    
				    st.setString(1,team);
				    st.setString(2,no);
				    st.setString(3,t_code);
				    st.setString(4,scode);
				    st.executeUpdate();
				    dispose();
				    Tournament re=new Tournament(scode);
					re.setTitle("Tournament");
					re.setVisible(true); 
				    jop.showMessageDialog(b1,"you will be notified soon"); 
				    jop.setBounds(500,250,200,100);
					}catch(SQLException sqle) {
						sqle.printStackTrace();
					}
			}
		});
	}
}
