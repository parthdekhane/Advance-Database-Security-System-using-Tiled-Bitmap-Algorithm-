package client_operations;

import db_ops.DBDriver;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.ArrayList;
import jxl.Cell;
import jxl.Sheet;
import jxl.Workbook;


public class XL_Operations {
    public ArrayList<String> getColumnNames(String filepath){
        
        ArrayList<String> column_names=new ArrayList<String> (); 
        
        try{
            
            File file=new File(filepath);  
            Workbook wobj=Workbook.getWorkbook(file); 
            Sheet sheet=wobj.getSheet(0); 
            
            int rows=sheet.getRows(); 
            int columns=sheet.getColumns();

            
            for (int i = 0; i < columns; i++) {
                
                Cell cl=sheet.getCell(i,0);
                
                String content=cl.getContents().trim(); 
                
                column_names.add(content); 
            }
            
            wobj.close();
            
        }
        catch(Exception e){
            System.out.println("Exception at class XLOperations in method getColumnNames(): "+e);
        }
        return column_names; 
    }
    
    public boolean isTableCreated(String tablename, ArrayList<String> column_names){
        
        boolean flag=false; 
        
        try{
            
            String query_part1="create table IF NOT EXISTS "+tablename+"(";
            System.out.println("query_part1 : "+ query_part1);
            String query_part2=""; 
            for (int i = 0; i < column_names.size(); i++) {
                
                String column_name=column_names.get(i); 
                
                //System.out.println("Column_name "+column_name);
                
                query_part2=query_part2+column_name+" VARCHAR(500),"; 

            }
            System.out.println("query_part2 : "+ query_part2);
            
            //PRIMARY KEY (Sr_ID).
            
            String query_part3="PRIMARY KEY ("+column_names.get(0)+"))";
            System.out.println("query_part3 : "+query_part3); 
            String finalquery=query_part1+query_part2+query_part3;
            System.out.println("finalquery : "+finalquery);
            
            Statement st=new DBDriver().getDBstatement(); 
            st.executeUpdate(finalquery); 
            flag=true; 
            
         }
        catch(Exception e){
            System.out.println("Exception at class XLOperations in method isTableCreated(): "+e);
        }
        return flag; 
    }
    
    public boolean isClientDataStored(String filepath,ArrayList<String> column_names,String tablename){
        boolean flag=false; 
        
        try{
            //INSERT INTO student_info(rn_no, name, percentage)VALUES(?,?,?); 
            
            String samplequery="INSERT INTO student_info(rn_no, name, percentage)VALUES(?,?,?)";
            String query1="INSERT INTO "+tablename+"("; 
            String query2="";
            String query3=")VALUES("; 
            
            for (int i = 0; i <column_names.size(); i++) {
                String single_Column_name=column_names.get(i); 
                query2=query2+single_Column_name+", "; 
                query3=query3+"?, "; 
            }
            
            query2=query2.substring(0,query2.length()-2);
            query3=query3.substring(0,query3.length()-2)+")";
            
            String finalquery=query1+query2+query3; 
            
            System.out.println("Sample Query: "+samplequery);
            System.out.println("query1 : "+query1); 
            System.out.println("query2 : "+query2); 
            System.out.println("Final Query : "+finalquery); 
            
            
            DBDriver dbd=new DBDriver(); 
            dbd.getDBstatement(); 
            Connection conn=dbd.conn; 
            PreparedStatement ps=conn.prepareStatement(finalquery);
            
            File file=new File(filepath); 
            Workbook wobj=Workbook.getWorkbook(file);
            Sheet sheet=wobj.getSheet(0); 
            int rows=sheet.getRows(); 
            int columns=sheet.getColumns(); 
            
            for (int i = 1; i <rows; i++) {
                for (int j = 0; j <columns; j++) {
                    Cell cl=sheet.getCell(j,i); 
                    String content=cl.getContents(); 
                    ps.setString(j+1,content); 
                }
                ps.addBatch();
            }
            
            ps.executeBatch(); 
            wobj.close(); 
            conn.close();
            
            flag=true; 
            return flag; 
        } 
        catch(Exception e){
            System.out.println("Exception at class XLOperations in method isClientDataStored(): "+e);
        }
        return flag; 
    }
    
    public boolean isClientDataInfoStored(String clientname, String table_name, String date_time){
        
        boolean flag=false;
        
        try{ 
            Statement st=new DBDriver().getDBstatement(); 
            
            String query = "Insert into client_data_info values('"+clientname+"','"+table_name+"','"+date_time+"')";            
            System.out.println("QUERY: "+query);
            
            int nor=st.executeUpdate(query); 
            
            if(nor>0)
                flag=true;
        }
        catch(Exception e){
            System.out.println("Exception at class XLOperations in method isClientDataInfoStored() "+e);
            
        }
        
        return flag; 
    }
}