/* Enunciado:
1. Contar el numero de vocales, consonantes y números que hay en un fichero 
pasado por teclado (su ruta)*/
package Leyendo;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Contar_Numeros_Letras {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        String ruta;

        //Para ingresar  la ruta del fichero.. 
        System.out.print("Ingresar ruta del fichero: ");
        ruta = teclado.next();

        int contadorVocales = 0;//contador vocales
        int contadorConsonantes = 0;//contador consonantes 
        int contadorNumeros = 0;//contador numeros

        try {
            // leer fichero 
            FileReader fr = new FileReader(ruta);

            int caracter;
            caracter = fr.read();

            //creamos un vector con valores de letras mayusculas en la tabla ASCII
            int vocales[] = {65, 69, 73, 79, 85};
            boolean esVocal;//variable para salber si es vocal o consonante

            //mientras caracter sea diferente a -1 el bucle continuara
            while ((caracter) != -1) {
                //si el rango de los numeros que en ASCII es de 48-57 (del 0 al 9)
                if (caracter >= 48 && caracter <= 57) {
                    contadorNumeros++;

                    //del (65 al 90) en la tabla ASCCI estan las letras en mayusculas de la A a la Z
                    //del (97 al 122) en la tabla ASCII estan las letras en minusculas de la a, a la z 
                } else if ((caracter >= 65 && caracter <= 90) || (caracter >= 97 && caracter <= 122)) {

                    esVocal = false;//definimos esta variable como consonante
                    for (int i = 0; i < vocales.length && !esVocal; i++) {
                        if ((caracter == vocales[i]) || (caracter == (vocales[i] + 32))) {

                            esVocal = true;
                        }
                    }

                    if (esVocal) {//Si es vocal (true) contar
                        contadorVocales++;
                    } else {//Si es consonante (false) contar
                        contadorConsonantes++;
                    }
                }
                caracter = fr.read();
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Hay " + contadorVocales + " vocales");
        System.out.println("Hay " + contadorConsonantes + " consonates");
        System.out.println("Hay " + contadorNumeros + " numeros");
    }

}
