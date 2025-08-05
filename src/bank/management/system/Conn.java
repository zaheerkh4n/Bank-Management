package bank.management.system;
import java.sql.*;
public class Conn {
    private static final String url="jdbc:mysql:///bankmanagementsystem";
    private static final String username="root";
    private static final String password="@zaheer335366";
    Connection c;
    Statement s;
    public Conn(){ 
        try{
           
           c=DriverManager.getConnection(url,username,password);
           s=c.createStatement();
        }
        catch(Exception e){
        System.out.println(e);     
    }  
    }
     public static void main(String[] args){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch(ClassNotFoundException e){    
            System.out.print(e);
        }
}}
