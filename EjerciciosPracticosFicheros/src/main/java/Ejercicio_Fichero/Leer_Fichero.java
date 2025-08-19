package Ejercicio_Fichero;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Leer_Fichero {

    public void leer() {
        try {

            FileReader entrada = new FileReader("C:\\Users\\user\\Desktop\\ejemplo.txt");
            int c =  0;

            while (c != -1) {

                c = entrada.read();

                char letra = (char) c;

                System.out.print(letra );
            }
            entrada.close();

        } catch (IOException e) {
            System.out.println("Error .... Archivo no encontrado!!");
        }

    }
    
    public void escribir(){
        String frase = "Esto es una prueba de escritura";
        
        try {
            
            FileWriter escritura = new FileWriter("C:\\Users\\user\\Desktop\\ejemplo.txt");
            
            for(int i=0; i<frase.length(); i++){
                
                escritura.write(frase.charAt(i));
            }
            
            escritura.close();
                
        } catch (IOException e) {
            e.printStackTrace();
        }
        
    }
    
    public void buffer(){
        try {
           
            FileReader entrada = new FileReader("C:\\Users\\user\\Desktop\\ejemplo.txt");
            BufferedReader mibuffer = new BufferedReader(entrada);
            String linea ="";
            
            while(linea != null){
               
                linea = mibuffer.readLine();
               
                if(linea != null)
                System.out.println(linea);
            }
        
        } catch (IOException e) {
           
            e.printStackTrace();
        
        }
        
    }
}
