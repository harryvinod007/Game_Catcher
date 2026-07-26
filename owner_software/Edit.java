package owner_software;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.sql.*;
import javax.swing.*;
public class Edit extends JFrame{
	private static final long serialVersionUID = 1L;
	private JLabel lb1=new JLabel("Turf Profile");
	private JTextField tf1=new JTextField();
	private JTextField tf2=new JTextField();
	private JTextField tf3=new JTextField();
	private JLabel lb5=new JLabel("Turf name ");
	private JLabel lb6=new JLabel("Region ");
	private JLabel lb7=new JLabel("Contact no ");
	private JButton b1=new JButton("Update");
	private JButton b2=new JButton("<--");
public Edit(String tname,String region,String no,String tcode) {
 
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
	
    tf1.setText(tname);
    tf1.setBounds(170,130,150,30);
    add(tf1);
    tf2.setText(region);
    tf2.setBounds(170,200,150,30);
    add(tf2);
    tf3.setText(no);
    tf3.setBounds(170,270,150,30);
    add(tf3);
    
    add(b1);
    b1.setBounds(130,340,80,50);
    b1.addActionListener(new ActionListener() {
    	public void actionPerformed(ActionEvent ae) {
    		try {
    			Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
    	                "root", "Current-Root-Password");
    			Statement s1=con.createStatement();
    			String sqlins="update main_turf set turf_name='"+tf1.getText()+"',t_region='"+tf2.getText()+"',t_contact='"+tf3.getText()+"' where turf_code='"+tcode+"' ;";
    		    s1.execute(sqlins);
    		}catch(SQLException sqle) {
    			System.out.println(sqle);
    		}
    		dispose();
    		Owner_profile oh=new Owner_profile(tcode,tf1.getText());
  			oh.setTitle("Turf Profile");
  			oh.setVisible(true);
    	}
    });
	
	add(b2);
	b2.setFont(new Font("Tahoma",Font.PLAIN,13));
	b2.setForeground(Color.black);
	b2.setBounds(5,5,60,50);
	b2.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent ae) {
			dispose();
			Owner_profile oh=new Owner_profile(tcode,tname);
  			oh.setTitle("Turf Profile");
  			oh.setVisible(true);
		}
	});
}

}
