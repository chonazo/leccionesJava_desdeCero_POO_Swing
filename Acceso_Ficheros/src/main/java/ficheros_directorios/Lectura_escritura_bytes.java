package ficheros_directorios;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Lectura_escritura_bytes {

     public void leerImagen() {
        int datos_entrada[] = new int [6074];
     int contador = 0;
    
        try {

            FileInputStream archivo_lectura = new FileInputStream("C:\\Users\\varios.SALEMMA\\Desktop\\Prueba\\imagen.jpg");

            boolean final_ar = false;

            while (!final_ar) {//se entiende que al poner fianal_ar es true por defecto al poner le ! cambia a false

                /*El metodo read() lee bytes a bytes lo que le señalamos en este caso 
                va guardar en int bytes_entrada todos los bytes al final dara -1*/
                int bytes_entrada = archivo_lectura.read();
                
                if (bytes_entrada != -1) 
                  datos_entrada[contador] = bytes_entrada;
                else
                    final_ar = true;
                    
                    System.out.println(datos_entrada[contador]);
                contador++;
            }
            archivo_lectura.close();

        } catch (IOException ex) {
            ex.printStackTrace(System.out);
        }
        
        System.out.println(contador);

     }
    
 
    public static void main(String[] args) {
        Lectura_escritura_bytes leerBytes = new Lectura_escritura_bytes();
        leerBytes.leerImagen();
        

    }

}
