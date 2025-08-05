
package bank.management.system;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class Transactions extends JFrame implements ActionListener{
    JButton exit,deposit,widraw,fastcash,minis,pinchange,balancequery;
    String pinnumber;
    Transactions(String pinnumber){
        this.pinnumber=pinnumber;
         setLayout(null);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       ImageIcon imageicon=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg")); 
       Image atmimage=imageicon.getImage().getScaledInstance(700, 700, Image.SCALE_DEFAULT);
       ImageIcon imageicon1=new ImageIcon(atmimage);
       JLabel atmlabel=new JLabel(imageicon1);
       atmlabel.setBounds(0,0,700,700);
       add(atmlabel);
       JLabel textlabel=new JLabel("Please select your transaction");
       textlabel.setBounds(180,250,500,35);
      textlabel.setForeground(Color.WHITE);      
      atmlabel.add(textlabel);//will add text on frame not on image so that's why we use Image.add()
      
       deposit=new JButton("Deposit");
       deposit.setBounds(130,320,110,25);
        deposit.addActionListener(this);
       atmlabel.add(deposit);
          widraw=new JButton("Widraw");
       widraw.setBounds(270,320,110,25);
         widraw.addActionListener(this);
       atmlabel.add(widraw);
       
         fastcash=new JButton("Fast-Cash");
       fastcash.setBounds(130,350,110,25);
        fastcash.addActionListener(this);
       atmlabel.add(fastcash);
       
         minis=new JButton("M-Statement");
       minis.setBounds(270,350,110,25);
        minis.addActionListener(this);
       atmlabel.add(minis);
       
         pinchange=new JButton("Pin-Change");
       pinchange.setBounds(130,380,110,25);
        pinchange.addActionListener(this);
       atmlabel.add(pinchange);
       
         balancequery=new JButton("Bal-Enquiry");
       balancequery.setBounds(270,380,110,25);
         balancequery.addActionListener(this);
       atmlabel.add(balancequery);
       
       
        exit=new JButton("Exit");
       exit.setBounds(270,408,110,22);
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
            //dispose();
            new Login().setVisible(true);
        }
        else if(ae.getSource()==deposit){
            setVisible(false);
            new Deposit(pinnumber).setVisible(true);
        }
         else if(ae.getSource()==widraw){
            setVisible(false);
            new Widraw(pinnumber).setVisible(true);
        }
        else if(ae.getSource()==fastcash){
            setVisible(false);
            new Fastcash(pinnumber).setVisible(true);
        }
         else if(ae.getSource()==pinchange){
            setVisible(false);
            new Pinchange(pinnumber).setVisible(true);
        }
         else if(ae.getSource()==balancequery){
            setVisible(false);
            new BEnquiry(pinnumber).setVisible(true);
        }
        else if(ae.getSource()==minis){
           setVisible(false);
      new Ministatement(pinnumber).setVisible(true);
        }
       
           }
    public static void main(String[] args){
        new Transactions("");
    }   
}
