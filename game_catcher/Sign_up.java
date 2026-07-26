package game_catcher;
import java.awt.*;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;


public class Sign_up extends JFrame implements ActionListener{
	
private static final long serialVersionUID = 1L;
private JLabel lb1=new JLabel("Sign up your team!!");
private JLabel lb2=new JLabel("Team name");
private JLabel lb3=new JLabel("Region");
private JLabel lb4=new JLabel("Contact no");
private JLabel lb5=new JLabel("Secret code");
private JLabel lb6=new JLabel("If account already created");

private JTextField tf1=new JTextField(20);
private JTextField tf2=new JTextField(20);
private JTextField tf3= new JTextField(10);
private JTextField tf4=new JTextField(10);

private JButton b1=new JButton("SIGN UP");
private JButton b2=new JButton("LOG IN");

private JPanel jp=new JPanel();

Sign_up()
{
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //adding panel 
	setBounds(450, 190, 350, 500);
	setContentPane(jp);
	jp.setBorder(new EmptyBorder(5,5,5,5));
	jp.setBackground(Color.gray);
	jp.setLayout(null);
	
	lb1.setForeground(Color.BLACK);
	lb1.setFont(new Font("Times New Roman",Font.BOLD,20));   //adding label
	lb1.setBounds(85, 13, 200, 25);
	jp.add(lb1);
	lb2.setForeground(Color.BLACK);
	lb2.setFont(new Font("Tahoma",Font.PLAIN,17));  //adding label
	lb2.setBounds(15,80,100,20);
	jp.add(lb2);
	 
	tf1.setFont(new Font("Tahoma",Font.PLAIN,17));  //adding textfield
	tf1.setBounds(120,80,200,25);
	jp.add(tf1);
	lb3.setForeground(Color.BLACK);
	lb3.setFont(new Font("Tahoma",Font.PLAIN,17)); //adding label
	lb3.setBounds(17,125,100,20);
	jp.add(lb3);
	
	tf2.setFont(new Font("Tahoma",Font.PLAIN,17));  //adding textfield
	tf2.setBounds(120,125,200,25);
	jp.add(tf2);
	lb4.setForeground(Color.BLACK);
	lb4.setFont(new Font("Tahoma",Font.PLAIN,17)); //adding label
	lb4.setBounds(17,170,100,20);
	jp.add(lb4);
	
	tf3.setFont(new Font("Tahoma",Font.PLAIN,17));  //adding textfield
	tf3.setBounds(120,170,200,25);
	jp.add(tf3);
	lb5.setForeground(Color.BLACK);
	lb5.setFont(new Font("Tahoma",Font.PLAIN,17)); //adding label
	lb5.setBounds(17,215,100,20);
	jp.add(lb5);
	
	tf4.setFont(new Font("Tahoma",Font.PLAIN,17));  //adding textfield
	tf4.setBounds(120,215,200,25);
	jp.add(tf4);
	
	b1.setFont(new Font("Tahoma",Font.BOLD,17));
	b1.setBounds(115,275,110,50);                     //adding button
	jp.add(b1);
	b1.addActionListener(this);
	lb6.setForeground(Color.BLACK);
	lb6.setFont(new Font("Tahoma",Font.PLAIN,13)); //adding label
	lb6.setBounds(95,345,160,20);
	jp.add(lb6);
	
	b2.setFont(new Font("Tahoma",Font.BOLD,17));
	b2.setBounds(115,380,110,50);                     //adding button
	jp.add(b2);
	b2.addActionListener(this);;
	
}
	public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Sign_up frame = new Sign_up();
                    frame.setVisible(true);
                    frame.setTitle("sign up page");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
	

public void actionPerformed(ActionEvent ae)
{
	if(ae.getSource()==b1)
	{
		try {
		String tn=tf1.getText();
		String reg=tf2.getText();                     //updating sign up table and opening home page
		String contact=tf3.getText();
		String sc=tf4.getText();
		
		Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
                "root", "Current-Root-Password");
	    
	    PreparedStatement st=(PreparedStatement) con.prepareStatement("Insert into sign_up values(?,?,?,?,?)");
	    
	    st.setString(1,sc);
	    st.setString(2,tn);
	    st.setString(3,contact);
	    st.setString(4,reg);
	    st.setString(5,"active");
	    st.executeUpdate();
	    
	    dispose();
	    Home_page ah=new Home_page(sc);
	    ah.setTitle("Home Page");
	    ah.setVisible(true);
	    JOptionPane.showMessageDialog(b1,"you have successfully signed in");
	    
		}catch(SQLException sqle) {
			sqle.printStackTrace();
		}
		
	}
	if(ae.getSource()==b2)
	{
		dispose();
		Log_in l1=new Log_in();
		l1.setTitle("Log in");
		l1.setVisible(true);
	}
}

}
