package RecorrerUnArray;

import java.util.Scanner;

public class EjecutarArray {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int arreglo[];
        int tamaño;
        Array array = new Array();
        System.out.print("Digite el tamano del arreglo: ");
        tamaño = teclado.nextInt();

        arreglo = new int[tamaño];

        for (int i = 0; i < arreglo.length; i++) {
            System.out.print("Digite un numero: ");
            arreglo[i] = teclado.nextInt();
        }
        System.out.println("*****************************");
        System.out.println("\nArreglo Recursivo");
        array.RecorrerArrayRecursivamente(arreglo, 0);

    }

}
