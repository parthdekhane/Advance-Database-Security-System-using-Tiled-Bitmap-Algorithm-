// Project No 1: Advanced Database Security System Using the Tiled Bitmap Algorithm.

package db_security_tbm;


import client_operations.ClientLoginFrame;
import java.awt.Dimension;
import java.awt.Toolkit;



public class Db_security_tbm {

    public static void main(String[] args) {
        
        ClientLoginFrame clf=new ClientLoginFrame();
        clf.setVisible(true);
        Dimension dim=Toolkit.getDefaultToolkit().getScreenSize();
        clf.setSize(dim);
        
//  String filepath="C:\\Users\\parth\\OneDrive\\Desktop\\data\\computer_hardware_info.xls";
// ArrayList<String> column_names = new XL_Operations().getColumnNames(filepath);
//        System.out.println("column_names"+column_names);
   }
}
