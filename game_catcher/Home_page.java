package game_catcher;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.sql.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import owner_software.Owner_profile;
import owner_software.Slot_rate;

public class Home_page extends JFrame {
	
	private static final long serialVersionUID = 1L;
	
	private JLabel lb1=new JLabel("Game Catcher");
	private JLabel lb2=new JLabel("Book Turfs!");
	private JLabel lb3=new JLabel("Register for Tournaments!");
	private JLabel lb4=new JLabel("Find Worthy Opponents!");
	private JLabel lb5=new JLabel(":");
	private JLabel lb6=new JLabel("Profile");
	private JLabel lb7=new JLabel("Registrations");
	private JLabel lb8=new JLabel("Notifications");
	
	private JPanel jp1=new JPanel();
	private JPanel jp2=new JPanel();
	JPanel jp3=new JPanel();
	JPanel jp4=new JPanel();
	JPanel jp5=new JPanel();
	JPanel jp6=new JPanel();
	private JButton b1=new JButton("Home");
	private JButton b2=new JButton("Tournament");
	private JButton b3=new JButton("Battle");
	private JButton b4=new JButton("Book Turf");
public Home_page(String code)
{
	add(lb5);
	lb5.setFont(new Font("Tahoma",Font.BOLD,20));
	lb5.setForeground(Color.black);
	lb5.setBounds(320,74,18,15);
	
	jp3.setLayout(new GridLayout(3,1,0,0));
    jp4.setLayout(new GridLayout(1,1,0,0));
    lb6.setForeground(Color.black);
    jp4.add(lb6);
    jp5.setLayout(new GridLayout(1,1,0,0));
    lb7.setForeground(Color.black);
    jp5.add(lb7);
    lb8.setForeground(Color.black);
    jp6.setLayout(new GridLayout(1,1,0,0));
    jp6.add(lb8);
    
	jp3.add(jp4);
	jp3.add(jp5);
	jp3.add(jp6);
	jp4.setBorder(BorderFactory. createLineBorder(Color. black));
	jp5.setBorder(BorderFactory. createLineBorder(Color. black));
	jp6.setBorder(BorderFactory. createLineBorder(Color. black));
	jp4.setBackground(Color.gray);
	jp5.setBackground(Color.gray);
	jp6.setBackground(Color.gray);
	add(jp3);
	jp3.setBounds(248,90,85,75);
	jp3.setVisible(false);
	lb5.addMouseListener(new MouseListener() {
		public void mouseClicked(MouseEvent me) {
			  jp3.setVisible(true);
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
                    User_profile up=new User_profile(code);
                    up.setVisible(true);
                    up.setTitle("Team profile");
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
			  			Registration rt=new Registration(code);
                        rt.setTitle("Registrations");
                        rt.setVisible(true);
			  		}
			      });
		      jp6.addMouseListener(new MouseListener() {
			    	public void mouseEntered(MouseEvent me) {
			    		jp6.setBackground(Color.LIGHT_GRAY);
			    	}
			  		public void mouseExited(MouseEvent me) {
			  			jp6.setBackground(Color.gray);
			  		}
			  		public void mousePressed(MouseEvent me) {}
			  		public void mouseReleased(MouseEvent me) {}
			  		public void mouseClicked(MouseEvent me) {
			  			dispose();
                        Notifications nt=new Notifications(code);
                        nt.setTitle("Notifications");
                        nt.setVisible(true);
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
	
	add(jp1);
	jp1.setBounds(0,0,350,70);
	jp1.setBackground(Color.BLACK); //above panel

	b1.setBackground(Color.LIGHT_GRAY);
	
	add(jp2);
	jp2.setBounds(0,390,339,70);
	jp2.setBackground(Color.BLACK);
	jp2.setLayout(new GridLayout(1,4,0,3));
	b1.setFont(new Font("Times new Roman",Font.PLAIN,10));
	b2.setFont(new Font("Times new Roman",Font.PLAIN,9));        //below panel
	b3.setFont(new Font("Times new Roman",Font.PLAIN,10));
	b4.setFont(new Font("Times new Roman",Font.PLAIN,10));
	b1.setForeground(Color.black);
	b2.setForeground(Color.black);
	b3.setForeground(Color.black);
	b4.setForeground(Color.black);
	jp2.add(b1);
	jp2.add(b2);
	jp2.add(b3);
	jp2.add(b4);
	b2.addActionListener(new ActionListener() {
		public void actionPerformed(ActionEvent ae) {
			
			dispose();
			Tournament t1=new Tournament(code);
			t1.setTitle("Tournament");
			t1.setVisible(true);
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
	jp1.add(lb1);
	lb1.setFont(new Font("Times New Roman",Font.ITALIC,30));
	lb1.setBounds(5,40,100,40);
	lb1.setForeground(Color.WHITE);
	
	add(lb2);
	lb2.setFont(new Font("Times New Roman",Font.PLAIN,25));
	lb2.setForeground(Color.BLACK);
	lb2.setBounds(5,120,200,35);
	
	add(lb3);                                              //labels
	lb3.setFont(new Font("Times New Roman",Font.PLAIN,25));
	lb3.setForeground(Color.BLACK);
	lb3.setBounds(5,200,300,35);
	
	add(lb4);
	lb4.setFont(new Font("Times New Roman",Font.PLAIN,25));
	lb4.setForeground(Color.BLACK);
	lb4.setBounds(5,300,290,35);
	
}
	

}
