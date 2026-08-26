package client_operations;

import db_ops.DBDriver;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;
import java.util.ArrayList;

public class ClientViewDownloadDBOP {

    public ArrayList<String> getClientData(String clientname) {

        ArrayList<String> client_data = new ArrayList<String>();
        try {
            Statement st = new DBDriver().getDBstatement();
            String query = "select * from client_data_info where client_name='" + clientname + "'";
            ResultSet rs = st.executeQuery(query);
            while (rs.next()) {
                String filename = rs.getString("table_name");
                client_data.add(filename);

            }

        } 
        catch (Exception ex) 
        {
            System.out.println("Exception at class ClientViewDownloadDBOP at method getClientData" + ex);

        }
        return client_data;
    }
    public String[] getTableColumnName(String tablename){
        
        String column_names[]=null; 
        
        try{
            Statement st = new DBDriver().getDBstatement();
            String query = "Select *from "+tablename;
            ResultSet rs = st.executeQuery(query);
            ResultSetMetaData rsmd=rs.getMetaData();
            int no_columns=rsmd.getColumnCount();
            column_names=new String[no_columns];
            System.out.println("no_column : "+no_columns);
            
            for (int i = 0; i < no_columns; i++) {
                column_names[i]=rsmd.getColumnName(i+1);
               
            }
                    
          
            
            
        }
         catch(Exception e){
            System.out.println("Exception at class ClientViewDownloadDBOP in method getTableColumnNames(): "+e);
        }
        
   return column_names;     
}
    public String[][] getTableData(String tablename,int columncount )
    {
        String[][]datamatrix=null;
        try
        {
            Statement st1=new DBDriver().getDBstatement();
            
            Statement st2=new DBDriver().getDBstatement();
            String query="Select *from "+tablename;
            ResultSet RS1= st1.executeQuery(query);
            
            ResultSet RS2= st2.executeQuery(query);
            int rowcount=0;
            while(RS1.next())
                rowcount++;
            datamatrix=new String[rowcount][columncount];
            int i=0;
            while(RS2.next())
            {
                for(int j = 0; j <columncount;j++)
                {
                    datamatrix[i][j]=RS2.getString(j+1);
                }
                i++;
            }
            
 
        }
        catch(Exception ex)
        {
            System.out.println("Exception at class ClientViewDownloadDBOP and in method getTableData : "+ex);
        }
        return datamatrix;
}
}