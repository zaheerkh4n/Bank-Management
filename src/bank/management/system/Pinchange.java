package bank.management.system;
 import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
public class Pinchange extends JFrame implements ActionListener{
String pinnumber;
JButton change,back;
JPasswordField pintextfield,pintextfield1,pintextfield2;
    Pinchange(String pinnumber){
        this.pinnumber=pinnumber;
         setLayout(null);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       ImageIcon imageicon=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg")); 
       Image atmimage=imageicon.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
       ImageIcon imageicon1=new ImageIcon(atmimage);
       JLabel atmlabel=new JLabel(imageicon1);
       atmlabel.setBounds(0,0,700,700);
       add(atmlabel);
       JLabel textlabel=new JLabel("enter previous pin");
       textlabel.setBounds(140,225,300,25);
      textlabel.setForeground(Color.WHITE);      
      atmlabel.add(textlabel);
      pintextfield=new JPasswordField();
       pintextfield.setBounds(140,255,250,25);
       pintextfield.setBackground(Color.WHITE);
       pintextfield.addActionListener(this);
       atmlabel.add(pintextfield);
       JLabel textlabe3=new JLabel("enter new pin");
       textlabe3.setBounds(140,285,300,25);
      textlabe3.setForeground(Color.WHITE);      
      atmlabel.add(textlabe3);
      pintextfield2=new JPasswordField();
       pintextfield2.setBounds(140,315,250,25);
       pintextfield2.setBackground(Color.WHITE);
       pintextfield2.addActionListener(this);
       atmlabel.add(pintextfield2);
       
      JLabel textlabe2=new JLabel("re-enter new pin");
       textlabe2.setBounds(140,345,300,25);
      textlabe2.setForeground(Color.WHITE);      
      atmlabel.add(textlabe2);
       pintextfield1=new JPasswordField();
       pintextfield1.setBounds(140,375,250,25);
       pintextfield1.setBackground(Color.WHITE);
       pintextfield1.addActionListener(this);
       atmlabel.add(pintextfield1);
       
        change=new JButton("Change Pin");
       change.setBounds(270,405,120,25);
         change.addActionListener(this);
       atmlabel.add(change);
       
       back=new JButton("Back");
       back.setBounds(170,405,80,25);
         back.addActionListener(this);
       atmlabel.add(back);

        setSize(700,700);
        setLocation(300,0);
        getContentPane().setBackground(Color.WHITE);
        setResizable(false);
    }
        public void actionPerformed(ActionEvent ae){

    String ppin=pintextfield.getText();
    String rpin=pintextfield2.getText();
     String npin=pintextfield1.getText();
     if(ae.getSource()==change){
          try{
              Conn conn=new Conn();
         String query="(SELECT * FROM login WHERE pinnumber='"+ppin+"')";
        ResultSet rs=conn.s.executeQuery(query);
        if(rs.next()){
                  if(ppin.equals("")){
         JOptionPane.showMessageDialog(null, "enter previous pin ");
     }
         else if(rpin.equals("")){
         JOptionPane.showMessageDialog(null, "enter new pin  ");
     }
         else if(npin.equals("")){
         JOptionPane.showMessageDialog(null, "re-enter new pin ");
     }
      else if(!npin.equals(rpin)){
         JOptionPane.showMessageDialog(null, "new pin does not match");
         return;
     }
         else {
           try{
             String query1="UPDATE bank SET pinnumber='"+npin+"'  WHERE pinnumber = '"+pinnumber+"' ";
             String query2="UPDATE login SET pinnumber='"+npin+"' WHERE pinnumber = '"+pinnumber+"' ";
             String query3="UPDATE signupthree SET pinnumber='"+npin+"' WHERE pinnumber = '"+pinnumber+"' ";
             conn.s.executeUpdate(query1);
             conn.s.executeUpdate(query2);
             conn.s.executeUpdate(query3);
              JOptionPane.showMessageDialog(null, "pin change suffessfully ");
              setVisible(false);
              new Transactions(pinnumber).setVisible(true);
     }catch(Exception e){
    System.out.println(e);
}
      }
        }    else{
 JOptionPane.showMessageDialog(null, "previous pin is incorrect ");                         
                          }
       }catch(Exception e){
    System.out.println(e);
}            
     }
     else if(ae.getSource()==back){
         setVisible(false);
         new Transactions(pinnumber).setVisible(true);
     }
        }
public static void main(String[] args){
  new Pinchange("").setVisible(true);  
}
}