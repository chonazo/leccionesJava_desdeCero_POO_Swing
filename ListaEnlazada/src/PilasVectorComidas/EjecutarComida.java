package PilasVectorComidas;

import java.util.Scanner;

public class EjecutarComida {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int opcion, tam;

        System.out.print("Elija el tamaño de la pila: ");
        tam = teclado.nextInt();
        String dato;
        Pila pila = new Pila(tam);

        do {
            System.out.println("Menu de Opciones");
            System.out.println("1. Agregar una comida a la pila");
            System.out.println("2. Eliminar una comida de la pila");
            System.out.println("3. Mostras elementos de la pila");
            System.out.println("4. Buscar una comida de la pila");
            System.out.println("5. Salir");
            System.out.print("Elija una opcion: ");
            opcion = teclado.nextInt();

            switch (opcion) {

                case 1://agregar
                    System.out.print("Escriba nombre de la comida para agregar a la Pila: ");
                    dato = teclado.next();
                    pila.agregarComidas(dato);

                    break;

                case 2://eliminar comida

                    pila.eliminarComidas();

                    break;

                case 3://mostrar
                    pila.mostrarComidas();

                    break;

                case 4://buscar
                    System.out.print("Escriba la comida que esta buscando: ");
                    dato = teclado.next();

                    pila.buscarComida(dato);

                    break;

                case 5:

                    System.out.println("Gracias y Hasta Pronto!!");
                    opcion = 5;

                    break;

                default:

                    System.out.println("La opcion no existe vuelva a intentar");

                    break;

            }

        } while (opcion != 5);

    }

}
