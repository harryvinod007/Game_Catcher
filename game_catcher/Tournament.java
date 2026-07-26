package game_catcher;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import java.sql.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.Border;              // to create a black outline in scroll pane

public class Tournament extends JFrame {
	
	private static final long serialVersionUID = 1L;
	private JLabel lb1=new JLabel("Conquer them all!!");
	private JTextField tf1=new JTextField(30);
	private JLabel lb=new JLabel("No matching results found..");
	private JLabel lb2=new JLabel("Create new tournament");
	
	private JPanel jp1=new JPanel();    
	private JPanel jp2=new JPanel();
	
	private JButton b1=new JButton("Home");
	private JButton b2=new JButton("Tournament");
	private JButton b3=new JButton("Battle");
	private JButton b4=new JButton("Book Turf");
	private JButton b5=new JButton("Search");
	private JButton b6=new JButton("+");
	private JScrollPane scrp;
	int a=0;
	int count;
	int scount=0;
	int row;
	String t_code;
public Tournament(String code)
{
	
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	setBounds(450, 190, 350, 500);                    //creating frame
	setLayout(null);
	getContentPane().setBackground(Color.GRAY);
	              //above panel
	add(jp2);
	jp2.setBounds(0,390,339,70);
	jp2.setBackground(Color.BLACK);
	jp2.setLayout(new GridLayout(1,4,0,3));
	b1.setFont(new Font("Tahoma",Font.PLAIN,10));
	b2.setFont(new Font("Tahoma",Font.PLAIN,9));        //below panel
	b3.setFont(new Font("Tahoma",Font.PLAIN,10));
	b4.setFont(new Font("Tahoma",Font.PLAIN,10));
	jp2.add(b1);
	jp2.add(b2);
	jp2.add(b3);
	jp2.add(b4);
	b1.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent ae) {
			
			dispose();
			Home_page pg=new Home_page(code);
			pg.setTitle("Home page");
			pg.setVisible(true);
		}
	});
	b4.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent ae) {
			dispose();
			turf_book tb=new turf_book(code);
			tb.setTitle("Turf Booking");
			tb.setVisible(true);
		}
	});
	b3.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent ae) {
			
			dispose();
			Battle b1=new Battle(code);
			b1.setTitle("Battle");
			b1.setVisible(true);
		}
	});
	
	b2.setBackground(Color.LIGHT_GRAY);
	
	lb2.setFont(new Font("Tahoma",Font.BOLD,10));
	lb2.setForeground(Color.black);
	lb2.setBounds(213,360,130,20);
	lb2.setVisible(false);
	add(lb2);
	b6.setFont(new Font("Tahoma",Font.BOLD,12));
	b6.setBounds(270,330,45,30);
	add(b6);
	b6.addMouseListener(new MouseListener() {
		public void mouseEntered(MouseEvent me) {
			lb2.setVisible(true);
		}
    	public void mouseReleased(MouseEvent me) {}
    	public void mouseExited(MouseEvent me) {
    		lb2.setVisible(false);
    	}
    	public void mousePressed(MouseEvent me) {}
    	public void mouseClicked(MouseEvent me) {
    		dispose();
    		Create c1=new Create(code);
    		c1.setTitle("Create your Tournament");
    		c1.setVisible(true);
    	}
	});
	count=0;
	tf1.setText("Enter Region");
    tf1.addMouseListener(new MouseListener() {
    	public void mouseEntered(MouseEvent me) {}
    	public void mouseReleased(MouseEvent me) {}
    	public void mouseExited(MouseEvent me) {}
    	public void mousePressed(MouseEvent me) {}
    	public void mouseClicked(MouseEvent me) {
    		scount=0;
    		a=0;
    		count++;
    		if (count==1)
    		{
    		tf1.setText(null);
    		}
    		}});
    
    lb.setFont(new Font("Tahoma",Font.PLAIN,12));
    lb.setForeground(Color.BLACK);
    lb.setBounds(25,160,170,30);
    add(lb);
    lb.setVisible(false);
	add(tf1);
	tf1.setBounds(20,78,120,25);
	b5.setFont(new Font("Tahoma",Font.PLAIN,15));
	b5.addMouseListener(new MouseListener() {
		public void mouseEntered(MouseEvent me) {}
    	public void mouseReleased(MouseEvent me) {}
    	public void mouseExited(MouseEvent me) {}
    	public void mousePressed(MouseEvent me) {}
		public void mouseClicked(MouseEvent me) {
			scount++;
			if(scount==1) {
			String reg=tf1.getText();
			try {
			Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
	                "root", "Current-Root-Password");
			PreparedStatement st=(PreparedStatement) con.prepareStatement("select tournament_name,contact_no,t_region,t_code from tournament where t_region=? and due_date>(select curdate());");
			PreparedStatement st1=(PreparedStatement) con.prepareStatement("select count(*) from tournament where t_region=? and due_date>(select curdate());");
			st1.setString(1, reg);
			st.setString(1, reg);
			ResultSet rs=st.executeQuery();
			ResultSet rs1=st1.executeQuery();
			if(rs1.next()) {
				row=rs1.getInt(1);
			}
			if(row>=1) {
			scrp.setVisible(true);
			lb.setVisible(false);
			jp1.setLayout(new GridLayout(row,0,0,0));
				while(rs.next()) {
					
				    String team=rs.getString(1);
				    String contact=rs.getString(2);
				    String region=rs.getString(3);
				    String tcode=rs.getString(4);
				    JPanel jp3=new JPanel();
				    jp3.setLayout(new GridLayout(4,0,0,0));
				    JLabel lb5=new JLabel("Tournament Name :     "+team);
				    JLabel lb6=new JLabel("Region :    "+region);
				    JLabel lb7=new JLabel("Contact no:    "+contact); 
				    JLabel lb8=new JLabel(tcode);
				    jp3.add(lb5);
				    jp3.add(lb6);
				    jp3.add(lb7);
				    jp3.add(lb8);
				    lb8.setVisible(false);
				    jp3.setBackground(Color.gray);
				    jp3.setBorder(BorderFactory. createLineBorder(Color. black));
				    jp3.addMouseListener(new MouseListener(){
				    	public void mouseEntered(MouseEvent me) {
				    		jp3.setBackground(Color.LIGHT_GRAY);
				    	}
				    	public void mouseExited(MouseEvent me) {
				    		jp3.setBackground(Color.GRAY);
				    	}
				    	public void mouseClicked(MouseEvent me) {
				    		Component[] components = jp3.getComponents();
				    		Component component = null;
				    		for (int i = 0; i < components.length; i++)
				    		{
				    		component = components[i];
				    		if (component==lb8)
				    		{
				    		       t_code=lb8.getText();
				    		       dispose();
				    		       Register re=new Register(t_code,code,team);
				    		       re.setTitle("Register");
				    		       re.setVisible(true);
				    		}
				    		}
				    	}
				    	public void mousePressed(MouseEvent me) {}
				    	public void mouseReleased(MouseEvent me) {}
				    });
				    jp1.add(jp3);
				    add(scrp);
				}b6.setVisible(false);
				}else {
					b6.setVisible(true);
					jp1.removeAll();
					scrp.setVisible(false);
					lb.setVisible(true);
					}
		}catch(SQLException sqle) {
					sqle.printStackTrace();}
			}
	}});
	add(b5);
	b5.setBounds(165,77,80,28);
	
	add(lb1);
	lb1.setFont(new Font("Times New Roman",Font.PLAIN,25));
	lb1.setBounds(60,20,200,45);
	lb1.setForeground(Color.BLACK);
	
	jp1.setBackground(Color.GRAY);
    scrp=new JScrollPane(jp1,JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	scrp.setBounds(0,110,339,280);
	
}

}
