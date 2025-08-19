package ListasEnlazadaLinkedList;

import java.util.LinkedList;
import java.util.Scanner;

public class Lista {

    public void agregarElementos(LinkedList<String> lista, Scanner entrada) {

        System.out.print("Digite el elemento a ingresar: ");
        lista.push(entrada.next());

    }

    public void mostrarLista(LinkedList<String> lista) {
        System.out.print(lista);
    }

    public void buscarElementos(LinkedList<String> lista, Scanner entrada) {

        System.out.print("Introdusta el nombre a buscar: ");
        String nombre = entrada.next();

        if (lista.contains(nombre)) {
            System.out.println("El nombre: " + nombre
                    + " esta en la lista y se encuentra en la posicion: " + lista.indexOf(nombre));
        } else {
            System.out.println("El elemento no se encuentra");
        }

    }

    public void EliminarElementos(LinkedList<String> lista, Scanner entrada) {

        System.out.print("Introdusta el nombre a buscar: ");
        String nombre = entrada.next();

        if (lista.contains(nombre)) {
            lista.remove(nombre);
            System.out.println("El dato: " + nombre + " ha sido eliminado");
        } else {
            System.out.println("No se ha podido eliminar pues no existe el dato");
        }

    }

}
