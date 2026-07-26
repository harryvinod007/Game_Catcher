package owner_software;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import game_catcher.turf_book;
public class Confirm extends JFrame {
	private JButton b1=new JButton("<--");
	private JButton b2=new JButton("Confirm");
	private JButton b3=new JButton("Cancel");
	private JOptionPane jop=new JOptionPane();
	private JLabel lb3=new JLabel("Confirm Booking");
	private JLabel lb4;
	int scode;
public Confirm(String tab,String slot,String am,String turf_code,String tname)
	{	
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
				OwnerHome_page hp=new OwnerHome_page(turf_code,tname);
				hp.setTitle("welcome "+tname);
				hp.setVisible(true);
			}
		});
		add(lb3);
		lb3.setFont(new Font("Times New Roman",Font.PLAIN,25));
		lb3.setBounds(90,40,180,30);
		lb3.setForeground(Color.BLACK);
		lb4=new JLabel(slot+" "+am);
		add(lb4);
		lb4.setFont(new Font("Tahoma",Font.PLAIN,12));
		lb4.setBounds(140,65,150,15);
		lb4.setForeground(Color.BLACK);
		try {
			Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
	                "root", "Current-Root-Password");
			String sqlins="select team_name,contact_no from slot_confirmed where tabel=? and slot=? and ampm=?;";
			PreparedStatement st=(PreparedStatement) con.prepareStatement(sqlins);
			st.setString(1, tab);
			st.setString(2,slot);
			st.setString(3, am);
			ResultSet rs=st.executeQuery();
			if(rs.next()) {
				String team=rs.getString(1);
				String number=rs.getString(2);
				JLabel lb1=new JLabel("Team name    :"+team);
				JLabel lb2=new JLabel("Contact no   :"+number);
				add(lb1);
				add(lb2);
				lb1.setFont(new Font("Tahoma",Font.BOLD,14));
				lb2.setFont(new Font("Tahoma",Font.BOLD,14));
				lb1.setForeground(Color.black);
				lb2.setForeground(Color.black);
				lb1.setBounds(77,140,180,40);
				lb2.setBounds(77,220,220,40);
			}
		}catch(SQLException sqle) {
			sqle.printStackTrace();
		}
		try {
		Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
                "root", "Current-Root-Password");
		String sqlins1="select scode from slot_confirmed where tabel=? and slot=? and ampm=?;";
		PreparedStatement st=(PreparedStatement) con.prepareStatement(sqlins1);
		st.setString(1, tab);
		st.setString(2,slot);
		st.setString(3, am);
		ResultSet rs=st.executeQuery();
		if(rs.next()) {
			scode=rs.getInt(1);
		}
		}catch(SQLException sqle) {
			sqle.printStackTrace();
		}
		add(b2);
		b2.setBounds(80,345,80,50);
		b2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ae) {
				try {
					Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
			                "root", "Current-Root-Password");
					String sqlins1="select scode,team_name,contact_no from slot_confirmed where tabel=? and slot=? and ampm=?;";
					PreparedStatement st=(PreparedStatement) con.prepareStatement(sqlins1);
					st.setString(1, tab);
					st.setString(2,slot);
					st.setString(3, am);
					ResultSet rs=st.executeQuery();
					if(rs.next()) {
						String team=rs.getString(2);
						String no=rs.getString(3);
						PreparedStatement st1=(PreparedStatement) con.prepareStatement("insert into slot_booked values(?,?,?,?,?,?,?);");
						st1.setString(1, turf_code);
						st1.setString(2,tab);
						st1.setString(3,slot);
						st1.setInt(4,scode);
						st1.setString(5,am);
						st1.setString(6, team);
						st1.setString(7, no);
						st1.executeUpdate();
					}
					dispose();
				    OwnerHome_page hp=new OwnerHome_page(turf_code,tname);
					hp.setTitle("Welcome "+tname);
					hp.setVisible(true);
					String sqlins2="update "+tab+" set status='+' where slot='"+slot+"' and ampm='"+am+"';";
					Statement som=con.createStatement();
					String st2="insert into turf_notifications  values('"+scode+"','booked','unseen','"+turf_code+"','"+slot+"','"+am+"');";
					som.execute(st2);
					Statement s=con.createStatement();
					s.execute(sqlins2);
					String sql="delete from slot_confirmed where tabel='"+tab+"' and slot='"+slot+"' and ampm='"+am+"';";
					Statement s2=con.createStatement();
					s2.execute(sql);
					}catch(SQLException sqle) {
						sqle.printStackTrace();
					}
			
			}});
		
		add(b3);
		b3.setBounds(170,345,80,50);
		b3.setBackground(Color.red);
		b3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ae) {
				try {
					Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
			                "root", "Current-Root-Password");
					Statement s1=con.createStatement();
				    int input=jop.showConfirmDialog(b2,"cancel "+slot+" "+am+" booking ?"); 
				    if(input==0) {
				    	dispose();
				    	Statement som=con.createStatement();
						String st2="insert into turf_notifications  values('"+scode+"','canceled','unseen','"+turf_code+"','"+slot+"','"+am+"');";
						som.execute(st2);
				    	String sqlins="delete from slot_confirmed where tabel='"+tab+"' and slot='"+slot+"' and ampm='"+am+"';";
					    s1.execute(sqlins);
					    OwnerHome_page hp=new OwnerHome_page(turf_code,tname);
						hp.setTitle("Welcome "+tname);
						hp.setVisible(true);
						String sqlins1="update "+tab+" set status='-' where slot='"+slot+"' and ampm='"+am+"';";
						s1.execute(sqlins1);
						
				    }
				    jop.setBounds(530,220,200,100);
					}catch(SQLException sqle) {
						sqle.printStackTrace();
					}
			}});
		}
}