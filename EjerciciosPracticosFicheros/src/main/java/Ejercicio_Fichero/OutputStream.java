/* Enunciado:

1. Nos piden guardar una serie de datos sobre los candidatos a un puesto de trabajo en un 
fichero binario. Debemos guardar lo siguiente: DNI, nombre, edad y expectativa salarial en ese 
orden. Usa DataOutputStream  */

package Ejercicio_Fichero;

import java.io.DataOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class OutputStream {

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        do {
            try {
                DataOutputStream dos = new DataOutputStream(new FileOutputStream("C:\\Users\\varios.SALEMMA\\Desktop\\Prueba\\candidatos.dat",true));

                System.out.print("Escribe un DNI: ");
                String DNI = sc.next();

                System.out.print("Escribe un nombre: ");
                String nombre = sc.next();

                System.out.print("Escribe una edad: ");
                int edad = sc.nextInt();

                System.out.print("Escribe expectativa salarial: ");
                double expectativa_salarial = sc.nextDouble();

                dos.writeUTF(DNI);

                dos.writeUTF(nombre);

                dos.writeInt(edad);

                dos.writeDouble(expectativa_salarial);

                System.out.println("*** Candidato añadido ***");

                System.out.print("¿Quieres añadir mas candidatos? : ");
                char respuesta = sc.next().toUpperCase().charAt(0);

                //Si escribimos no o n, saldremos
                if (respuesta == 'N') {
                    salir = true;
                }
                
                dos.close();
            } catch(InputMismatchException | IOException ex){
                System.out.println(ex.getMessage());
            }
        } while (!salir);

    }

}
