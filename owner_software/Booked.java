package owner_software;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import game_catcher.turf_book;
public class Booked extends JFrame {
	private JButton b1=new JButton("<--");
	private JButton b2=new JButton("Cancel");
	private JOptionPane jop=new JOptionPane();
	private JLabel lb3=new JLabel("Booked slot");
	private JLabel lb4;
public Booked(String turf_code,String tname,String tab,String slot,String am) {
	
	
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	setBounds(450, 190, 350, 500);                    //creating frame
	setLayout(null);
	getContentPane().setBackground(Color.GRAY);
	
	add(lb3);
	lb3.setFont(new Font("Times New Roman",Font.PLAIN,25));
	lb3.setBounds(114,40,180,30);
	lb3.setForeground(Color.BLACK);
	lb4=new JLabel(slot+" "+am);
	add(lb4);
	lb4.setFont(new Font("Tahoma",Font.PLAIN,12));
	lb4.setBounds(140,65,150,15);
	lb4.setForeground(Color.BLACK);
	
	add(b1);
	b1.setForeground(Color.black);
	b1.setBounds(5,5,60,50);
	b1.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent ae) {
			dispose();
			OwnerHome_page hp=new OwnerHome_page(turf_code,tname);
			hp.setTitle("Welcome "+tname);
			hp.setVisible(true);
		}
	});
	try {
		Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
                "root", "Current-Root-Password");
		String sqlins="select team_name,contact_no from slot_booked where turf_table=? and slot=? and ampm=?;";
		PreparedStatement st=(PreparedStatement) con.prepareStatement(sqlins);
		st.setString(1, tab);
		st.setString(2,slot);
		st.setString(3, am);
		ResultSet rs=st.executeQuery();
		if(rs.next()) {
			String team=rs.getString(1);
			String number=rs.getString(2);
			JLabel lb1=new JLabel("Team name    :  "+team);
			JLabel lb2=new JLabel("Contact no    :  "+number);
			add(lb1);
			add(lb2);
			lb1.setFont(new Font("Tahoma",Font.BOLD,14));
			lb2.setFont(new Font("Tahoma",Font.BOLD,14));
			lb1.setForeground(Color.black);
			lb2.setForeground(Color.black);
			lb1.setBounds(77,140,180,40);
			lb2.setBounds(63,220,220,40);
		}
	}catch(SQLException sqle) {
		sqle.printStackTrace();
	}
	add(b2);
	b2.setBounds(120,350,85,50);
	b2.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent ae) {
			try {
				Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
		                "root", "Current-Root-Password");
				Statement s1=con.createStatement();
			    int input=jop.showConfirmDialog(b2,"cancel "+slot+" "+am+" booking ?"); 
			    if(input==0) {
			    	dispose();
			    	
			    	String sqlins="delete from slot_booked where turf_table='"+tab+"' and slot='"+slot+"' and ampm='"+am+"';";
				    s1.execute(sqlins);
				    OwnerHome_page hp=new OwnerHome_page(turf_code,tname);
					hp.setTitle("Welcome "+tname);
					hp.setVisible(true);
					String sqlins1="update "+tab+" set status='-' where slot='"+slot+"' and ampm='"+am+"';";
					s1.execute(sqlins1);
			    }
			    jop.setBounds(530,180,200,100);
				}catch(SQLException sqle) {
					sqle.printStackTrace();
				}
		}
	});
}

}
