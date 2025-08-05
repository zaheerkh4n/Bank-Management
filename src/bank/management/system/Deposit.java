package bank.management.system;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.Date;
public class Deposit extends JFrame implements ActionListener{
    String pinnumber;
    JButton deposit,back;
    JTextField depositfield;
    Deposit(String pinnumber){
        this.pinnumber=pinnumber;
         setLayout(null);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ImageIcon imageicon1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg")); 
       Image depositimage=imageicon1.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
       ImageIcon imageicon2=new ImageIcon(depositimage);
       JLabel depositlabel=new JLabel(imageicon1);
       depositlabel.setBounds(0,0,700,700);
       add(depositlabel);
       JLabel text=new JLabel("Enter the amount you want to deposit");
       text.setBounds(70,250,400,35);
       text.setFont(new Font("Railway",Font.BOLD,16));
      text.setForeground(Color.WHITE);      
      depositlabel.add(text);
        depositfield=new JTextField();
       depositfield.setBounds(70,300,350,30);
       depositfield.setBackground(Color.WHITE);
              depositlabel.add(depositfield);
              
        deposit=new JButton("Deposit");
       deposit.setBounds(340,400,80,40);
       deposit.addActionListener(this);
       depositlabel.add(deposit);
       
         back=new JButton("Back");
       back.setBounds(240,400,80,40);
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
          else if(ae.getSource()==deposit){
              String depositamount=depositfield.getText();
            if(depositamount.equals("")){
                JOptionPane.showMessageDialog(null,"Write amount yow want to deposit");
            }
            else{
                try{
        Date date=new Date();
                Conn conn=new Conn();
               String query="INSERT INTO bank VALUES('"+pinnumber+"','"+date+"','Deposit','"+depositamount+"')";
               conn.s.executeUpdate(query);
               JOptionPane.showMessageDialog(null,"Rs"+depositamount+" is Deposited Successfully");
              setVisible(false);
              new Transactions(pinnumber).setVisible(true);
            }catch(Exception e){
                System.out.println(e);
            }              
         }
}
        
    }
    public static void main(String[] args){
        new Deposit("");
    }
}
