package Ejercicio_Fichero;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BufferedReader_BufferedWriter {

    public static void main(String[] args) throws IOException {
        String texto1 = "Hola mundo, que haces ina?";
        String texto2 = "Ape che rova ne ina";
        try {
            BufferedWriter file = new BufferedWriter(new FileWriter("C:\\Users\\user\\Desktop\\ejemplo\\ejemplo.txt"));
            file.write(texto1);
            file.newLine();
            file.write(texto2);

            file.close();
        } catch (IOException ex) {
            ex.printStackTrace(System.out);

        }

        try {

            BufferedReader file_leer = new BufferedReader(new FileReader("C:\\Users\\user\\Desktop\\ejemplo\\ejemplo.txt"));

            String linea="";

            while (linea  != null) {  

            /*while((linea=file_leer.readLine()) != null )  
            System.out.println(linea);*/
                
                linea = file_leer.readLine();
                
                if(linea != null)
                System.out.println(linea);
                
            }
            
            file_leer.close();

        } catch (IOException ex) {

            ex.printStackTrace(System.out);
        }

    }

}
