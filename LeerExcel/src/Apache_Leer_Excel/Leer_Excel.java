/*
 Leer con Apache POI el Excel adjuntado en la descripcion. Todo el contenido de la primera hoja.
 */
package Apache_Leer_Excel;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Leer_Excel {

    public static void main(String[] args)  {
        try{
        FileInputStream f = new FileInputStream("C:\\Users\\varios.SALEMMA\\Desktop\\Prueba\\datos.xlsx");
        
            XSSFWorkbook libro = new XSSFWorkbook(f);
            
        
        }catch(IOException ex){
            System.out.println(ex.getMessage());
        }
    }
    
}
