package dbEngine;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;


public class CulpritFinder {
    public ArrayList<String> getDBMCredentials(){
        
        ArrayList<String> credentials=new ArrayList<String>();
        
        try{ 
            String logfilepath="C:\\Users\\parth\\AppData\\Roaming\\MySQL\\Workbench\\log\\wb.log";
            
            FileReader fr=new FileReader(logfilepath); 
            BufferedReader br=new BufferedReader(fr);
            
            String line=null; 
            
            while((line=br.readLine())!=null)
            {
               if(line.contains("Opened connection")){
                    
                   // System.out.println("Line: "+line);
                   
                    if(line.contains("_")){
                        String t1[]=line.split("Opened connection '");
                        String t2[]=t1[1].split("_");
                        String name=t2[0];
                        System.out.println("Name: "+name);
                        credentials.add(name);
                        String firstcharacter=name.substring(0,1);
                        String password=firstcharacter.toUpperCase()+name.substring(1,name.length())+"@123";
                         credentials.add(password);
                    }
                    else{
                         credentials.add("root");
                         credentials.add("root");
                         
                    }
                }
            }
        }
        catch(Exception e){
            System.out.println("Exception at class CulpritFinder and in method getDBMCredentials(): "+e);
        }
        return credentials;  
    }
    
    }