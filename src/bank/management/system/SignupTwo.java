package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class SignupTwo extends JFrame implements ActionListener{
    JComboBox religionbox,categorybox,incomebox,educationbox,occupationbox;
    JTextField aadharfield,panfield;
    JButton next1,back;
          JRadioButton   yes,no,eaccountbutton,eaccountbutton1;
      String random;
    SignupTwo(String random){
        this.random=random;
         setLayout(null);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("NEW ACCOUNT APPLICATION FORM-PAGE 2");
        ImageIcon i21=new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
       Image i22=i21.getImage().getScaledInstance(100, 100,Image.SCALE_DEFAULT);
       ImageIcon i23=new ImageIcon(i22);
       JLabel label2=new JLabel(i23);
       label2.setBounds(30,30,85,85);
       add(label2);
        JLabel details=new JLabel("Page 2: Additional Details");
        details.setBounds(120,40,600,50);
        details.setFont(new Font("Railway",Font.BOLD,38));
        add(details);
        JLabel formno1=new JLabel("Form No: "+random);
        formno1.setBounds(620,10,140,40);
        formno1.setFont(new Font("Railway",Font.BOLD,18));
        add(formno1);
        JLabel religion =new JLabel("Religion:");
        religion.setBounds(90,150,140,30);
        religion.setFont(new Font("Railway",Font.BOLD,22));
        add(religion);
        String[] stringname={"Hindu","Muslim","sikh","Christian","Other"};
         religionbox=new JComboBox(stringname);
        religionbox.setBounds(300,150,400,30);
        religionbox.setBackground(Color.WHITE);
        add(religionbox);
        
        JLabel category =new JLabel("Category:");
        category.setBounds(90,200,140,30);
        category.setFont(new Font("Railway",Font.BOLD,22));
        add(category);
         String[] stringcategory={"General","OBC","SC","ST","Other"};
         categorybox=new JComboBox(stringcategory);
        categorybox.setBounds(300,200,400,30);
        categorybox.setBackground(Color.WHITE);
        add(categorybox);
        
        JLabel income =new JLabel("Income:");
        income.setBounds(90,250,140,30);
        income.setFont(new Font("Railway",Font.BOLD,22));
        add(income);
         String[] stringincome={"Null","<1,50,000","<2,50,000","<5,00,000","Upto 10,00,000","Above 10,00,000"};
         incomebox=new JComboBox(stringincome);
        incomebox.setBounds(300,250,400,30);
        incomebox.setBackground(Color.WHITE);
        add(incomebox);
        
        JLabel education =new JLabel("Educational");
        education.setBounds(90,300,140,30);
        education.setFont(new Font("Railway",Font.BOLD,22));
        add(education);
         String[] stringeducation={"Non-Graduate","Graduate","Post-Graduate","Doctrate","Others"};
         educationbox=new JComboBox(stringeducation);
        educationbox.setBounds(300,300,400,30);
        educationbox.setBackground(Color.WHITE);
        add(educationbox);
        
        JLabel qualification =new JLabel("Qualification:");
        qualification.setBounds(90,320,140,30);
        qualification.setFont(new Font("Railway",Font.BOLD,22));
        add(qualification);
        
        JLabel occupation =new JLabel("Occupation:");
        occupation.setBounds(90,370,140,30);
        occupation.setFont(new Font("Railway",Font.BOLD,22));
        add(occupation);
         String[] stringoccupation={"Salaried","self-Employed","Business","student","Retired","Others"};
         occupationbox=new JComboBox(stringoccupation);
        occupationbox.setBounds(300,370,400,30);
        occupationbox.setBackground(Color.WHITE);
        add(occupationbox);
        
        JLabel panno =new JLabel("PAN Number:");
        panno.setBounds(90,420,160,30);
        panno.setFont(new Font("Railway",Font.BOLD,22));
        add(panno);
         panfield=new JTextField();
        panfield.setBounds(300,420,400,30);
        panfield.setFont(new Font("Railway",Font.BOLD,24));
        add(panfield);

        JLabel adharno =new JLabel("Aadhar Number:");
        adharno.setBounds(90,470,180,30);
        adharno.setFont(new Font("Railway",Font.BOLD,22));
        add(adharno);
         aadharfield=new JTextField();
        aadharfield.setBounds(300,470,400,30);
        aadharfield.setFont(new Font("Railway",Font.BOLD,24));
        add(aadharfield);
        
        JLabel seniorcitizen =new JLabel("Senior Citizen:");
        seniorcitizen.setBounds(90,520,180,30);
        seniorcitizen.setFont(new Font("Railway",Font.BOLD,22));
        add(seniorcitizen);
          yes=new JRadioButton("Yes");
        yes.setBounds(340,520,60,30);
        yes.setBackground(Color.WHITE);
        add(yes);
         no=new JRadioButton("No");
        no.setBounds(490,520,60,30);
        no.setBackground(Color.WHITE);
        add(no);
        ButtonGroup yesbutton=new ButtonGroup();
        yesbutton.add(yes);
        yesbutton.add(no);
        
        JLabel existingaccount =new JLabel("Exiting Account:");
        existingaccount.setBounds(90,570,180,30);
        existingaccount.setFont(new Font("Railway",Font.BOLD,22));
        add(existingaccount);
         eaccountbutton=new JRadioButton("Yes");
        eaccountbutton.setBounds(340,570,60,30);
        eaccountbutton.setBackground(Color.WHITE);
        add(eaccountbutton);
         eaccountbutton1=new JRadioButton("No");
        eaccountbutton1.setBounds(490,570,60,30);
        eaccountbutton1.setBackground(Color.WHITE);
        add(eaccountbutton1);
        ButtonGroup yesbutton1=new ButtonGroup();
        yesbutton1.add(eaccountbutton1);
        yesbutton1.add(eaccountbutton);
         next1=new JButton("Next");
        next1.setBounds(600,600,90,40);
next1.setBackground(Color.BLACK);
next1.setForeground(Color.WHITE);
next1.setFont(new Font("Railway",Font.BOLD,18));
next1.addActionListener(this);
add(next1);
 back=new JButton("Back");
        back.setBounds(470,600,90,40);
back.setBackground(Color.BLACK);
back.setForeground(Color.WHITE);
back.setFont(new Font("Railway",Font.BOLD,18));
back.addActionListener(this);
add(back);

        setSize(800,800);
        setVisible(true);
        getContentPane().setBackground(Color.WHITE);
        setLocation(350,10);
    setResizable(false);
    }
    public void actionPerformed(ActionEvent a){
        if(a.getSource()==back){
     setVisible(false);
     new SignupOne().setVisible(true);
        }
             String Form_No=random;
      String Religion=(String)religionbox.getSelectedItem();
      String Income=(String)incomebox.getSelectedItem();
      String Occupation=(String)occupationbox.getSelectedItem();
      String Education=(String)educationbox.getSelectedItem();
      String Category=(String)categorybox.getSelectedItem();
      String Aadhar=aadharfield.getText();
      String PAN=panfield.getText();
      String Senior_Citizen=null;
       if(yes.isSelected()){
          Senior_Citizen="Yes";
      }
      else if(no.isSelected()){
          Senior_Citizen="No";
      }
      String Exiting_Account=null;
      if(eaccountbutton.isSelected()){
          Exiting_Account="Yes";
      }
      else if(eaccountbutton1.isSelected()){
          Exiting_Account="No";
      } 
      try{
           if(a.getSource()==next1){  
      if(Exiting_Account.equals("")){
              JOptionPane.showMessageDialog(null, "Fill Exiting_Account information");
          }
          else if(Senior_Citizen.equals("")){
              JOptionPane.showMessageDialog(null, "Fill Senior_Citizen  Information");
          }
          else if(PAN.equals("")){
              JOptionPane.showMessageDialog(null, "Pan number is required");
          }
          else if(Aadhar.equals("")){
              JOptionPane.showMessageDialog(null, "Aadhar number is required");
          }
          else if(Religion.equals("")){
              JOptionPane.showMessageDialog(null, "Select religion");
          }
          else if(Income.equals("")){
              JOptionPane.showMessageDialog(null, "select income");
          }
          else if(Occupation.equals("")){
              JOptionPane.showMessageDialog(null, "select ocupation");
          }
          else if(Education.equals("")){
              JOptionPane.showMessageDialog(null, "select education ");
          }  
       else{
              Conn conn=new Conn();
              String query1="INSERT INTO signupTwo VALUES('"+Form_No+"','"+Aadhar+"','"+PAN+"','"+Religion+"','"+Category+"','"+Education+"','"+Income+"','"+Occupation+"','"+Exiting_Account+"','"+Senior_Citizen+"')";
 conn.s.executeUpdate(query1);
 setVisible(false);
     new SignupThree(random).setVisible(true);
 }
        }
      }catch(Exception ex){
              System.out.println(ex);
              }
      
    }
    public static void main(String[] args){
    new SignupTwo("");
}
}
