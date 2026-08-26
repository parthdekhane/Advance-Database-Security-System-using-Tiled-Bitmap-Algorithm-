package db_ops;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBDriver {
     public  Statement st = null;
     public Connection conn=null;

    public Statement getDBstatement() {
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
     conn = DriverManager.getConnection( "jdbc:mysql://localhost:3306/db_security_tbm", "root", "root");
            st = conn.createStatement();

        } catch (Exception ex) {
            System.out.println("Exception"+ex);
        }

        return st;
    }
    public Statement getCulpritDBstatement(String username,String password)
     {
       
        try
        {
         
         Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
        conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/db_security_tbm",username,password);
         st=conn.createStatement();
        }
       catch(Exception ex)
       {
           System.out.println("Exception aat class DBDriver in method  getDBStatement() is"+ex);
       }
        return st;
    }
}