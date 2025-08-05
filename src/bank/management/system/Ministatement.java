package bank.management.system;
import java.awt.*;
import javax.swing.*;
import java.sql.*;
import net.proteanit.sql.*;
import java.awt.event.*;
public class Ministatement extends JFrame implements ActionListener{
    String pinnumber;
    JLabel card,balance;
    JTable tablename;
    JButton back;
    Ministatement(String pinnumber){
        this.pinnumber=pinnumber;
         setLayout(null);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       back=new JButton("Back");
back.setBounds(700,500,80,30);
back.setBackground(Color.BLACK);
back.setForeground(Color.WHITE);
back.addActionListener(this);
add(back);
        JLabel bank=new JLabel("Indian Bank");
        bank.setBounds(300,20,100,20);
        add(bank);
        
         card = new JLabel();
        card.setBounds(300,60,300,35);
        add(card);
        
         balance=new JLabel();
       balance.setBounds(300,500,300,30);
        add(balance);
        JLabel lb=new JLabel("Pinnumber");
        lb.setBounds(5,100,170,30);
        add(lb);
         JLabel lb1=new JLabel("Date");
        lb1.setBounds(195,100,200,30);
        add(lb1);
         JLabel lb2=new JLabel("Type");
        lb2.setBounds(391,100,170,30);
        add(lb2);
         JLabel lb3=new JLabel("Amount");
        lb3.setBounds(570,100,170,30);
        add(lb3);
        tablename=new JTable();
tablename.setBounds(5,140,750,440);
add(tablename);
    try{
           Conn c=new Conn();
           ResultSet rs=c.s.executeQuery("SELECT * FROM login  WHERE pinnumber= '"+pinnumber+"' ");
while(rs.next()){
           card.setText("Card Number:" + rs.getString("cardnumber").substring(0, 4) +"XXXXXXXXXXXX"+ rs.getString("cardnumber").substring(12));
           }
        }catch(Exception e){
            System.out.println(e);
        }
    try{ 
             Conn conn =new Conn();
             String st="SELECT * FROM bank  WHERE pinnumber='"+pinnumber+"'";
             ResultSet rs=conn.s.executeQuery(st);
tablename.setModel(DbUtils.resultSetToTableModel(rs));
             
//                         while(rs.next()){
//                mini.setText(mini.getText() + "<html>"+ rs.getString("date")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("type")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("amount")+"<br><br><br><html>");
//    } 
             }catch(Exception e){
             System.out.println(e);
         }
           try{
              int bal=0;
              Conn conn=new Conn();
 ResultSet rs=conn.s.executeQuery("SELECT * FROM bank WHERE pinnumber='"+pinnumber+"'");
                while(rs.next()){
 if(rs.getString("type").equals("Deposit")){
    bal+=Integer.parseInt(rs.getString("amount"));
    }
    else{
    bal-=Integer.parseInt(rs.getString("amount"));
                    }   
             balance.setText("Your Current Balance is Rs: "+bal);
                } 
         }catch(Exception e){
             System.out.println(e);
         }
               setSize(800,600);
        setLocation(200,50);
        getContentPane().setBackground(Color.WHITE);
            setResizable(false);
            setTitle("Mini-Statement");
    }
    public void actionPerformed(ActionEvent ae){
        setVisible(false);
        new Transactions("").setVisible(true);
    }
    public static void main(String[] args){
        new Ministatement("").setVisible(true);
    }
}
