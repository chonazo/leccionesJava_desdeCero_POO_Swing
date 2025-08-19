/*- Enunciado:
2. Pide un numero por teclado y lee el fichero usando Scanner, pero muestra solo los que sean 
mayores que el número introducido.
3. Lo mismo que el anterior pero guarda el resultado en otro fichero*/
package Ejercicio_Fichero;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Leyendo_Scanner2 {

    public static void main(String[] args) {

        File f = new File("C:\\Users\\user\\Desktop\\ejemplo\\numeros.txt");
        File f_salida = new File("C:\\Users\\user\\Desktop\\ejemplo\\nuevoNumeros.txt");

        try {
            Scanner sc = new Scanner(f);
            Scanner sc_usuario = new Scanner(System.in);
            PrintWriter pw = new PrintWriter(f_salida);

            int num;
            int num_usuario;

            System.out.print("Ingrese un numero: ");
            num_usuario = sc_usuario.nextInt();

            System.out.println("Los numeros mayores a " + num_usuario + " son..");
            while (sc.hasNext()) {
                num = sc.nextInt();
                if (num > num_usuario) {
                    // System.out.println(num);
                    pw.println(num);
                    System.out.println("Los numeros en el nuevo fichero son " + num);
                }

            }

            sc.close();
            pw.close();
        } catch (FileNotFoundException ex) {
            System.out.println(ex.getMessage());
        }

    }

}
