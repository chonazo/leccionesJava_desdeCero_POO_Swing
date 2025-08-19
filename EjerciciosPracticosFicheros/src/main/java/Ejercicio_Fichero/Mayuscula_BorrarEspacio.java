/*
- Enunciado:
1- Eliminar espacios de un fichero y convertir a mayúscula todo.
 */
package Ejercicio_Fichero;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Mayuscula_BorrarEspacio {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        String ruta;

        System.out.print("Ingresar ruta del fichero: ");
        ruta = teclado.next();

        try (FileReader fr = new FileReader(ruta); FileWriter fw = new FileWriter("docNuevo.txt")) {

            int caracter;
            String resultado = "";

            while ((caracter = fr.read()) != -1) {

                if (caracter >= 97 && caracter <= 122) {
                    resultado += ((char) (caracter - 32));
                } else if (caracter != 32) {//32 en ASCII es el numero para espacio
                    resultado += (char) (caracter);
                }

            }
            fw.write(resultado);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
