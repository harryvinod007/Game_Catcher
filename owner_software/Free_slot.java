package owner_software;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import game_catcher.Tournament;
import game_catcher.turf_book;
public class Free_slot extends JFrame {
	private JTextField tf1=new JTextField(40);
	private JTextField tf2=new JTextField(40);
	private JLabel lb1=new JLabel("Team name ");
	private JLabel lb2=new JLabel("Phone number");
	private JLabel lb3=new JLabel("Free Slot");
	private JLabel lb4;
	private JLabel lb5=new JLabel("Manual Booking");
	private JButton b1=new JButton("<--");
	private JButton b2=new JButton("Book");
	private JOptionPane jop=new JOptionPane();
	public Free_slot(String tab,String tcode,String slot,String am,String tname)
	{
		add(lb1);
		add(lb2);
		add(tf1);
		add(tf2);
		lb1.setFont(new Font("Tahoma",Font.BOLD,13));
		lb2.setFont(new Font("Tahoma",Font.BOLD,13));
		lb1.setForeground(Color.black);
		lb2.setForeground(Color.black);
		lb1.setBounds(30,120,110,40);
		tf1.setBounds(150,130,120,20);
		lb2.setBounds(30,225,110,40);
		tf2.setBounds(150,232,120,20);
		lb4=new JLabel(slot+" "+am);
		add(lb3);
		lb3.setFont(new Font("Times New Roman",Font.PLAIN,25));
		lb3.setBounds(125,40,180,30);
		lb3.setForeground(Color.BLACK);
		add(lb4);
		lb4.setFont(new Font("Tahoma",Font.PLAIN,12));
		lb4.setBounds(140,65,150,15);
		lb4.setForeground(Color.BLACK);
		
		add(lb5);
		lb5.setFont(new Font("Tahoma",Font.PLAIN,14));
		lb5.setBounds(30,90,150,18);
		lb5.setForeground(Color.BLACK);
		
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(450, 190, 350, 500);                    //creating frame
		setLayout(null);
		getContentPane().setBackground(Color.GRAY);
		
		
		add(b1);
		b1.setFont(new Font("Tahoma",Font.PLAIN,13));
		b1.setForeground(Color.black);
		b1.setBounds(5,5,60,50);
		b1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ae) {
				dispose();
				OwnerHome_page hp=new OwnerHome_page(tcode,tname);
				hp.setTitle("welcome "+tname);
				hp.setVisible(true);
			}
		});
		add(b2);
		b2.setBounds(120,350,80,50);
		b2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ae) {
				String team=tf1.getText();
				String no=tf2.getText();
				try {
					Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
			                "root", "Current-Root-Password");
					
				    PreparedStatement st=(PreparedStatement) con.prepareStatement("insert into slot_booked values(?,?,?,?,?,?,?)");
				    PreparedStatement st1=(PreparedStatement) con.prepareStatement("update "+tab+" set status='+' where slot=? and ampm=?;");
				    st1.setString(1, slot);
				    st1.setString(2, am);
				    st1.executeUpdate();
				    st.setString(1,tcode);
				    st.setString(2,tab);
				    st.setString(3,slot);
				    st.setString(4,null);
				    st.setString(5,am);
				    st.setString(6,team);
				    st.setString(7,no);
				    st.executeUpdate();
				    dispose();
				    OwnerHome_page hp=new OwnerHome_page(tcode,tname);
					hp.setTitle("welcome "+tname);
					hp.setVisible(true); 
				    jop.showMessageDialog(b2,"slot is booked"); 
				    jop.setBounds(500,250,200,100);
					}catch(SQLException sqle) {
						sqle.printStackTrace();
					}
			}
		});
	}
}
