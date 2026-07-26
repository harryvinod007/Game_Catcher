package owner_software;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.Border;
public class OwnerHome_page extends JFrame implements ItemListener
{
	private static final long serialVersionUID = 1L;
	private JButton b2=new JButton("Search");
	private JPanel jp1=new JPanel(); 
	private JPanel jp2=new JPanel();
	private JScrollPane scrp;
	private JLabel lb1=new JLabel("Select date");
	private JComboBox jc1=new JComboBox();
	private JComboBox jc2=new JComboBox();
	private JComboBox jc3=new JComboBox();
	private JLabel lb4=new JLabel(":");
	private JLabel lb5=new JLabel("Profile");
	private JLabel lb6=new JLabel("Slot Rate");
	JPanel jp3=new JPanel();
	JPanel jp4=new JPanel();
	JPanel jp5=new JPanel();
	JLabel l1;
	
	String date;
	int count;
public OwnerHome_page(String turf_code,String tname) 
{
	add(lb4);
	lb4.setFont(new Font("Tahoma",Font.BOLD,20));
	lb4.setForeground(Color.black);
	lb4.setBounds(320,74,18,15);
	jp3.setLayout(new GridLayout(2,1,0,0));
    jp4.setLayout(new GridLayout(1,1,0,0));
    
    jp4.add(lb5);
    jp5.setLayout(new GridLayout(1,1,0,0));
    jp5.add(lb6);
	jp3.setBounds(256,88,60,75);
	jp3.add(jp4);
	jp3.add(jp5);
	jp4.setBorder(BorderFactory. createLineBorder(Color. black));
	jp5.setBorder(BorderFactory. createLineBorder(Color. black));
	jp4.setBackground(Color.gray);
	jp5.setBackground(Color.gray);
	jp3.setVisible(false);
	add(jp3);
	lb4.addMouseListener(new MouseListener() {
		public void mouseClicked(MouseEvent me) {
			  jp3.setVisible(true);
		      b2.setVisible(false);
		      jp4.addMouseListener(new MouseListener() {
		    	public void mouseEntered(MouseEvent me) {
		    		jp4.setBackground(Color.LIGHT_GRAY);
		    	}
		  		public void mouseExited(MouseEvent me) {
		  			jp4.setBackground(Color.gray);
		  		}
		  		public void mousePressed(MouseEvent me) {}
		  		public void mouseReleased(MouseEvent me) {}
		  		public void mouseClicked(MouseEvent me) {
		  			dispose();
		  			Owner_profile oh=new Owner_profile(turf_code,tname);
		  			oh.setTitle("Turf Profile");
		  			oh.setVisible(true);
		  		}
		      }); 
		      jp5.addMouseListener(new MouseListener() {
			    	public void mouseEntered(MouseEvent me) {
			    		jp5.setBackground(Color.LIGHT_GRAY);
			    	}
			  		public void mouseExited(MouseEvent me) {
			  			jp5.setBackground(Color.gray);
			  		}
			  		public void mousePressed(MouseEvent me) {}
			  		public void mouseReleased(MouseEvent me) {}
			  		public void mouseClicked(MouseEvent me) {
			  			dispose();
			  			Slot_rate sr=new Slot_rate(turf_code,tname);
			  			sr.setTitle("Slot Rate");
			  			sr.setVisible(true);
			  		}
			      }); 
		}
		public void mouseEntered(MouseEvent me) {}
		public void mouseExited(MouseEvent me) {}
		public void mousePressed(MouseEvent me) {}
		public void mouseReleased(MouseEvent me) {}
	});
	addMouseListener(new MouseListener() {
		public void mouseClicked(MouseEvent me) {
			jp3.setVisible(false);
		      b2.setVisible(true);
		}
		public void mouseEntered(MouseEvent me) {}
		public void mouseExited(MouseEvent me) {}
		public void mousePressed(MouseEvent me) {}
		public void mouseReleased(MouseEvent me) {}
	});
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	setBounds(450, 190, 350, 500);                    //creating frame
	setLayout(null);
	getContentPane().setBackground(Color.GRAY);
	
	add(jp2);
	jp2.setBounds(0,0,350,70);
	jp2.setBackground(Color.BLACK); 
	
	l1=new JLabel(tname);
	jp2.add(l1);
	l1.setFont(new Font("Times new Roman",Font.PLAIN,30));
	l1.setBounds(5,40,100,40);
	l1.setForeground(Color.WHITE);
	
	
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
	
	b2.setBounds(252,110,80,25);	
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
			jp1.setLayout(new GridLayout(5,4,0,0));
			try {
				Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
		                "root", "Current-Root-Password");
				String sqlins="SHOW TABLES LIKE '%"+tab+"%';";
				Statement s=con.createStatement();
				ResultSet rs=s.executeQuery(sqlins);
				if(rs.next()) {
				
					String sqlins4="select slot,ampm from "+tab+" where status='-';";
					Statement s1=con.createStatement();
					ResultSet rs1=s1.executeQuery(sqlins4);
					while(rs1.next()) {
					    String slot=rs1.getString(1);
					    String am=rs1.getString(2);
					    JButton jp3=new JButton(slot+" "+am);
					    jp3.setBackground(Color.green);
					    jp1.add(jp3);
						 jp3.addMouseListener(new MouseListener(){
						    	public void mouseEntered(MouseEvent me) {}
						    	public void mouseExited(MouseEvent me) {}
						    	public void mouseClicked(MouseEvent me) {
						    		       dispose();
						    		       Free_slot fs=new Free_slot(tab,turf_code,slot,am,tname);
						    		       fs.setTitle("free slot");
						    		       fs.setVisible(true);
						    		}
						    	public void mousePressed(MouseEvent me) {}
						    	public void mouseReleased(MouseEvent me) {}
						    });
					}
			    
				String sqlins5="select slot,ampm from "+tab+" where status='=';";
				Statement s2=con.createStatement();
				ResultSet rs2=s2.executeQuery(sqlins5);
				while(rs2.next()) {
						 String slot=rs2.getString(1);
						 String am=rs2.getString(2);
						 JButton jp3=new JButton(slot+" "+am);
						 jp1.add(jp3);
						 jp3.addMouseListener(new MouseListener(){
						    	public void mouseEntered(MouseEvent me) {}
						    	public void mouseExited(MouseEvent me) {}
						    	public void mouseClicked(MouseEvent me) {
						    		       dispose();
						    		       Confirm cf=new Confirm(tab,slot,am,turf_code,tname);
						    		       cf.setTitle("Confirm");
						    		       cf.setVisible(true);
						    		}
						    	public void mousePressed(MouseEvent me) {}
						    	public void mouseReleased(MouseEvent me) {}
						    });
					}
				String sqlins6="select slot,ampm from "+tab+" where status='+';";
				Statement s3=con.createStatement();
				ResultSet rs3=s3.executeQuery(sqlins6);
				while(rs3.next()) {
						 String slot=rs3.getString(1);
						 String am=rs3.getString(2);
						 JButton jp3=new JButton(slot+" "+am);
						 jp3.setBackground(Color.red);
						 jp1.add(jp3);
						 jp3.addMouseListener(new MouseListener(){
						    	public void mouseEntered(MouseEvent me) {}
						    	public void mouseExited(MouseEvent me) {}
						    	public void mouseClicked(MouseEvent me) {
						    		       dispose();
						    		       Booked bk=new Booked(turf_code,tname,tab,slot,am);
						    		       bk.setTitle("Booked slot");
						    		       bk.setVisible(true);
						    		}
						    	public void mousePressed(MouseEvent me) {}
						    	public void mouseReleased(MouseEvent me) {}
						    });
				}
						
					
				}else {
					String sqlins2="create table "+tab+"(slot varchar(10),ampm varchar(3),status varchar(3));";
					Statement s8=con.createStatement();
					s8.executeUpdate(sqlins2);
					String am="am";
	                int x=5,y=6;
	                for(int i=1;i<=19;i++) {
					String sqlins7="insert into "+tab+" values('"+x+"-"+y+"','"+am+"','-');";
					Statement s9=con.createStatement();
					s9.executeUpdate(sqlins7);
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

