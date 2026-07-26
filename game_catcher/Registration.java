package game_catcher;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import java.sql.*;
import javax.swing.*;
import javax.swing.border.Border;
public class Registration extends JFrame {
	private JButton b1=new JButton("<--");
	private JPanel jp1=new JPanel();
	private JPanel jp2=new JPanel();
	private JPanel jp3=new JPanel();
	private JScrollPane scrp;
	JLabel no=new JLabel("");
	JLabel no1=new JLabel("");
	JLabel no2=new JLabel("");
	private JLabel lb=new JLabel("No new Registrations..");
	JLabel lb1;
	JLabel lb2;
	JLabel lb3;
	JLabel lb4;
public Registration(String code) {
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	setBounds(450, 190, 350, 500);                    //creating frame
	setLayout(null);
	getContentPane().setBackground(Color.GRAY);
	
	add(jp1);
	jp1.setBounds(0,0,336,70);
	jp1.setBackground(Color.BLACK);
	jp1.setLayout(new GridLayout(1,4,0,0));
	
	lb.setFont(new Font("Tahoma",Font.PLAIN,12));
    lb.setForeground(Color.BLACK);
    lb.setBounds(25,160,170,30);
    add(lb);
    lb.setVisible(false);
    
	jp1.add(b1);
	b1.setFont(new Font("Tahoma",Font.PLAIN,13));
	b1.setForeground(Color.black);
	b1.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent ae) {
			dispose();
			Home_page hp=new Home_page(code);
			hp.setTitle("Home Page");
			hp.setVisible(true);
		}
	});
	try {
		Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
                "root", "Current-Root-Password");
		PreparedStatement st1=(PreparedStatement) con.prepareStatement("select tournament_name,t_code from tournament where scode=? ;");
		st1.setString(1, code);
		ResultSet rs=st1.executeQuery();
		while(rs.next()) {
			String t_name=rs.getString(1);
			String tcode=rs.getString(2);
			lb1=new JLabel(t_name);
			lb1.setForeground(Color.black);			
			JPanel jp4=new JPanel();
			jp4.setBorder(BorderFactory. createLineBorder(Color. black));
			jp4.add(lb1);
			jp3.add(jp4);
			jp4.addMouseListener(new MouseListener() {
				public void mouseEntered(MouseEvent me) {
					jp4.setBackground(Color.LIGHT_GRAY);
				}
		    	public void mouseReleased(MouseEvent me) {}
		    	public void mouseExited(MouseEvent me) {
		    		jp4.setBackground(Color.white);
		    	}
		    	public void mousePressed(MouseEvent me) {}
				public void mouseClicked(MouseEvent me) {
					try {
			        add(jp2);
					jp2.removeAll();
					lb.setVisible(false);
					String sqlins="select teamname,contact_no,scode from registration where t_code='"+tcode+"';";
					Statement s=con.createStatement();
					ResultSet rs1=s.executeQuery(sqlins);
					if(rs1.next()) {
						String team=rs1.getString(1);
						String no=rs1.getString(2);
						String scode=rs1.getString(3);
						JPanel jp=new JPanel();
						jp.setLayout(new GridLayout(2,2,0,0));
	                    lb2=new JLabel("Team Name : "+team);
	                    lb2.setForeground(Color.black);
	                    lb3=new JLabel("Phone no : "+no);
	                    lb4=new JLabel("");
	                    lb3.setForeground(Color.black);
	                    jp.add(lb2);
	                    jp.add(lb4);
	                    jp.add(lb3);
	                    JPanel jp5=new JPanel();
	                    jp5.setLayout(new GridLayout(1,3,0,0));
	                    JLabel lb7=new JLabel("");
	                    JButton b2=new JButton("OK");
	                    JLabel lb6=new JLabel("");
	                    jp5.add(lb7);
	                    jp5.add(b2);
	                    jp5.add(lb6);
	                    jp.add(jp5);
	                    jp.setBorder(BorderFactory. createLineBorder(Color. black));
	                    jp2.add(jp);
	                    b2.setForeground(Color.black);
	                    b2.addActionListener(new ActionListener() {
	                    	public void actionPerformed(ActionEvent ae) {
	                    		
	                    		try {
	                    			jp2.remove(jp);
		                    		String sqlins2="delete from registration where t_code='"+tcode+"' and scode="+scode+";";
		                    		s.execute(sqlins2);
	                    		PreparedStatement st1=(PreparedStatement) con.prepareStatement("insert into tournament_noti values(?,?,?,?);");
	                    		st1.setString(1,scode);
	                    		st1.setString(2,"ok");
	                    		st1.setString(3,"unseen");
	                    		st1.setString(4,tcode );
	                    		st1.execute();
	                    		}catch(SQLException sqle) {
	                    			System.out.println(sqle);
	                    		}
	                    	}
	                    });
	                    
					}else {
						remove(jp2);
						lb.setVisible(true);
					}
					}catch(SQLException sqle) {
						System.out.println(sqle);
					}
				}
			});
		}
	}catch(SQLException sqle) {
		sqle.printStackTrace();
	}
	add(jp3);
	jp3.setLayout(new FlowLayout());
	scrp=new JScrollPane(jp3,JScrollPane.VERTICAL_SCROLLBAR_NEVER,JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
	scrp.setBounds(0,70,337,40);
	add(scrp);
	
	
	
	jp2.setBackground(Color.GRAY);
	jp2.setBounds(0,112,337,355);
	jp2.setLayout(new GridLayout(10,0,0,0));
	
	jp1.add(no);
	jp1.add(no1);
	jp1.add(no2);
}

}
