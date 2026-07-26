package owner_software;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

import javax.swing.border.Border;

import game_catcher.turf_slot;

import java.sql.*;
public class Slot_rate extends JFrame {
	private JLabel lb1=new JLabel("Slot Rate");
	private JButton b1=new JButton("<--");
	private JPanel jp1=new JPanel();
	JLabel lb2;
	JTextField tf1;
	JTextField tf2;
	JTextField tf3;
	JTextField tf4;
	JTextField tf5;
	JTextField tf6;
	JTextField tf7;
	JTextField tf8;
	JTextField tf9;
	JTextField tf10;
	JTextField tf11;
	JTextField tf12;
	JTextField tf13;
	JTextField tf14;
	JTextField tf15;
	JTextField tf16;
	JTextField tf17;
	JTextField tf18;
	JTextField tf19;
	private JButton b2=new JButton("Update");
	private JOptionPane jop=new JOptionPane();
public Slot_rate(String tcode,String tname) {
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
	jp1.setBorder(BorderFactory. createLineBorder(Color. black));
	add(jp1);
	jp1.setBounds(40,80,255,320);
	jp1.setLayout(new GridLayout(19,2,0,0));
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	setBounds(450, 190, 350, 500);                    //creating frame
	setLayout(null);
	getContentPane().setBackground(Color.GRAY);
	
	add(lb1);
	lb1.setFont(new Font("Times New Roman",Font.PLAIN,25));
	lb1.setBounds(125,40,180,30);
	lb1.setForeground(Color.BLACK);
	
	try {
		Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
                "root", "Current-Root-Password");
		String sqlins="show tables like '"+tcode+"_rate';";
		Statement s1=con.createStatement();
		ResultSet rs=s1.executeQuery(sqlins);
		if(rs.next()) {
			String sqlins4="select * from "+tcode+"_rate;";
			Statement s2=con.createStatement();
			ResultSet rs1=s2.executeQuery(sqlins4);
			int i=1;
			while(rs1.next()) {
				String slot =rs1.getString(1);
				String ampm=rs1.getString(2);
				int rate=rs1.getInt(3);
				lb2=new JLabel(slot+" "+ampm);
				lb2.setForeground(Color.BLACK);
				jp1.add(lb2);
				if(i==1) {
				tf1=new JTextField();
				tf1.setText(String.valueOf(rate));
				jp1.add(tf1);}
				if(i==2) {
			     tf2=new JTextField();
			     tf2.setText(String.valueOf(rate));
				 jp1.add(tf2);
			    }
				if(i==3) {
				     tf3=new JTextField();
				     tf3.setText(String.valueOf(rate));
					 jp1.add(tf3);
				    }
				if(i==4) {
				     tf4=new JTextField();
				     tf4.setText(String.valueOf(rate));
					 jp1.add(tf4);
				    }
				if(i==5) {
				     tf5=new JTextField();
				     tf5.setText(String.valueOf(rate));
					 jp1.add(tf5);
				    }
				if(i==6) {
				     tf6=new JTextField();
				     tf6.setText(String.valueOf(rate));
					 jp1.add(tf6);
				    }
				if(i==7) {
				     tf7=new JTextField();
				     tf7.setText(String.valueOf(rate));
					 jp1.add(tf7);
				    }
				if(i==8) {
				     tf8=new JTextField();
				     tf8.setText(String.valueOf(rate));
					 jp1.add(tf8);
				    }
				if(i==9) {
				     tf9=new JTextField();
				     tf9.setText(String.valueOf(rate));
					 jp1.add(tf9);
				    }
				if(i==10) {
				     tf10=new JTextField();
				     tf10.setText(String.valueOf(rate));
					 jp1.add(tf10);
				    }
				if(i==11) {
				     tf11=new JTextField();
				     tf11.setText(String.valueOf(rate));
					 jp1.add(tf11);
				    }
				if(i==12) {
				     tf12=new JTextField();
				     tf12.setText(String.valueOf(rate));
					 jp1.add(tf12);
				    }
				if(i==13) {
				     tf13=new JTextField();
				     tf13.setText(String.valueOf(rate));
					 jp1.add(tf13);
				    }
				if(i==14) {
				     tf14=new JTextField();
				     tf14.setText(String.valueOf(rate));
					 jp1.add(tf14);
				    }
				if(i==15) {
				     tf15=new JTextField();
				     tf15.setText(String.valueOf(rate));
					 jp1.add(tf15);
				    }
				if(i==16) {
				     tf16=new JTextField();
				     tf16.setText(String.valueOf(rate));
					 jp1.add(tf16);
				    }
				if(i==17) {
				     tf17=new JTextField();
				     tf17.setText(String.valueOf(rate));
					 jp1.add(tf17);
				    }
				if(i==18) {
				     tf18=new JTextField();
				     tf18.setText(String.valueOf(rate));
					 jp1.add(tf18);
				    }
				if(i==19) {
				     tf19=new JTextField();
				     tf19.setText(String.valueOf(rate));
					 jp1.add(tf19);
				    }
				i++;
			}
		}else {
			String sqlins1="create table "+tcode+"_rate(slot varchar(7) not null,ampm varchar(3) not null,rate int not null);";
			Statement s3=con.createStatement();
			s3.execute(sqlins1);
			String am="am";
            int x=5,y=6;
            for(int i=1;i<=19;i++) {
			String sqlins2="insert into "+tcode+"_rate values('"+x+"-"+y+"','"+am+"','1000');";
			Statement s4=con.createStatement();
			s4.executeUpdate(sqlins2);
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
            String sqlins5="select * from "+tcode+"_rate;";
            Statement s5=con.createStatement();
			ResultSet rs2=s5.executeQuery(sqlins5);
			while(rs2.next()) {
				String slot =rs2.getString(1);
				String ampm=rs2.getString(2);
				int rate=rs2.getInt(3);
				lb2=new JLabel(slot+" "+ampm);
				jp1.add(lb2);
				tf1=new JTextField();
				tf1.setText(String.valueOf(rate));
				jp1.add(tf1);
				
			}
		}
	}catch(SQLException sqle) {
		System.out.println(sqle);	
		}
		 
	    add(b2);
	    b2.setBounds(140,410,75,45);
	    b2.addActionListener(new ActionListener() {
	    	public void actionPerformed(ActionEvent ae) {
	    		try {
	    		Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo","root", "Current-Root-Password");
	    	    Statement s6=con.createStatement();
    			String sql="update "+tcode+"_rate set rate="+Integer.parseInt(tf1.getText())+" where slot='5-6' and ampm='am';";
                s6.execute(sql);
    			sql="update "+tcode+"_rate set rate="+Integer.parseInt(tf2.getText())+" where slot='6-7' and ampm='am';";
                s6.execute(sql);
                sql="update "+tcode+"_rate set rate="+Integer.parseInt(tf3.getText())+" where slot='7-8' and ampm='am';";
                s6.execute(sql);
                sql="update "+tcode+"_rate set rate="+Integer.parseInt(tf4.getText())+" where slot='8-9' and ampm='am';";
                s6.execute(sql);
                sql="update "+tcode+"_rate set rate="+Integer.parseInt(tf5.getText())+" where slot='9-10' and ampm='am';";
                s6.execute(sql);
                sql="update "+tcode+"_rate set rate="+Integer.parseInt(tf6.getText())+" where slot='10-11' and ampm='am';";
                s6.execute(sql);
                sql="update "+tcode+"_rate set rate="+Integer.parseInt(tf7.getText())+" where slot='11-12' and ampm='am';";
                s6.execute(sql);
                sql="update "+tcode+"_rate set rate="+Integer.parseInt(tf8.getText())+" where slot='12-1' and ampm='pm';";
                s6.execute(sql);
                sql="update "+tcode+"_rate set rate="+Integer.parseInt(tf9.getText())+" where slot='1-2' and ampm='pm';";
                s6.execute(sql);
                sql="update "+tcode+"_rate set rate="+Integer.parseInt(tf10.getText())+" where slot='2-3' and ampm='pm';";
                s6.execute(sql);
                sql="update "+tcode+"_rate set rate="+Integer.parseInt(tf11.getText())+" where slot='3-4' and ampm='pm';";
                s6.execute(sql);
                sql="update "+tcode+"_rate set rate="+Integer.parseInt(tf12.getText())+" where slot='4-5' and ampm='pm';";
                s6.execute(sql);
                sql="update "+tcode+"_rate set rate="+Integer.parseInt(tf13.getText())+" where slot='5-6' and ampm='pm';";
                s6.execute(sql);
                sql="update "+tcode+"_rate set rate="+Integer.parseInt(tf14.getText())+" where slot='6-7' and ampm='pm';";
                s6.execute(sql);
                sql="update "+tcode+"_rate set rate="+Integer.parseInt(tf15.getText())+" where slot='7-8' and ampm='pm';";
                s6.execute(sql);
                sql="update "+tcode+"_rate set rate="+Integer.parseInt(tf16.getText())+" where slot='8-9' and ampm='pm';";
                s6.execute(sql);
                sql="update "+tcode+"_rate set rate="+Integer.parseInt(tf17.getText())+" where slot='9-10' and ampm='pm';";
                s6.execute(sql);
                sql="update "+tcode+"_rate set rate="+Integer.parseInt(tf18.getText())+" where slot='10-11' and ampm='pm';";
                s6.execute(sql);
                sql="update "+tcode+"_rate set rate="+Integer.parseInt(tf19.getText())+" where slot='11-12' and ampm='pm';";
                s6.execute(sql);
	    	   jop.showMessageDialog(jp1,"Slot rate has been updated");
	    	   jop.setBounds(530,50,200,100); 
	    	}catch(SQLException sqle) {
				System.out.println(sqle);
			}
	    	}});

}

}