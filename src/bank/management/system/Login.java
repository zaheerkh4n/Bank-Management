package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;
import java.sql.*;
public class Login extends JFrame implements ActionListener{//ActionListener is an interface so we have to override its method and implemets action in that method
    JButton login,clear,signup;
    JTextField cardtextfield;
    JPasswordField pintextfield;
    Login(){
        setTitle("AUTOMATED TELLER MACHINE");//sets  frame title
        setLayout(null); //default layout became null
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));//we get an image and stored in i1 variable 
       Image i2=i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
       // note:- we can not pass image to label as like ImageIcon for that we have to pass image to imageicon then we can pass imageicon to label
        ImageIcon i3=new ImageIcon(i2);//we pass image to imageicon
       JLabel label =new JLabel(i3);//we pased that image to Label label indirectly
       label.setBounds(70,10,100,100);
        add(label);// we added that label on frame
        // note:-we can write any content on frame using label
        
        JLabel text=new JLabel("Welcome to ATM");
        text.setFont(new Font("Osward",Font.BOLD,38));
        text.setBounds(200,40,400,40);
        add(text); 
        
        JLabel cardno=new JLabel("Card No.");
        cardno.setFont(new Font("Raleway",Font.BOLD,28));
        cardno.setBounds(120,150,250,30);
        add(cardno);
        
         cardtextfield =new JTextField();
        cardtextfield.setBounds(300,150,230,30);
        cardtextfield.setFont(new Font("arial",Font.BOLD,14));
        add(cardtextfield);
        
         JLabel pin=new JLabel("PIN");
        pin.setFont(new Font("Osward",Font.BOLD,28));
        pin.setBounds(120,220,250,40);
        add(pin);
        
         pintextfield =new JPasswordField();
        pintextfield.setBounds(300,220,230,30);
        pintextfield.setFont(new Font("Arial",Font.BOLD,14));
        add(pintextfield);
        
         login =new JButton("SIGN IN");
        login.setBounds(300,300,100,30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);
        
         clear =new JButton("CLEAR");
        clear.setBounds(430,300,100,30);
        clear.setBackground(Color.BLACK);
        clear.setForeground(Color.WHITE);
        clear.addActionListener(this);
        add(clear);
        
         signup =new JButton("SIGN UP");
        signup.setBounds(300,350,230,30);
        signup.setBackground(Color.BLACK);
        signup.setForeground(Color.WHITE);
        signup.addActionListener(this);
        add(signup);
        
        getContentPane().setBackground(Color.WHITE);// for selecting all frame we use this (getContentPane) function
        setSize(800,480);//set frame size
        setVisible(true);//set frame visibility which is invisible by default
        setLocation(300,200);
        setResizable(false);
    }
   
    @Override
    public void actionPerformed(ActionEvent ae){//Actionevent class tells which button is clicked
     if(ae.getSource()==login){
         Conn conn=new Conn();
         String pinnumber=pintextfield.getText();
         String cardnumber=cardtextfield.getText();
         try{
         String query="(SELECT * FROM login WHERE cardnumber='"+cardnumber+"' AND pinnumber='"+pinnumber+"')";
        ResultSet rs=conn.s.executeQuery(query);
        if(rs.next()){//return true if data is matched
             setVisible(false);
         new Transactions(pinnumber).setVisible(true);
        }else{
            JOptionPane.showMessageDialog(null,"Invalid card or pin number");
        }
      }catch(Exception e){
          System.out.println(e);
      }
     }else if(ae.getSource()==clear){
         pintextfield.setText("");
         cardtextfield.setText("");
     }else if(ae.getSource()==signup){
         setVisible(false);
         new SignupOne().setVisible(true);
         }
    }
    
    public static void main(String[] args) {
        new Login();
    }
  
}
