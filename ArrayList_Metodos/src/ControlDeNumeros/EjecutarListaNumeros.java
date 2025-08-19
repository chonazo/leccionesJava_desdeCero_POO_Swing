package ControlDeNumeros;

import java.util.ArrayList;
import java.util.Scanner;

public class EjecutarListaNumeros {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        ListarNumeros miLista = new ListarNumeros();
        miLista.listaNumeros = new ArrayList<>(); //se instancia la clse ArrayList

        int opcion = 0;
        do {
            System.out.println("\n****** Menu de Opciones ******");
            System.out.println("1. Agregar Numeros ");
            System.out.println("2. Buscar Numeros");
            System.out.println("3. Modificar numeros");
            System.out.println("4. Eliminar Numeros");
            System.out.println("5. Insertar Numeros");
            System.out.println("6. Mostrar Numeros");
            System.out.println("7. Salir");
            System.out.print("Ingrese una opcion: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1: //agregar numeros

                    miLista.agregarValor();

                    break;

                case 2://buscar numero

                    miLista.buscarValor();

                    break;

                case 3://modificar valor

                    miLista.modificarValor();

                    break;

                case 4://eliminar numeros

                    miLista.EliminarValor();

                    break;
                case 5://insertar numero

                    miLista.InsertarValor();

                    break;

                case 6:// listar datos

                    miLista.mostrarLista();

                    break;

                case 7:

                    System.out.println("**********Hasta Pronto********");
                    opcion = 7;

                    break;

                default:

                    System.out.println("La opcion no existe vuelta a intentarlo....");

                    break;

            }

        } while (opcion != 7);
    }

}
