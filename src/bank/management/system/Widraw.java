package bank.management.system;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.util.Date;
public class Widraw extends JFrame implements ActionListener{
     String pinnumber;
    JButton Widrawal,back;
    JTextField depositfield;
    Widraw(String pinnumber){
        this.pinnumber=pinnumber;
         setLayout(null);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ImageIcon imageicon1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg")); 
       Image depositimage=imageicon1.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
       ImageIcon imageicon2=new ImageIcon(depositimage);
       JLabel depositlabel=new JLabel(imageicon2);
       depositlabel.setBounds(0,0,700,700);
       add(depositlabel);
       JLabel text=new JLabel("Enter the amount you want to Withdraw");
       text.setBounds(130,250,300,35);
      text.setForeground(Color.WHITE);      
      depositlabel.add(text);
        depositfield=new JTextField();
       depositfield.setBounds(130,300,250,30);
       depositfield.setBackground(Color.WHITE);
       depositlabel.add(depositfield);
        Widrawal=new JButton("Withdraw");
       Widrawal.setBounds(300,380,100,30);
       Widrawal.addActionListener(this);
       depositlabel.add(Widrawal);
         back=new JButton("Back");
       back.setBounds(180,380,100,30);
       back.addActionListener(this);
       depositlabel.add(back);

       setSize(700,700);
       setLocation(300,0);
       setResizable(false);
       setVisible(true);
       
    }
    public void actionPerformed(ActionEvent ae){
         if(ae.getSource()==back){
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }
       else if (ae.getSource()==Widrawal){
           int balance=0;
            try{
                String depositamount=depositfield.getText();
        Conn conn=new Conn();
      ResultSet rs=conn.s.executeQuery("SELECT * FROM bank WHERE pinnumber = '"+pinnumber+"' ");
                while(rs.next()){
                    if(rs.getString("type").equals("Deposit")){
                            balance+=Integer.parseInt(rs.getString("amount"));
                    }
                    else{
                      balance-=Integer.parseInt(rs.getString("amount"));
  
                    }
                }
       if(ae.getSource()==Widrawal && balance<Integer.parseInt(depositamount)){
          JOptionPane.showMessageDialog(null,"Not Sufficiant Amount");
          return;
}else{
           Date date=new Date();
               String query="INSERT INTO bank VALUES('"+pinnumber+"','"+date+"','Withdraw','"+depositamount+"')";
               conn.s.executeUpdate(query);
               JOptionPane.showMessageDialog(null,"Rs"+depositamount+" is Widrawal successfully");
              setVisible(false);
              new Transactions(pinnumber).setVisible(true);
       }
            }catch(Exception e){
                System.out.println(e);
            }              
            }
    }
    public static void main(String[] args){
        new Widraw("");
    }
}
