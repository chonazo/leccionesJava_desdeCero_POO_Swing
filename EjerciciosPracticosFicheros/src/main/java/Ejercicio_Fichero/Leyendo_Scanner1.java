/*- Enunciado:
1. Teniendo un fichero donde en cada linea hay un numero, leer el fichero usando Scanner, 
muestra el contenido por pantalla */
package Ejercicio_Fichero;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Leyendo_Scanner1 {

    public static void main(String[] args) {

        File f = new File("C:\\Users\\user\\Desktop\\ejemplo\\numeros.txt");

        try {
            Scanner sc = new Scanner(f);

            int num;

            while (sc.hasNext()) {
                num = sc.nextInt();
                System.out.println(num);
            }
            
            sc.close();
        } catch (FileNotFoundException ex) {

            ex.printStackTrace(System.out);
        }

    }

}
