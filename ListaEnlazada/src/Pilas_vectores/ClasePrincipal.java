package Pilas_vectores;

import java.util.Scanner;

public class ClasePrincipal {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcion = 0;

        Pila pila = new Pila();

        do {
            System.out.println("Menu de Opciones");
            System.out.println("1. Agregar Elementos a la pila");
            System.out.println("2. Extraer un Elemento de la pila");
            System.out.println("3. Mostras elementos ");
            System.out.println("4. Salir");
            System.out.print("Elija una opcion: ");
            opcion = teclado.nextInt();

            switch (opcion) {

                case 1://agregar

                    pila.puch();

                    break;

                case 2://extraer

                    pila.pop();

                    break;

                case 3://mostrar

                    pila.mostrarPila();

                    break;

                case 4:

                    System.out.println("Gracias y Hasta Pronto!!");
                    opcion = 4;

                    break;

                default:

                    System.out.println("La opcion no existe vuelva a intentar");

                    break;

            }

        } while (opcion != 4);
    }

}
