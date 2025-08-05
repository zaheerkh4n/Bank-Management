package bank.management.system;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.Date;
import java.sql.*;
public class Fastcash extends JFrame implements ActionListener{
    JButton exit,deposit,widraw,fastcash,minis;
    String pinnumber;
    Fastcash(String pinnumber){
        this.pinnumber=pinnumber;
         setLayout(null);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       ImageIcon imageicon=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg")); 
       Image atmimage=imageicon.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
       ImageIcon imageicon1=new ImageIcon(atmimage);
       JLabel atmlabel=new JLabel(imageicon1);
       atmlabel.setBounds(0,0,700,700);
       add(atmlabel);
       JLabel textlabel=new JLabel("select Widrawal ammount");
       textlabel.setBounds(180,250,500,35);
      textlabel.setForeground(Color.WHITE);      
      atmlabel.add(textlabel);//will add text on frame not on image so that's why we use Image.add()
      
       deposit=new JButton("1000");
       deposit.setBounds(130,320,110,25);
        deposit.addActionListener(this);
       atmlabel.add(deposit);
          widraw=new JButton("2000");
       widraw.setBounds(270,320,110,25);
         widraw.addActionListener(this);
       atmlabel.add(widraw);
       
         fastcash=new JButton("5000");
       fastcash.setBounds(130,350,110,25);
        fastcash.addActionListener(this);
       atmlabel.add(fastcash);
       
         minis=new JButton("10000");
       minis.setBounds(270,350,110,25);
        minis.addActionListener(this);
       atmlabel.add(minis);
             
        exit=new JButton("Back");
       exit.setBounds(270,410,110,20);
       exit.addActionListener(this);
       atmlabel.add(exit);
       
        setSize(700,700);
        setLocation(300,0);
        getContentPane().setBackground(Color.WHITE);
        setResizable(false);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==exit){
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }
         else {
            try{
                   String amount=((JButton)ae.getSource()).getText();//ae.getSource gives object so we typecast it into JButton
                Conn conn=new Conn();
      ResultSet rs=conn.s.executeQuery("SELECT*FROM bank WHERE pinnumber='"+pinnumber+"'");
                int balance=0;
                while(rs.next()){
                    if(rs.getString("type").equals("Deposit")){
                            balance+=Integer.parseInt(rs.getString("amount"));
                    }
                    else{
                      balance-=Integer.parseInt(rs.getString("amount"));
  
                    }
                }
       if(ae.getSource()!=exit && balance<Integer.parseInt(amount)){
          JOptionPane.showMessageDialog(null,"Not Sufficiant Amount");
          return;
}
       else{
           Date date=new Date();
               String query="INSERT INTO bank VALUES('"+pinnumber+"','"+date+"','Withdraw','"+amount+"')";
               conn.s.executeUpdate(query);
               JOptionPane.showMessageDialog(null,"Rs"+amount+" is Widrawal Successfully");
              setVisible(false);
              new Transactions(pinnumber).setVisible(true);
                }
            }catch(Exception e){
                System.out.println(e);
            }        
        }
           }
    public static void main(String[] args){
        new Fastcash("");
    }   
}

