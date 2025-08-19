/*- Enunciado:
1. Escribir en un fichero "Hola mundo".
2. Leer el anterior fichero, mostrando su contenido por pantalla.
 */
package Ejercicio_Fichero;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Imprimir_Fichero {

    public static void main(String[] args) {
        try {
            FileWriter documentoCreado = new FileWriter("Hola mundo.txt", true);
            
            documentoCreado.write("\nHello World");

        } catch (IOException ex) {

            ex.printStackTrace();

        }
        String contenido = "";
        int leer;
        try {
            FileReader leerDocumento = new FileReader("Hola mundo.txt");
            leer = leerDocumento.read();

            while ((leer = leerDocumento.read()) != -1) {
                contenido += (char) leer;
            }

            System.out.println("El contenido del fichero es: " + contenido);
        } catch (IOException ex) {
            ex.printStackTrace();
        }

    }

}
