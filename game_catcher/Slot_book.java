package game_catcher;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;

import java.sql.*;
import javax.swing.*;
public class Slot_book extends JFrame {
	private static final long serialVersionUID = 1L;
	private JButton b1=new JButton("<--");
	private JButton b2=new JButton("BOOK");
	private JOptionPane jop=new JOptionPane();
	String tname;
	String phno;
public Slot_book(String date,String t_code,String tab,String scode,String slot,String am) {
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
			turf_book tb=new turf_book(scode);
			tb.setTitle("Turf Booking");
			tb.setVisible(true);
		}
	});
	add(b2);
	b2.setBounds(120,350,80,50);
	b2.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent ae) {
			try {
				Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
		                "root", "Current-Root-Password");
				PreparedStatement st1=(PreparedStatement) con.prepareStatement("select teamname,phone_no from sign_up where scode=?");
				st1.setString(1, scode);
				ResultSet rs1=st1.executeQuery();
				if(rs1.next()) {
				    tname=rs1.getString(1);
					phno=rs1.getString(2);
				}
				PreparedStatement st=(PreparedStatement) con.prepareStatement("insert into slot_confirmed values(?,?,?,?,?,?,?)");
				st.setString(1, t_code);
				st.setString(2,tab);
				st.setString(3,slot);
				st.setString(4,scode);
				st.setString(5,am);
				st.setString(6,tname);
				st.setString(7,phno);
				st.executeUpdate();
				String Sqlins2="update "+tab+" set status='=' where slot='"+slot+"' and ampm='"+am+"';";
				Statement s1=con.createStatement();
				s1.executeUpdate(Sqlins2);
			}catch(SQLException sqle) {
				sqle.printStackTrace();
			}
			  dispose();
			    turf_book tb=new turf_book(scode);
			    tb.setTitle("Turf Booking");
				tb.setVisible(true);
			    jop.showMessageDialog(b1,"you will be notified soon"); 
			    jop.setBounds(500,250,200,100);	
		}
	});
	try {
		Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
                "root", "Current-Root-Password");
		PreparedStatement st=(PreparedStatement) con.prepareStatement("select turf_name,t_region,t_contact from main_turf where turf_code=?");
		st.setString(1,t_code);
		ResultSet rs=st.executeQuery();
		if(rs.next()) {
			String name=rs.getString(1);
			String reg=rs.getString(2);
			String contact=rs.getString(3);
			JLabel l1=new JLabel(name);
			JLabel l2=new JLabel(reg);
			JLabel l3=new JLabel(contact);
			add(l1);
			l1.setFont(new Font("Times New Roman",Font.PLAIN,17));
			l1.setBounds(110,40,180,25);
			l1.setForeground(Color.BLACK);
			add(l2);
			l2.setFont(new Font("Tahoma",Font.PLAIN,12));
			l2.setBounds(130,65,150,15);
			l2.setForeground(Color.BLACK);
			add(l3);
			l3.setFont(new Font("Tahoma",Font.PLAIN,12));
			l3.setBounds(134,80,150,15);
			l3.setForeground(Color.BLACK);
			
		}
		JLabel lb1=new JLabel("date     :     "+date);
		add(lb1);
		lb1.setFont(new Font("Tahoma",Font.BOLD,14));
		lb1.setBounds(90,185,170,25);
		lb1.setForeground(Color.BLACK);
		JLabel lb2=new JLabel("Slot     :     "+slot+" "+am);
		add(lb2);
		lb2.setFont(new Font("Tahoma",Font.BOLD,14));
		lb2.setBounds(95,220,170,25);
		lb2.setForeground(Color.BLACK);
		
		
		String sqlins="show tables like '"+t_code+"_rate';";
		Statement s1=con.createStatement();
		ResultSet rs5=s1.executeQuery(sqlins);
		if(rs5.next()) {
		String sql="select rate from "+t_code+"_rate where slot='"+slot+"' and ampm='"+am+"';";
		Statement s=con.createStatement();
		ResultSet rs1=s.executeQuery(sql);
		if(rs1.next()) {
			JLabel lb3=new JLabel("Rate       :     "+String.valueOf(rs1.getInt(1))+" Rs");
			add(lb3);
			lb3.setFont(new Font("Tahoma",Font.BOLD,14));
			lb3.setBounds(90,255,170,25);
			lb3.setForeground(Color.BLACK);
		}
		}else {
			String sqlins1="create table "+t_code+"_rate(slot varchar(7) not null,ampm varchar(3) not null,rate int not null);";
			Statement s3=con.createStatement();
			s3.execute(sqlins1);
			String a1="am";
	        int x=5,y=6;
	        for(int i=1;i<=19;i++) {
			String sqlins2="insert into "+t_code+"_rate values('"+x+"-"+y+"','"+a1+"','1000');";
			Statement s4=con.createStatement();
			s4.executeUpdate(sqlins2);
			if(y==12) {
				y=1;
			a1="pm";
			}
			else
				y++;
			if(x==12) 
				x=1;
			else
			   x++;
		}
		}
	}catch(SQLException sqle) {
	   sqle.printStackTrace();
	}
}
}
