package owner_software;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.sql.*;

import javax.swing.*;
public class Owner_profile extends JFrame{
	    private static final long serialVersionUID = 1L;
		private JButton b1=new JButton("<--");
		private JLabel lb1=new JLabel("Turf Profile");
		private JLabel lb2;
		private JLabel lb3;
		private JLabel lb4;
		private JLabel lb5=new JLabel("Turf name ");
		private JLabel lb6=new JLabel("Region ");
		private JLabel lb7=new JLabel("Contact no ");
		private JLabel lb8=new JLabel("Edit profile");
		private JLabel lb9=new JLabel("Change Password");
		private JLabel lb10=new JLabel("Log out");
		private JOptionPane jop=new JOptionPane();
		String region,no;
public Owner_profile(String tcode,String tname) {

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
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(450, 190, 350, 500);                    //creating frame
		setLayout(null);
		getContentPane().setBackground(Color.GRAY);
		
		add(lb1);
		lb1.setFont(new Font("Times New Roman",Font.PLAIN,25));
		lb1.setBounds(118,40,180,30);
		lb1.setForeground(Color.BLACK);
		add(lb5);
		lb5.setFont(new Font("Times New Roman",Font.BOLD,15));
		lb5.setBounds(70,130,180,30);
		lb5.setForeground(Color.BLACK);
		
		add(lb6);
		lb6.setFont(new Font("Times New Roman",Font.BOLD,15));
		lb6.setBounds(70,200,180,30);
		lb6.setForeground(Color.BLACK);
		
		add(lb7);
		lb7.setFont(new Font("Times New Roman",Font.BOLD,15));
		lb7.setBounds(70,270,180,30);
		lb7.setForeground(Color.BLACK);
		try {
			Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
	                "root", "Current-Root-Password");
			Statement s1=con.createStatement();
			String sqlins="select t_region,t_contact from main_turf where turf_code='"+tcode+"';";
			ResultSet rs=s1.executeQuery(sqlins);
			if(rs.next()) {
				region=rs.getString(1);
				no=rs.getString(2);
				lb2=new JLabel(tname);
				lb3=new JLabel(region);
				lb4=new JLabel(no);
				
			}
		}catch(SQLException sqle) {
			System.out.println(sqle);
		}
	    
		add(lb2);
		lb2.setFont(new Font("Tahoma",Font.BOLD,14));
		lb2.setBounds(170,130,180,30);
		lb2.setForeground(Color.BLACK);
		
		add(lb3);
		lb3.setFont(new Font("Tahoma",Font.BOLD,14));
		lb3.setBounds(170,200,180,30);
		lb3.setForeground(Color.BLACK);
		
		add(lb4);
		lb4.setFont(new Font("Tahoma",Font.BOLD,14));
		lb4.setBounds(170,270,180,30);
		lb4.setForeground(Color.BLACK);
		
		add(lb8);
		lb8.setFont(new Font("Tahoma",Font.BOLD,9));
		lb8.setBounds(30,365,150,30);
		lb8.setForeground(Color.BLACK);
		lb8.addMouseListener(new MouseListener() {
			public void mouseEntered(MouseEvent me) {
				lb8.setForeground(Color.red);
			}
	  		public void mouseExited(MouseEvent me) {
	  			lb8.setForeground(Color.black);
	  		}
	  		public void mousePressed(MouseEvent me) {
	  			Edit e1=new Edit(tname,region,no,tcode);
	  			e1.setTitle("Edit Turf profile");
	  			e1.setVisible(true);
	  		}
	  		public void mouseReleased(MouseEvent me) {}
	  		public void mouseClicked(MouseEvent me) {}
		});
		
		add(lb9);
		lb9.setFont(new Font("Tahoma",Font.BOLD,9));
		lb9.setBounds(30,390,150,30);
		lb9.setForeground(Color.BLACK);
		lb9.addMouseListener(new MouseListener() {
			public void mouseEntered(MouseEvent me) {
				lb9.setForeground(Color.red);
			}
	  		public void mouseExited(MouseEvent me) {
	  			lb9.setForeground(Color.black);
	  		}
	  		public void mousePressed(MouseEvent me) {
	  			ChangePass cp=new ChangePass(tcode);
	  			cp.setTitle("Set Password");
	  			cp.setVisible(true);
	  		}
	  		public void mouseReleased(MouseEvent me) {}
	  		public void mouseClicked(MouseEvent me) {}
		});
		
		add(lb10);
		lb10.setFont(new Font("Tahoma",Font.BOLD,9));
		lb10.setBounds(30,418,150,30);
		lb10.setForeground(Color.BLACK);
		lb10.addMouseListener(new MouseListener() {
			public void mouseEntered(MouseEvent me) {
				lb10.setForeground(Color.red);
			}
	  		public void mouseExited(MouseEvent me) {
	  			lb10.setForeground(Color.black);
	  		}
	  		public void mousePressed(MouseEvent me) {
	           int input=jop.showConfirmDialog(lb10,"Log out ?"); 
	           jop.setBounds(530,200,200,100);
			   if(input==0) {
	  			dispose();
	  			OwnerLog_in ol=new OwnerLog_in();
	  			ol.setVisible(true);
	  			ol.setTitle("Log in");}
	  		}
	  		public void mouseReleased(MouseEvent me) {}
	  		public void mouseClicked(MouseEvent me) {}
		});
}

}
