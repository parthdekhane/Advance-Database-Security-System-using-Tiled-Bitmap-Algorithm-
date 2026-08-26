package dbEngine;

import db_ops.DBDriver;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;
import java.util.ArrayList;

public class DBEngineSupporter {

    public ArrayList getClientInfo() {

        ArrayList client_data = new ArrayList();
        try {
            Statement st = new DBDriver().getDBstatement();

            String query = "select * from client_data_info";
            ResultSet rs = st.executeQuery(query);
            while (rs.next()) {
                ArrayList row = new ArrayList();
                row.add(rs.getString(1));
                row.add(rs.getString(2));
                client_data.add(row);
            }

        } catch (Exception ex) {
            System.out.println("Exception at class DBEngineSupporter in method getClientInfo" + ex);

        }
        return client_data;

    }

    public ArrayList<String> getTableColumnNames(String tablename) {
        ArrayList<String> column_names = new ArrayList<>();
        try {
            Statement st = new DBDriver().getDBstatement();
            String query = "SELECT * FROM " + tablename;
            ResultSet rs = st.executeQuery(query);
            ResultSetMetaData rsmd = rs.getMetaData();
            int no_columns = rsmd.getColumnCount();

            for (int i = 0; i < no_columns; i++) {
                String cn = rsmd.getColumnName(i + 1);
                column_names.add(cn);
            }
        } catch (Exception e) {
            System.out.println("Exception at class DBEngineSupporter in method getTableColumnNames():" + e);
        }
        return column_names;
    }
    
    public ArrayList getCompleteTableDataforRoot(String tablename, int columncount) {
        ArrayList complete_data = new ArrayList();
        try {
            
            Statement st = new DBDriver().getDBstatement();
            String query = "Select *from "+tablename;
            ResultSet rs = st.executeQuery(query);
            
            while (rs.next()) {
                
                ArrayList rowdata = new ArrayList();
                
                for (int i = 1; i <= columncount; i++) {
                    
                    String field_data = rs.getString(i);
                    rowdata.add(field_data);
                }
                
                complete_data.add(rowdata);
            }
            
        } 
        catch (Exception e) {
            System.out.println("Exception at class DBEngineSupporter in method getCompleteTableDataforRoot():" + e);
        }
        return complete_data;
    }

    
    

    public ArrayList getCompleteTableDataforCulprit(String tablename, int columncount,String username,String password) {
        ArrayList complete_data = new ArrayList();
        try {
            Statement st = new DBDriver().getCulpritDBstatement(username, password);
            String query = "Select *from " + tablename;
            ResultSet rs = st.executeQuery(query);
            while (rs.next()) {
                ArrayList rowdata = new ArrayList();
                for (int i = 1; i <= columncount; i++) {
                    String field_data = rs.getString(i);
                    rowdata.add(field_data);
                }
                complete_data.add(rowdata);
            }
        } catch (Exception e) {
            System.out.println("Exception at class DBEngineSupporter in method getCompleteTableDataforCulprit():" + e);
        }
        return complete_data;
        
    }

    public String getClientEmailID(String clientname) {
        String email_id = null;
        try {
            Statement st = new DBDriver().getDBstatement();
            String query = "Select *from client_info where username='" + clientname + "'";
            ResultSet rs = st.executeQuery(query);
            if (rs.next()) {
                email_id = rs.getString("email_id");
            }
            System.out.println(email_id);
        } catch (Exception e) {
            System.out.println("Exception at class DBEngineSupporter in method getClientEmailID():" + e);
        }
        return email_id;
    }

}
