package owner_software;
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

import game_catcher.Home_page;
import game_catcher.Sign_up;
public class OwnerLog_in extends JFrame implements ActionListener{
	private static final long serialVersionUID = 1L;
	private JLabel lb1=new JLabel("LOG IN");
	private JLabel lb2=new JLabel("User name");
	private JLabel lb3=new JLabel("Password");
	
	private JTextField tf1=new JTextField(20);
	private JPasswordField tf2=new JPasswordField(10);
	
	private JButton b1=new JButton("LOG IN");
	private JPanel jp=new JPanel();
	String turf_code="H001";
	public static void main(String[] args) {
		 EventQueue.invokeLater(new Runnable() {
	            public void run() {
	                try {
	                	OwnerLog_in frame = new OwnerLog_in();
	                    frame.setVisible(true);
	                    frame.setTitle("log in");
	                } catch (Exception e) {
	                    e.printStackTrace();
	                }
	            }
	        });

	}
	
OwnerLog_in(){
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //adding panel 
	setBounds(450, 190, 350, 500);
	jp.setBorder(new EmptyBorder(5,5,5,5));
	setContentPane(jp);
	jp.setBackground(Color.gray);
	jp.setLayout(null);
	
	lb1.setForeground(Color.BLACK);
	lb1.setFont(new Font("Times New Roman",Font.PLAIN,20));   //adding label
	lb1.setBounds(140, 13, 200, 25);
	jp.add(lb1);
	lb2.setForeground(Color.BLACK);
	lb2.setFont(new Font("Tahoma",Font.PLAIN,17));  //adding label
	lb2.setBounds(15,100,100,20);
	jp.add(lb2);
	
	tf1.setFont(new Font("Tahoma",Font.PLAIN,17));  //adding textfield
	tf1.setBounds(120,100,200,25);
	jp.add(tf1);
	lb3.setForeground(Color.BLACK);
	lb3.setFont(new Font("Tahoma",Font.PLAIN,17)); //adding label
	lb3.setBounds(17,180,100,20);
	jp.add(lb3);
	
	tf2.setFont(new Font("Tahoma",Font.PLAIN,17));  //adding textfield
	tf2.setBounds(120,180,200,25);
	jp.add(tf2);
	
	b1.setFont(new Font("Tahoma",Font.PLAIN,17));
	b1.setBounds(115,275,110,50);                     //adding button
	jp.add(b1);
	b1.addActionListener(this);
}
public void actionPerformed(ActionEvent ae)
{                                                                   //logged in and sent to home page
       try {
		String user=tf1.getText();
		String password=String.valueOf(tf2.getPassword());
		Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
                "root", "Current-Root-Password");
		
	    PreparedStatement st=(PreparedStatement) con.prepareStatement("Select turf_name,user,t_password from main_turf where user=? and t_password=?");
	    
	    st.setString(1,user);
	    st.setString(2,password);
	    ResultSet rs=st.executeQuery();
	    if(rs.next())
	    {
	    String tname=rs.getString(1);
	    dispose();
	    OwnerHome_page hp=new OwnerHome_page(turf_code,tname);
	    hp.setTitle("welcome "+tname);
	    hp.setVisible(true);
	    JOptionPane.showMessageDialog(b1,"you have successfully logged in");
	    }
	    else
	    	JOptionPane.showMessageDialog(b1,"Wrong username or password"); 
		}catch(SQLException sqle) {
			sqle.printStackTrace();
		}
		
}
}

