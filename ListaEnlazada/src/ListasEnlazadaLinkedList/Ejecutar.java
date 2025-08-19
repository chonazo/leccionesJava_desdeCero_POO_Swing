package ListasEnlazadaLinkedList;

import java.util.LinkedList;
import java.util.Scanner;

public class Ejecutar {

    public static void main(String[] args) {

        LinkedList<String> lista = new LinkedList<>();
        Lista lista1 = new Lista();
        Scanner entrada = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("Menu de Opciones");
            System.out.println("1. Agregar Datos");
            System.out.println("2. Listar la lista");
            System.out.println("3. Buscar Datos");
            System.out.println("4. Eliminar Datos");
            System.out.println("5. Salir");
            System.out.print("Elige una opcion: ");
            opcion = entrada.nextInt();

            switch (opcion) {

                case 1:
                    lista1.agregarElementos(lista, entrada);
                    break;

                case 2:
                    lista1.mostrarLista(lista);
                    break;

                case 3:
                    lista1.buscarElementos(lista, entrada);
                    break;

                case 4:
                    lista1.EliminarElementos(lista, entrada);
                    break;

                case 5:
                    System.out.println("Hasta pronto");
                    opcion = 5;
                    break;

                default:
                    System.out.println("Esta opcion no existe vuelva a intentarlo");
                    break;

            }

        } while (opcion != 5);

    }

}
