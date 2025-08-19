package Pilas_vectores;

import java.util.Scanner;

public class Pila {

    Scanner teclado = new Scanner(System.in);
    int pilaNumerica[] = new int[5];
    int tope = -1;

    //Metodo para ingresar elementos a la pila
    public void puch() {
        if (tope >= pilaNumerica.length - 1) {
            System.out.println("\n**************** Atencion *********************");
            System.out.println("\nLa pila esta llena ya no se puede agregar datos");
            System.out.println("\n***********************************************");
        } else {
            tope += 1;
            System.out.print("Ingrese el dato: ");
            pilaNumerica[tope] = teclado.nextInt();
        }
    }

    //Metodo para retirar elementos de la pila
    public int pop() {
        if (tope == -1) {
            System.out.println("\n*******************************************");
            System.out.println("La pila esta vacia, no se puede eliminar nada");
            System.out.println("\n*******************************************");
        } else {
            System.out.println("\n****************************************");
            System.out.println("\nSe ha eliminado elemento de la pila");
            System.out.println("\n****************************************");
            pilaNumerica[tope] = 0;
        }

        return tope--;
    }

    //Mostrar pila 
    public void mostrarPila() {
        System.out.println("\n************ Datos disponibles ***********");
        System.out.println("");
        for (int tope = 4; tope >= 0; tope--) {

            System.out.println("Datos de la pila: [" + pilaNumerica[tope] + "]");
        }
        System.out.println("\n*************************************************");
    }

}
