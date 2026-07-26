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
public class turf_slot extends JFrame implements ItemListener{
	private static final long serialVersionUID = 1L;
	private JButton b1=new JButton("<--");
	private JButton b2=new JButton("Search");
	private JPanel jp1=new JPanel(); 
	private JScrollPane scrp;
	private JLabel lb1=new JLabel("Select date");
	private JComboBox jc1=new JComboBox();
	private JComboBox jc2=new JComboBox();
	private JComboBox jc3=new JComboBox();
	
	String date;
	int count;
public turf_slot(String turf_code,String scode) {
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
	try {
		Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
                "root", "Current-Root-Password");
		PreparedStatement st=(PreparedStatement) con.prepareStatement("select turf_name,t_region,t_contact from main_turf where turf_code=?");
		st.setString(1,turf_code);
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
	}catch(SQLException sqle) {
	   sqle.printStackTrace();
	}
	add(lb1);
	lb1.setFont(new Font("Times New Roman",Font.PLAIN,14));
	lb1.setBounds(15,110,180,30);
	lb1.setForeground(Color.BLACK);
	
	for(int i=0;i<=31;i++) {
		jc1.addItem(String.valueOf(i));
	}
	add(jc1);
	jc1.setBounds(80,110,45,25);
	for(int i=1;i<=12;i++) {
		jc2.addItem(String.valueOf(i));
	}
	add(jc2);
	jc2.setBounds(132,110,45,25);
	for(int i=2024;i<=2024;i++) {
		jc3.addItem(String.valueOf(i));
	}
	add(jc3);
	jc3.setBounds(180,110,60,25);
	
	jc1.addItemListener(this);
	jc2.addItemListener(this);
	jc3.addItemListener(this);
	
	b2.setBounds(255,110,80,25);	
	add(b2);
	b2.addMouseListener(new MouseListener() {
		public void mouseClicked(MouseEvent me) {}
		public void mouseEntered(MouseEvent me) {}
		public void mouseExited(MouseEvent me) {}
		
		public void mousePressed(MouseEvent me) {
			count=0;
			jp1.removeAll();
		}
		public void mouseReleased(MouseEvent me) {
			count++;
			if(count==1) {
			String tab=turf_code+"_"+b+"_"+a;
			try {
				Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
		                "root", "Current-Root-Password");
				String sqlins="SHOW TABLES LIKE '%"+tab+"%';";
				Statement s=con.createStatement();
				ResultSet rs=s.executeQuery(sqlins);
				jp1.setLayout(new GridLayout(5,4,0,0));
				if(rs.next()) {
					String sqlins4="select slot,ampm from "+tab+" where status='-';";
					ResultSet rs1=s.executeQuery(sqlins4);
					while(rs1.next()) {
					    String slot=rs1.getString(1);
					    String am=rs1.getString(2);
					    JButton jp3=new JButton(slot+" "+am);
					    jp3.addMouseListener(new MouseListener(){
					    	public void mouseEntered(MouseEvent me) {}
					    	public void mouseExited(MouseEvent me) {}
					    	public void mouseClicked(MouseEvent me) {
					    		       dispose();
					    		       Slot_book sb=new Slot_book(date,turf_code,tab,scode,slot,am);
					    		       sb.setTitle("Book slot");
					    		       sb.setVisible(true);
					    		}
					    	public void mousePressed(MouseEvent me) {}
					    	public void mouseReleased(MouseEvent me) {}
					    });
					    jp1.add(jp3);
					}
					
				}else {
					String sqlins2="create table "+tab+"(slot varchar(10),ampm varchar(3),status varchar(3));";
					Statement s1=con.createStatement();
					s1.executeUpdate(sqlins2);
					String am="am";
	                int x=5,y=6;
	                for(int i=1;i<=19;i++) {
					String sqlins3="insert into "+tab+" values('"+x+"-"+y+"','"+am+"','-');";
					Statement s2=con.createStatement();
					s2.executeUpdate(sqlins3);
					if(y==12) {
						y=1;
					am="pm";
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
	}});

	jp1.setBackground(Color.GRAY);
    scrp=new JScrollPane(jp1,JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
	scrp.setBounds(0,150,337,310);
	add(scrp);
}
String a,b,c;
public void itemStateChanged(ItemEvent ie) {
    a=(String)jc1.getSelectedItem();
    b=(String)jc2.getSelectedItem();
    c=(String)jc3.getSelectedItem();
	date=a+"-"+b+"-"+c;
	
}
}
