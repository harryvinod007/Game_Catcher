package owner_software;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.sql.*;
import javax.swing.*;
public class ChangePass extends JFrame {
	private static final long serialVersionUID = 1L;
	private JLabel lb1=new JLabel("Old Password");
	private JLabel lb2=new JLabel("New Password");
	private JTextField tf1=new JTextField();
	private JTextField tf2=new JTextField();
	private JButton b1=new JButton("Change");
	private JOptionPane jop=new JOptionPane();
public ChangePass(String tcode) {
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	setBounds(450, 240, 350, 200);                    //creating frame
	setLayout(null);
	getContentPane().setBackground(Color.GRAY);
	
	add(lb1);
	lb1.setFont(new Font("Tahoma",Font.PLAIN,12));
	lb1.setBounds(20,20,150,30);
	lb1.setForeground(Color.BLACK);
	
	add(tf1);
	tf1.setBounds(155,20,110,25);
	
	add(lb2);
	lb2.setFont(new Font("Tahoma",Font.PLAIN,12));
	lb2.setBounds(20,70,150,30);
	lb2.setForeground(Color.BLACK);
	
	add(tf2);
	tf2.setBounds(155,70,110,25);
	
	add(b1);
	b1.setFont(new Font("Times new Roman",Font.BOLD,10));
	b1.setBounds(100,122,90,30);
	b1.addActionListener(new ActionListener() {
    	public void actionPerformed(ActionEvent ae) {
    		try {
    			Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
    	                "root", "Current-Root-Password");
    			Statement s1=con.createStatement();
    			String sqlins="select t_password from main_turf where turf_code='"+tcode+"' and t_password like '"+tf1.getText()+"';";
    		    ResultSet rs=s1.executeQuery(sqlins);
    		    if(rs.next()) {
    		    		String sqlins1="update main_turf set t_password='"+tf2.getText()+"' where turf_code='"+tcode+"';";
    		    		s1.execute(sqlins1);
    		    		dispose();
    		    		jop.setBounds(530,220,200,100);
    		    		jop.showMessageDialog(b1,"Password has been changed");
    		    	
    		    }else {
    		    		jop.setBounds(530,220,200,100);
    		    		jop.showMessageDialog(b1,"Old password does not match");
    		    }
    		}catch(SQLException sqle) {
    			System.out.println(sqle);
    		}
    	}
	});
}
}
