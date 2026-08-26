package dbEngine;

import admin_operations.DBTamperDetectionFrame;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class TamperDetectionThread extends Thread {

    public String clientname = null;
    public String tablename = null;
    public boolean flag;

    public void run() {
        DBEngineSupporter dbe = new DBEngineSupporter();
        ArrayList<String> column_names = dbe.getTableColumnNames(tablename);
        System.out.println("tablename: " + tablename);
        System.out.println("column_names : " + column_names);
        
        ArrayList initial_data = dbe.getCompleteTableDataforRoot(tablename, column_names.size());
        
        String client_email_id = dbe.getClientEmailID(clientname);
        while (flag) {
            try {

                Date dt = new Date();
                SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-YYYY hh:mm:ss");
                String current_time = sdf.format(dt);

                ArrayList credentials = new CulpritFinder().getDBMCredentials();
                String username = (String) credentials.get(0);
                 String password = (String) credentials.get(1);
                 
                if (!username.equals("root")) {
                    ArrayList current_data = new DBEngineSupporter().getCompleteTableDataforCulprit(tablename, column_names.size(),username,password);

                    if (!current_data.equals(initial_data)) {

                        ArrayList tamper_info = new TamperFileIdentifier().getTamperFilelediInfo(initial_data, current_data, column_names);
                        for (int i = 0; i < tamper_info.size(); i++) {
                            ArrayList tamper_row = (ArrayList) tamper_info.get(i);
                            String id = (String) tamper_row.get(0);
                            ArrayList field_names = (ArrayList) tamper_row.get(1);
                            ArrayList field_values = (ArrayList) tamper_row.get(2);
                            String pkey_field = column_names.get(0);

                            if (new DBRestorer().isDBRestored(pkey_field, id, field_names, field_values, tablename,username,password))
                            {

                                String message1 = " Alert !!!! TAMPER HAS BEEN DETECTED AT TABLE " + tablename + " of CLIENT " + clientname + " AT " + current_time + " . BY the DB Manager  "+username+" ";
                                String message2 = " on Primary key " + column_names.get(0) + " : " + id + " at following fields" + field_names + " AND DATABASE IS SUCCESSFULLY RESTORED ";
                                String finalmessage = message1 + message2;

                                String temp = DBTamperDetectionFrame.jTextArea1.getText();
                                temp = temp + "\n" + finalmessage + "\n\n" + "-------------------------------------------------------------------------";
                                DBTamperDetectionFrame.jTextArea1.setText(temp);
                                
                                
                                String emailmessage1="Dear "+clientname+"\n";
                                String emailmessage2=finalmessage;
                                String emailmessage3="Thanks and Regards \n AUTHOATIC DATA TAMPERING SYSTEM ";
                                String finalemailemailmessage=emailmessage1+"\n"+emailmessage2+"\n\n"+emailmessage3;
                                new SendEmail().isEmailSent(finalemailemailmessage, client_email_id);
                                
                                System.out.println("SENT EMAIL BODY IS"); 
                                System.out.println(finalemailemailmessage);    
                              
                            }
                        }
                         System.out.println("Visited to table " + tablename + " of client " + clientname + " at :" + current_time + ", DATA IS TAMPERED");

                    } else {
                         System.out.println("Visited to table " + tablename + " of client " + clientname + " at :" + current_time + " DATA IS SAFE!");

                    }
                }
                Thread.sleep(5000);

            } catch (Exception e) {
                System.out.println("Exception at class TemperDetectionThread in method run():" + e);
            }

        }
    }

}
