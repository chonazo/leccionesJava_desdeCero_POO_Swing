package Ejercicio_Fichero;

import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DataInputStream_leerFicheros {

    public static void main(String[] args) {

        try {
            DataInputStream dis = new DataInputStream(new FileInputStream("C:\\Users\\varios.SALEMMA\\Desktop\\Prueba\\candidatos.dat"));
            System.out.println("DNI     \tNombre        \tEdad      \tExpec. Salar.");
            String DNI, nombre;
            int edad;
            double exp_sal;

            while (true) {
                DNI = dis.readUTF();
                System.out.print(DNI + "\t\t");

                nombre = dis.readUTF();
                System.out.print(nombre + "\t\t");

                edad = dis.readInt();
                System.out.print(edad + "\t\t");

                exp_sal = dis.readDouble();
                System.out.print(exp_sal + "\t\t");

                System.out.println("");
            }
        } catch (EOFException ex) {
            System.out.println("FIN");

        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }

        System.out.println("");
        System.out.println("");

        Scanner sc = new Scanner(System.in);

        System.out.print("Dame la expectativa salarial: ");
        double exp_sal_usur = sc.nextDouble();
        System.out.println("Las expectativas salariales menores a "+exp_sal_usur+" son ");

        try {

            DataInputStream dis = new DataInputStream(new FileInputStream("C:\\Users\\varios.SALEMMA\\Desktop\\Prueba\\candidatos.dat"));

            System.out.println("DNI     \tNombre        \tEdad      \tExpec. Salar.");

            String DNI, nombre;
            int edad;
            double exp_sal;

            while (true) {

                //Tomo los datos
                DNI = dis.readUTF();
                nombre = dis.readUTF();
                edad = dis.readInt();
                exp_sal = dis.readDouble();

                //Si se cumple la condicion, se muestra
                if (exp_sal_usur > exp_sal) {
                    System.out.print(DNI + "\t\t");
                    System.out.print(nombre + "\t\t");
                    System.out.print(edad + "\t\t");
                    System.out.print(exp_sal + "\t\t");
                    System.out.println("");
                }

            }

        } catch (EOFException ex) {
            System.out.println("Fin");
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }

    }

}
