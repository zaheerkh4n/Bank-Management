
package bank.management.system;
 import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
public class BEnquiry extends JFrame implements ActionListener{
    String pinnumber;
    JButton back;
   BEnquiry(String pinnumber){
       this.pinnumber=pinnumber;
       setLayout(null);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       ImageIcon imageicon=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg")); 
       Image atmimage=imageicon.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
       ImageIcon imageicon1=new ImageIcon(atmimage);
       JLabel atmlabel=new JLabel(imageicon1);
       atmlabel.setBounds(0,0,700,700);
       add(atmlabel);
       
        back=new JButton("Back");
       back.setBounds(270,405,80,25);
         back.addActionListener(this);
       atmlabel.add(back);
       int balance=0;
       try{
           Conn conn=new Conn();
 ResultSet rs=conn.s.executeQuery("SELECT*FROM bank WHERE pinnumber='"+pinnumber+"'");
                while(rs.next()){
                    if(rs.getString("type").equals("Deposit")){
                            balance+=Integer.parseInt(rs.getString("amount"));
                    }
                    else{
                      balance-=Integer.parseInt(rs.getString("amount"));
  
                    }
                }       
       }catch(Exception e){
           System.out.println(e);
       }
       JLabel text=new JLabel("Your corrent balance is Rs "+ balance);
       text.setForeground(Color.WHITE);
       text.setBounds(140,280,400,30);
       atmlabel.add(text);
        setSize(700,700);
        setLocation(300,0);
        getContentPane().setBackground(Color.WHITE);
    // setUndecorated(true);
        setResizable(false);
   } 
   public void actionPerformed(ActionEvent ae){
       setVisible(false);
       new Transactions(pinnumber).setVisible(true);
   }
   
   public static void main(String[] args){
       new BEnquiry("").setVisible(true);
   }
}
