package game_catcher;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.Border;
public class Notifications extends JFrame {
private static final long serialVersionUID = 1L;
private JButton b1=new JButton("<--");
private JPanel jp1=new JPanel();
private JPanel jp2=new JPanel();
private JPanel jp3=new JPanel();
private JPanel jp4=new JPanel();
private JPanel jp5=new JPanel();
private JScrollPane scrp;
private JLabel l1;
JPanel jp;
JLabel no=new JLabel("");
JLabel no1=new JLabel("");
JLabel no2=new JLabel("");
JLabel noti=new JLabel("");
JLabel h1=new JLabel("Turf");
JLabel h2=new JLabel("Tournament");
String tcode,slot,am,tname,count;
JLabel lb1;
JLabel lb;
int scount;
JLabel lb4;
public Notifications(String code) {
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	setBounds(450, 190, 350, 500);                    //creating frame
	setLayout(null);
	getContentPane().setBackground(Color.GRAY);
	
	add(jp1);
	jp1.setBounds(0,0,336,70);
	jp1.setBackground(Color.BLACK);
	jp1.setLayout(new GridLayout(1,4,0,0));
	
	jp1.add(b1);
	b1.setFont(new Font("Tahoma",Font.PLAIN,13));
	b1.setForeground(Color.black);
	b1.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent ae) {
			try {
    		Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
	                "root", "Current-Root-Password");
			PreparedStatement st1=(PreparedStatement) con.prepareStatement("update turf_notifications set status='seen' where scode=?;");
			st1.setString(1, code);
			st1.executeUpdate();
			PreparedStatement st2=(PreparedStatement) con.prepareStatement("update tournament_noti set status='seen' where scode=?;");
			st2.setString(1, code);
			st2.executeUpdate();
			dispose();
			Home_page hp=new Home_page(code);
			hp.setTitle("Home Page");
			hp.setVisible(true);
			}catch(SQLException sqle) {
    			sqle.printStackTrace();
    		}
		}
	});
	
	add(jp3);
	jp3.setLayout(new GridLayout(1,2,0,0));
	jp3.setBounds(0,70,337,40);
	jp3.add(jp4);
    jp4.addMouseListener(new MouseListener() {
    	public void mouseEntered(MouseEvent me) {}
    	public void mouseReleased(MouseEvent me) {}
    	public void mouseExited(MouseEvent me) {}
    	public void mousePressed(MouseEvent me) {}
		public void mouseClicked(MouseEvent me) {
			scount=0;
			scount++;
			if(scount==1) {
			jp1.remove(noti);
			jp2.removeAll();
    		jp4.setBackground(Color.LIGHT_GRAY);
    		jp5.setBackground(Color.white);
    		try {
    		Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
	                "root", "Current-Root-Password");
    		PreparedStatement st=(PreparedStatement) con.prepareStatement("select turf_code,slot,ampm from turf_notifications where scode=? and status='unseen'");
    		PreparedStatement s2=(PreparedStatement) con.prepareStatement("select count(*) from turf_notifications where scode=? and status='unseen'");
    		st.setString(1,code);
    		ResultSet rs=st.executeQuery();
    		s2.setString(1,code);
    		ResultSet rs2=s2.executeQuery();
    		if(rs2.next()) {    
    			count=rs2.getString(1);
    			noti=new JLabel(count+" Notification");
    			noti.setForeground(Color.white);
    			noti.setFont(new Font("Tahoma",Font.BOLD,8));
    			jp1.add(noti);
    		}
    		if(Integer.parseInt(count)>=1) {
    		while(rs.next()) {
    			tcode=rs.getString(1);
    			slot =rs.getString(2);
    			am =rs.getString(3);
    			lb1=new JLabel("Your Booking for "+slot+" "+am+" has been confirmed.");
    			lb1.setFont(new Font("Tahoma",Font.PLAIN,12));
    			lb1.setForeground(Color.black);
        		PreparedStatement st1=(PreparedStatement) con.prepareStatement("select turf_name from main_turf where turf_code=?");
        		st1.setString(1,tcode);
        		ResultSet rs1=st1.executeQuery();
        		if(rs1.next()) {
        			tname=rs1.getString(1);
        		}
    			lb=new JLabel(tname);
    			lb.setFont(new Font("Times new Roman",Font.BOLD,13));
    			lb.setForeground(Color.black);
    			jp=new JPanel();
    			jp.setLayout(new GridLayout(2,2,0,0));
    			lb4=new JLabel("");
    			jp.setBorder(BorderFactory. createLineBorder(Color. black));
    			JPanel jp5=new JPanel();
                jp5.setLayout(new GridLayout(1,3,0,0));
                JLabel lb7=new JLabel("");
                JButton b2=new JButton("OK");
                JLabel lb6=new JLabel("");
    			jp.add(lb);
    			jp.add(lb4);
    			jp.add(lb1);
    			jp5.add(lb7);
                jp5.add(b2);
                jp5.add(lb6);
                jp.add(jp5);
    			jp2.add(jp);
    		}   
    		}else {
    			l1=new JLabel("No new Notifications..");
    			l1.setFont(new Font("Tahoma",Font.PLAIN,12));
    		    l1.setForeground(Color.BLACK);
    			jp2.add(l1);
    		}
    		}catch(SQLException sqle) {
    			sqle.printStackTrace();
    		}
    		
		}
		}
    });
    jp2.setLayout(new GridLayout(10,0,0,0));
	jp4.add(h1);
	h1.setForeground(Color.BLACK);
	h1.setFont(new Font("Times new Roman",Font.BOLD,15));
	jp3.add(jp5);
	jp5.addMouseListener(new MouseListener() {
	    	public void mouseEntered(MouseEvent me) {}
	    	public void mouseReleased(MouseEvent me) {}
	    	public void mouseExited(MouseEvent me) {}
	    	public void mousePressed(MouseEvent me) {}
			public void mouseClicked(MouseEvent me) {
				scount=0;
				scount++;
				if(scount==1) {
				jp1.remove(noti);
				jp2.removeAll();
	    		jp5.setBackground(Color.LIGHT_GRAY);
	    		jp4.setBackground(Color.white);
	    		try {
	    		Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
		                "root", "Current-Root-Password");
	    		PreparedStatement st=(PreparedStatement) con.prepareStatement("select tcode from tournament_noti where scode=?");
	    		PreparedStatement s2=(PreparedStatement) con.prepareStatement("select count(*) from tournament_noti where scode=?");
	    		st.setString(1,code);
	    		ResultSet rs=st.executeQuery();
	    		s2.setString(1,code);
	    		ResultSet rs2=s2.executeQuery();
	    		if(rs2.next()) {    
	    			count=rs2.getString(1);
	    			noti=new JLabel(count+" Notification");
	    			noti.setForeground(Color.white);
	    			noti.setFont(new Font("Tahoma",Font.BOLD,8));
	    			jp1.add(noti);
	    		}	
	    		if(Integer.parseInt(count)>=1) {    		
	    		while(rs.next()) {
	    			tcode=rs.getString(1);
	    			lb1=new JLabel("you have succesfully registered for the tournament!");
	    			lb1.setFont(new Font("Tahoma",Font.PLAIN,12));
	    			lb1.setForeground(Color.black);
	        		PreparedStatement st1=(PreparedStatement) con.prepareStatement("select tournament_name from tournament where t_code=?");
	        		st1.setString(1,tcode);
	        		ResultSet rs1=st1.executeQuery();
	        		if(rs1.next()) {
	        			tname=rs1.getString(1);
	        		}
	    			lb=new JLabel(tname);
	    			lb.setFont(new Font("Times new Roman",Font.BOLD,13));
	    			lb.setForeground(Color.black);
	    			jp=new JPanel();
	    			jp.setLayout(new GridLayout(2,2,0,0));
	    			JPanel jp5=new JPanel();
	                jp5.setLayout(new GridLayout(1,3,0,0));
	                JLabel lb7=new JLabel("");
	                JButton b2=new JButton("OK");
	                JLabel lb6=new JLabel("");
	    			lb4=new JLabel("");
	    			jp.setBorder(BorderFactory. createLineBorder(Color. black));
	    			jp.add(lb);
	    			jp.add(lb4);
	    			jp.add(lb1);
	    			jp5.add(lb7);
	                jp5.add(b2);
	                jp5.add(lb6);
	                jp.add(jp5);
	    			jp2.add(jp);
	    		} 
	    		}else {
	    			l1=new JLabel("No new Notifications..");
	    			l1.setFont(new Font("Tahoma",Font.PLAIN,12));
	    		    l1.setForeground(Color.BLACK);
	    			jp2.add(l1);
	    		}
				
			}catch(SQLException sqle) {
    			sqle.printStackTrace();
    		}
				}	
			}
		});
	jp5.add(h2);
	h2.setForeground(Color.BLACK);
	h2.setFont(new Font("Times new Roman",Font.BOLD,15));
	jp4.setBorder(BorderFactory. createLineBorder(Color. black));
	jp5.setBorder(BorderFactory. createLineBorder(Color. black));
	
	
	jp1.add(no);
	jp1.add(no1);
	jp1.add(no2);
	jp2.setBackground(Color.GRAY);
    scrp=new JScrollPane(jp2,JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
	scrp.setBounds(0,112,337,355);
	add(scrp);
	
	
}
}
