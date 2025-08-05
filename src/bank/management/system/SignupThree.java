package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;
public class SignupThree extends JFrame implements ActionListener{

JRadioButton b1,b2,b3,b4;
JCheckBox c1,c2,c3,c4,c5,c6,c7;
JButton submit,back;
String random;
  SignupThree(String random){
      this.random=random;
       setLayout(null);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       ImageIcon i21=new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
       Image i22=i21.getImage().getScaledInstance(100, 100,Image.SCALE_DEFAULT);
       ImageIcon i23=new ImageIcon(i22);
       JLabel label2=new JLabel(i23);
       label2.setBounds(180,15,85,85);
       add(label2);
JLabel t3=new JLabel("Page 3: Account Details");
t3.setBounds(280,40,400,40);
t3.setFont(new Font("Railway",Font.BOLD,22));
add(t3);

JLabel type=new JLabel("Account Type");
type.setBounds(100,100,200,30);
type.setFont(new Font("Railway",Font.BOLD,22));
add(type);
 b1=new JRadioButton("Saving Account");
b1.setFont(new Font("Railway",Font.BOLD,14));
b1.setBackground(Color.WHITE);
b1.setBounds(100,150,150,20);
add(b1);
 b2=new JRadioButton("Fixed Deposit Account");
b2.setFont(new Font("Railway",Font.BOLD,14));
b2.setBackground(Color.WHITE);
b2.setBounds(350,150,250,20);
add(b2);
 b3=new JRadioButton("Current Account");
b3.setFont(new Font("Railway",Font.BOLD,14));
b3.setBackground(Color.WHITE);
b3.setBounds(100,200,150,20);
add(b3);
 b4=new JRadioButton("Recuring Deposit Account");
b4.setFont(new Font("Railway",Font.BOLD,14));
b4.setBackground(Color.WHITE);
b4.setBounds(350,200,250,20);
add(b4);
ButtonGroup g1=new ButtonGroup();
g1.add(b1);
g1.add(b2);
g1.add(b3);
g1.add(b4);

JLabel card=new JLabel("Card Number");
card.setBounds(100,270,200,30);
card.setFont(new Font("Railway",Font.BOLD,22));
add(card);
JLabel number=new JLabel(" XXXX-XXXX-XXXX-4154");
number.setBounds(330,270,400,30);
number.setFont(new Font("Railway",Font.BOLD,18));
add(number);
JLabel detail=new JLabel("your 16 digit Card Number");
detail.setBounds(100,300,300,15);
detail.setFont(new Font("Railway",Font.BOLD,10));
add(detail);
JLabel pindetail=new JLabel("your 4 digit Password");
pindetail.setBounds(100,350,300,15);
pindetail.setFont(new Font("Railway",Font.BOLD,10));
add(pindetail);
JLabel pin=new JLabel("Pin");
pin.setBounds(100,320,200,30);
pin.setFont(new Font("Railway",Font.BOLD,22));
add(pin);
JLabel pnumber=new JLabel(" XXXX");
pnumber.setBounds(330,320,200,30);
pnumber.setFont(new Font("Railway",Font.BOLD,18));
add(pnumber);
JLabel service=new JLabel("Services Required");
service.setBounds(100,380,200,30);
service.setFont(new Font("Railway",Font.BOLD,22));
add(service);
c1=new JCheckBox("ATM CARD");
c1.setBackground(Color.WHITE);
c1.setFont(new Font("Railway",Font.BOLD,18));
c1.setBounds(100,420,200,30);
add(c1);
c2=new JCheckBox("internet Banking");
c2.setBackground(Color.WHITE);
c2.setFont(new Font("Railway",Font.BOLD,18));
c2.setBounds(350,420,200,30);
add(c2);
c3=new JCheckBox("Mobile Banking");
c3.setBackground(Color.WHITE);
c3.setFont(new Font("Railway",Font.BOLD,18));
c3.setBounds(100,450,230,30);
add(c3);
c4=new JCheckBox("Email Alerts");
c4.setBackground(Color.WHITE);
c4.setFont(new Font("Railway",Font.BOLD,18));
c4.setBounds(350,450,200,30);
add(c4);
c5=new JCheckBox("Cheque Book");
c5.setBackground(Color.WHITE);
c5.setFont(new Font("Railway",Font.BOLD,18));
c5.setBounds(100,480,200,30);
add(c5);
c6=new JCheckBox("E-Statement");
c6.setBackground(Color.WHITE);
c6.setFont(new Font("Railway",Font.BOLD,18));
c6.setBounds(350,480,200,30);
add(c6);
c7=new JCheckBox("I hereby declared that the above entered details are correct to the best of my knowledge");
c7.setBackground(Color.WHITE);
c7.setFont(new Font("Railway",Font.BOLD,14));
c7.setBounds(100,520,700,30);
add(c7);
 submit=new JButton("Submit");
submit.setBounds(420,560,100,40);
submit.setBackground(Color.BLACK);
submit.setForeground(Color.WHITE);
submit.setFont(new Font("Railway",Font.BOLD,14));
submit.addActionListener(this);
add(submit);

back=new JButton("Back");
back.setBounds(250,560,100,40);
back.setBackground(Color.BLACK);
back.setForeground(Color.WHITE);
back.setFont(new Font("Railway",Font.BOLD,14));
back.addActionListener(this);
add(back);

setSize(800,800);
setLocation(350,0);
getContentPane().setBackground(Color.WHITE);
setTitle("NEW ACCOUNT APPLICATION FORM PAGE-3");
setVisible(true);
setResizable(false);
}
  public void actionPerformed(ActionEvent ae){
      if(ae.getSource()== submit){
          String accounttype="";
          if(b1.isSelected()){
              accounttype="Saving Account";
          }
          else if(b2.isSelected()){
              accounttype="Fixed Deposit Account";
          }
          else if(b3.isSelected()){
              accounttype="Current Account";
          }
                   else if(b4.isSelected()){
              accounttype="Recuring Deposit Account";
          }
          String Form_No=random;
         Random random1=new Random();
         String cardnumber=""+Math.abs(random1.nextLong()%900000000L+5040678000000000L);
         String pinnumber=""+Math.abs(random1.nextLong()%9000L+1000L);
         String facility=null;
         if(c1.isSelected()){
             facility=facility+"  ATM Card";
         }
          if(c2.isSelected()){
             facility=facility+"  Internet Banking";
         }
          if(c3.isSelected()){
             facility=facility+"  Mobile Banking";
         }
          if(c4.isSelected()){
             facility=facility+"  Email And SMS  Alerts";
         }
          if(c5.isSelected()){
             facility=facility+"  Cheque Book ";
         }
          if(c6.isSelected()){
             facility=facility+"  E-Statement ";
         }
             try{
              if(accounttype.contentEquals(""))  {
                  JOptionPane.showMessageDialog(null,"select account type");
              } 
              else{
                  Conn conn =new Conn();
                  String query3="INSERT INTO signupthree VALUES('"+Form_No+"','"+accounttype+"','"+cardnumber+"','"+pinnumber+"','"+facility+"')";
             String query4="INSERT INTO login VALUES('"+Form_No+"','"+pinnumber+"','"+cardnumber+"')";
                  conn.s.executeUpdate(query3);
                  conn.s.executeUpdate(query4);
             JOptionPane.showMessageDialog(null,"CARD Number:"+cardnumber+"\nPIN:"+pinnumber);
             setVisible(false);
             new  Deposit(pinnumber).setVisible(true);
              }
             }catch(Exception e){
                 System.out.println(e);
             }
      }
      else if(ae.getSource()==back){
          setVisible(false);
          new SignupTwo(random).setVisible(true);
      }  
  }
public static void main(String[] args){

    new SignupThree("");  
}
}

