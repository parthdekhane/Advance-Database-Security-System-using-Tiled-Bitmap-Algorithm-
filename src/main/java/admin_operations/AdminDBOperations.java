
package admin_operations;

import db_ops.DBDriver;
import java.sql.ResultSet;
import java.sql.Statement;


public class AdminDBOperations {
    
    public boolean isAdminExisted(String un,String pwd)
    {
    boolean flag=false;
    try
    {
        //username, password
   Statement st=new DBDriver().getDBstatement();
   String query="select * from admin_info where username='"+un+"'and password='"+pwd+"'";
   ResultSet rs=st.executeQuery(query);
   if(rs.next())
   flag=true;
    
    
    }
    catch(Exception ex)      
     {
         System.out.println("Exception at class AdminDBOperation in method isAdminExisted"+ex);      
            
      }
    return flag;
    
    }
    public String getAdminPassword()
    {
        String password=null;
        try
        {
            Statement st=new DBDriver().getDBstatement();
            String query="Select * From admin_info where username='admin'";
            ResultSet rs=st.executeQuery(query);
            if(rs.next())
            {
                password=rs.getString("password");
            }

 
        }
        catch(Exception ex)
        {
            System.out.println("Exception at AdminDBOperations class and in method getAdminPassword() "+ex);
        }
        
        return password;
    }
    
    public boolean isAdminUpdated(String pwd)
    {
        boolean flag=false;
        try
        {
           Statement st=new DBDriver().getDBstatement();
            String query="Update admin_info set Password='"+pwd+"' where username='admin'";
            int nor=st.executeUpdate(query);
            if(nor>0)
                flag=true;
        }
        catch(Exception ex)
        {
            System.out.println("Exception at AdminDBOperations class and in method isAdminUpdated "+ex); 
        }
        
        return flag;
    }
}
