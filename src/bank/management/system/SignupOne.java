package bank.management.system;
import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.awt.event.*;
//import com.toedter.calender.JDateChooser;
public class SignupOne extends JFrame  implements ActionListener{
    Random ran=new Random();
    public String random =""+Math.abs((ran.nextLong()%9000L)+1000L);
    JTextField nametextfield,fnametextfield,addresstextfield,dbirthtextfield,eaddresstextfield,statetextfield,pintextfield,citytextfield;
    JButton button,back;
    JRadioButton status,status1,status2,genderradiobutton1,genderradiobutton;
  SignupOne(){
      
      setLayout(null);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     ImageIcon i11=new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
     Image i12=i11.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
     ImageIcon i13=new ImageIcon(i12);
     JLabel imagelabel=new JLabel(i13);
     imagelabel.setBounds(20,20,100,100);
     add(imagelabel);
      JLabel formno =new JLabel("APPLICATION FORM NO. "+ random);
      formno.setFont(new Font("railway",Font.BOLD,38));
      formno.setBounds(120,30,600,40);
      add(formno);
      
      JLabel personaldetails =new JLabel("Page 1: Personal Details");
      personaldetails.setFont(new Font("railway",Font.BOLD,22));
      personaldetails.setBounds(290,80,400,30);
      add(personaldetails);
      
      JLabel name =new JLabel("Name:");
      name.setFont(new Font("railway",Font.BOLD,18));
      name.setBounds(80,180,60,40);
      add(name);
 nametextfield =new JTextField();
      nametextfield.setBounds(240,190,500,30);
      add(nametextfield);
      
      JLabel fname =new JLabel("Father's Name:");
      fname.setFont(new Font("railway",Font.BOLD,18));
      fname.setBounds(80,220,140,40);
      add(fname);
       fnametextfield =new JTextField();
      fnametextfield.setBounds(240,230,500,30);
      add(fnametextfield);
      
      JLabel dbirth =new JLabel("Date Of Birth:");
      dbirth.setFont(new Font("railway",Font.BOLD,18));
      dbirth.setBounds(80,260,140,40);
      add(dbirth);
//      JDateChooser dbirthtdatechooser =new JDateChooser();
//     dbirthdatechooser.setBounds(280,260,250,30);
//     dbirthdatechooser.setForeground(Color.BLACK);
 dbirthtextfield=new JTextField();
dbirthtextfield.setBounds(240,270,500,30);
add(dbirthtextfield);
JLabel gender =new JLabel("Gender:");
      gender.setFont(new Font("railway",Font.BOLD,18));
      gender.setBounds(80,300,80,40);
      add(gender);
 genderradiobutton = new JRadioButton("Male");
      genderradiobutton.setBounds(300,310,100,30);
      add(genderradiobutton);
      genderradiobutton.setBackground(Color.WHITE);
 genderradiobutton1 = new JRadioButton("Female");
      genderradiobutton1.setBounds(450,310,100,30);
      add(genderradiobutton1);
 genderradiobutton1.setBackground(Color.WHITE);
ButtonGroup gendergroup=new ButtonGroup();
gendergroup.add(genderradiobutton);
gendergroup.add(genderradiobutton1);
      JLabel eaddress =new JLabel("Email Address:");
      eaddress.setFont(new Font("railway",Font.BOLD,18));
      eaddress.setBounds(80,340,140,40);
      add(eaddress);
 eaddresstextfield =new JTextField();
      eaddresstextfield.setBounds(240,350,500,30);
      add(eaddresstextfield);
      
      JLabel mstatus =new JLabel("Marital Status:");
      mstatus.setFont(new Font("railway",Font.BOLD,18));
      mstatus.setBounds(80,380,140,40);
      add(mstatus);
       status = new JRadioButton("Married");
      status.setBounds(300,390,100,30);
       status.setBackground(Color.WHITE);
      add(status);
       status1 = new JRadioButton("Unmarried");
      status1.setBounds(450,390,100,30);
       status1.setBackground(Color.WHITE);
      add(status1);
       status2 = new JRadioButton("Others");
      status2.setBounds(600,390,100,30);
       status2.setBackground(Color.WHITE);
      add(status2);
ButtonGroup statusgroup=new ButtonGroup();
statusgroup.add(status);
statusgroup.add(status1);
statusgroup.add(status2);
      JLabel address =new JLabel("Address:");
      address.setFont(new Font("railway",Font.BOLD,18));
      address.setBounds(80,420,80,40);
      add(address);
 addresstextfield =new JTextField();
      addresstextfield.setBounds(240,430,500,30);
      add(addresstextfield);
      
JLabel city =new JLabel("City:");
      city.setFont(new Font("railway",Font.BOLD,18));
      city.setBounds(80,460,60,40);
      add(city);
       citytextfield =new JTextField();
      citytextfield.setBounds(240,470,500,30);
      add(citytextfield);
      
JLabel pcode =new JLabel("Pin Code:");
      pcode.setFont(new Font("railway",Font.BOLD,18));
      pcode.setBounds(80,500,140,40);
      add(pcode);
       pintextfield =new JTextField();
      pintextfield.setBounds(240,510,500,30);
      add(pintextfield);
      
JLabel state =new JLabel("State:");
      state.setFont(new Font("railway",Font.BOLD,18));
      state.setBounds(80,540,80,40);
      add(state);
       statetextfield =new JTextField();
      statetextfield.setBounds(240,550,500,30);
      add(statetextfield);
 button =new JButton("Next");
button.setBounds(620,600,80,30);
button.setBackground(Color.BLACK);
button.setForeground(Color.WHITE);
button.setFont(new Font("Railway",Font.BOLD,14));
button.addActionListener(this);
add(button);
 back=new JButton("Back");
       back.setBounds(500,600,80,30);
       back.setBackground(Color.BLACK);
back.setForeground(Color.WHITE);
back.setFont(new Font("Railway",Font.BOLD,14));
       back.addActionListener(this);
       add(back);
       
      getContentPane().setBackground(Color.WHITE);//getContentpane poora frame utha ke dega and setbackground color set karega poore frame me
       setSize(800,800);
       setLocation(350,10);
       setVisible(true);
       setResizable(false);
    }
  public void actionPerformed(ActionEvent ae){
      String Form_No=random;
      String Name=nametextfield.getText();
      String Father_Name=fnametextfield.getText();
      String Address=addresstextfield.getText();
      String Email=eaddresstextfield.getText();
      String State=statetextfield.getText();
      String City=citytextfield.getText();
      String Pin_Code=pintextfield.getText();
      String DOB=dbirthtextfield.getText();
      String Maritalstatus=null;
       if(status.isSelected()){
          Maritalstatus="Maaried";
      }
      else if(status1.isSelected()){
          Maritalstatus="Unmarried";
      }
      else if(status2.isSelected()){
          Maritalstatus="Others";
      }
      String Gender=null;
      if(genderradiobutton.isSelected()){
          Gender="Male";
      }
      else if(genderradiobutton1.isSelected()){
          Gender="Female";
      } 
            try{
              if(ae.getSource()==back){
 setVisible(false);
 new Login().setVisible(true);
 }
                else if(Name.equals("")){
              JOptionPane.showMessageDialog(null, "name is required");
          }
          else if(Father_Name.equals("")){
              JOptionPane.showMessageDialog(null, "father's name is required");
          }
          else if(Address.equals("")){
              JOptionPane.showMessageDialog(null, "address is required");
          }
          else if(Email.equals("")){
              JOptionPane.showMessageDialog(null, "Email address is required");
          }
          else if(City.equals("")){
              JOptionPane.showMessageDialog(null, "city name is required");
          }
          else if(DOB.equals("")){
              JOptionPane.showMessageDialog(null, "Date of birth  is required");
          }
          else if(Pin_Code.equals("")){
              JOptionPane.showMessageDialog(null, "pin code is required");
          }
          else if(State.equals("")){
              JOptionPane.showMessageDialog(null, "state name is required");
          }
          else  {
              Conn c=new Conn();
              String query="INSERT INTO signup VALUES('"+Form_No+"','"+Name+"','"+Father_Name+"','"+Address+"','"+Email+"','"+State+"','"+Pin_Code+"','"+DOB+"','"+Maritalstatus+"')";
 c.s.executeUpdate(query);
if(ae.getSource()==button){
 setVisible(false);
 new SignupTwo(random).setVisible(true);
 }
          }
      }
      catch(Exception e){
          System.out.println(e);
      }
  }
   public static void main(String[] args){
       new SignupOne();
   }
}
