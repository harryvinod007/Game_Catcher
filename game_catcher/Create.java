package game_catcher;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import java.sql.*;

import javax.swing.*;
public class Create extends JFrame implements ItemListener{
	private static final long serialVersionUID = 1L;
	private JLabel lb1=new JLabel("Create your tournament!!");
	private JLabel lb2=new JLabel("Tournament name");
	private JLabel lb3=new JLabel("Due date");
	private JLabel lb4=new JLabel("Contact no");
	private JLabel lb5=new JLabel("Region");
	private JLabel lb6=new JLabel("Tournament code");
	private JOptionPane jop=new JOptionPane();
	
	private JTextField tf1=new JTextField(20);
	private JComboBox jc2=new JComboBox();
	private JComboBox jc1=new JComboBox();
	private JComboBox jc3=new JComboBox();
	private JTextField tf3=new JTextField(40);
	private JTextField tf4=new JTextField(10);
	private JTextField tf5=new JTextField(10);
	
	private JButton b1=new JButton("Submit");
	private JButton b2=new JButton("<--");
	
	String date,no,reg,tcode,team;
	public Create(String scode) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(450, 190, 350, 500);                    //creating frame
		setLayout(null);
		getContentPane().setBackground(Color.GRAY);
		
		add(lb1);
		lb1.setFont(new Font("Times New Roman",Font.PLAIN,20));
		lb1.setBounds(74,25,200,45);
		lb1.setForeground(Color.BLACK);
		
		add(b2);
		b2.setFont(new Font("Tahoma",Font.PLAIN,13));
		b2.setForeground(Color.black);
		b2.setBounds(5,5,60,50);
		b2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ae) {
				dispose();
				Tournament re=new Tournament(scode);
				re.setTitle("Tournament");
				re.setVisible(true);
			}
		});
		
		add(lb2);
		add(tf1);
		lb2.setFont(new Font("Tahoma",Font.PLAIN,13));
		lb2.setForeground(Color.black);
		lb2.setBounds(25,100,110,40);
		tf1.setBounds(160,105,100,20);
		
		add(lb3);
		for(int i=1;i<=12;i++) {
			jc2.addItem(String.valueOf(i));
		}
		add(jc1);
		add(jc2);
		for(int i=0;i<=31;i++) {
			jc1.addItem(String.valueOf(i));
		}
		for(int i=2024;i<=2030;i++) {
			jc3.addItem(String.valueOf(i));
		}
		add(jc3);
		lb3.setFont(new Font("Tahoma",Font.PLAIN,13));
		lb3.setForeground(Color.black);
		lb3.setBounds(25,150,150,40);
		jc1.setBounds(160,155,50,20);
		jc1.addItemListener(this);
		jc2.setBounds(213,155,50,20);
		jc2.addItemListener(this);
		jc3.setBounds(265,155,50,20);
		jc3.addItemListener(this);
		
		
		add(lb4);
		add(tf3);
		lb4.setFont(new Font("Tahoma",Font.PLAIN,13));
		lb4.setForeground(Color.black);
		lb4.setBounds(25,200,110,40);
		tf3.setBounds(160,205,100,20);
		
		add(lb5);
		add(tf4);
		lb5.setFont(new Font("Tahoma",Font.PLAIN,13));
		lb5.setForeground(Color.black);
		lb5.setBounds(25,250,110,40);
		tf4.setBounds(160,255,100,20);
		
		add(lb6);
		add(tf5);
		lb6.setFont(new Font("Tahoma",Font.PLAIN,13));
		lb6.setForeground(Color.black);
		lb6.setBounds(25,300,110,40);
		tf5.setBounds(160,305,100,20);
		
		add(b1);
		b1.setFont(new Font("Tahoma",Font.BOLD,17));
		b1.setBounds(115,380,110,50);
		b1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent ae) {
					tcode=tf5.getText();
					no=tf3.getText();
					reg=tf4.getText();
					team=tf1.getText();				
				try {
					Connection con=(Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/swing_demo",
			                "root", "Current-Root-Password");
					
				    PreparedStatement st=(PreparedStatement) con.prepareStatement("insert into tournament values(?,?,?,?,?,?)");
				    
				    st.setString(1,date);
				    st.setString(2,no);
				    st.setString(3,reg);
				    st.setString(4,tcode);
				    st.setString(5,scode);
				    st.setString(6,team);
				    st.executeUpdate();
				    dispose();
				    Tournament re=new Tournament(scode);
					re.setTitle("Tournament");
					re.setVisible(true); 
				    jop.showMessageDialog(b1,"you have successfully created your tournament!!"); 
				    jop.setBounds(500,250,200,100);
					}catch(SQLException sqle) {
						sqle.printStackTrace();
					}
			}
		});
	}
	public void itemStateChanged(ItemEvent ie) {
		String a=(String)jc1.getSelectedItem();
		String b=(String)jc2.getSelectedItem();
		String c=(String)jc3.getSelectedItem();
		date=c+"-"+b+"-"+a;
		
	}
}
