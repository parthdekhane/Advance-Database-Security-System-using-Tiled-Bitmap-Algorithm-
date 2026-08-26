
package client_operations;

import db_ops.DBDriver;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;


public class ClientDBOpertions {
    //username, client_name, client_type, client_type_name, email_id, mobile_num, password
   public  boolean isClientRegistered( String username , String client_name, String client_type, String client_type_name,String email_id,String mobile_num,String password)
   {
   boolean flag=false;
   try
   {
   
  Statement st=new DBDriver().getDBstatement();
   
    String query="Insert into client_info values('"+username+"','"+client_name+"','"+client_type+"','"+client_type_name+"','"+email_id+"','"+mobile_num+"','"+password+"')";
       System.out.println("QUERY"+query);
       
           int nor= st.executeUpdate(query);
            
            if(nor>0)
                flag=true;
   }
   
   catch(Exception ex)   
   {
    
    System.out.println("Exception at class clientDBOprations at method is clientRegistered"+ex);
   
   }
   return flag;
   }
    
   public boolean isClientExisted(String un,String pwd)
   {
   boolean flag=false;
   try
   {
   Statement st=new DBDriver().getDBstatement();
   String query="select * from client_info where username='"+un+"'and password='"+pwd+"'";
   ResultSet rs=st.executeQuery(query);
   if(rs.next())
   flag=true;
   }
   catch(Exception ex)
   {
   
       System.out.println("Exception at class clientDBopration at method "+ex);
   }
   
   return flag;
   
   
   }
   public ArrayList<String> getClientData(String Client_username)
   {
   
   ArrayList<String> Client_data=new ArrayList<String>();
   try
   {
//username, client_name, client_type, client_type_name, email_id, mobile_num, password
    Statement st=new DBDriver().getDBstatement();
   String query="select * from client_info where username ='"+Client_username+"'";
   ResultSet rs= st.executeQuery(query);
   
   while(rs.next())
   {
   
   String client_name=rs.getString("client_name");
   String client_type=rs.getString("client_type");
   String client_type_name=rs.getString("client_type_name");
   String email_id=rs.getString("email_id");
   String mobile_num=rs.getString("mobile_num");
   String password=rs.getString("password");
   
   Client_data.add(client_name);
   Client_data.add(client_type);
   Client_data.add(client_type_name);
   Client_data.add(email_id);
   Client_data.add(mobile_num);
   Client_data.add(password);
   
   }
   
   }
   catch(Exception ex)
     {
         System.out.println("Exception at class clientDBopration at method getClientData"+ex);   
           
      }
     return Client_data;
   
   }
public boolean isClientUpdated(String un , String cname, String ctype, String ctname,String mail,String mobile,String pass)
       {
       boolean flag=false;
       try
       {
   //username, client_name, client_type, client_type_name, email_id, mobile_num, password
        Statement st=new DBDriver().getDBstatement();
      
        String query = "update client_info set client_name='"+cname+"',client_type='"+ctype+"',client_type_name='"+ctname+"',email_id='"+mail+"',mobile_num='"+mobile+"',password='"+pass+"'  where username='"+un+"'";
      
         int nor= st.executeUpdate(query);
            
         if(nor>0)
                flag=true;
        
       }
       
       catch(Exception ex)
     {
         System.out.println("Exception at class clientDBopration at method isClientUpdated"+ex);   
           
      }
       return flag;
       }        
   
}


