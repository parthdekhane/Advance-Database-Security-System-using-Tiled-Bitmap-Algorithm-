/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dbEngine;

import java.util.ArrayList;

public class TamperFileIdentifier {

    public ArrayList getTamperFilelediInfo(ArrayList initial_data, ArrayList currentdata, ArrayList<String> column_names) {

        ArrayList tamperinfo = new ArrayList();
        for (int i = 0; i < initial_data.size(); i++) {
            ArrayList resultrow = new ArrayList();
            ArrayList orgrow = (ArrayList) initial_data.get(i);
            ArrayList currentrow = (ArrayList) currentdata.get(i);
            if (!orgrow.equals(currentrow)) {

                System.out.println("Modified row " + currentrow);

                String id = (String) currentrow.get(0);
                ArrayList fieldNames = new ArrayList();
               ArrayList fildvalues=new ArrayList();
                for (int j = 1; j < orgrow.size(); j++) {
                    String orgvalue = (String) orgrow.get(j);
                    String current_value = (String) currentrow.get(j);
                    if (!orgvalue.equals(current_value)) {
                        fieldNames.add(column_names.get(j));
                         fildvalues.add(orgvalue);

                    }

                }
                resultrow.add(id);
                
                resultrow.add(fieldNames);
                resultrow.add(fildvalues);
                tamperinfo.add(resultrow);

            }
        }
        return tamperinfo;
    }
}
