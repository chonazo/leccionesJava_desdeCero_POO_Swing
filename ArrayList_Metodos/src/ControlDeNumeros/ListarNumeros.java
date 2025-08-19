package ControlDeNumeros;

import java.util.ArrayList;
import java.util.Scanner;

public class ListarNumeros {

    Scanner teclado = new Scanner(System.in);

    ArrayList<Double> listaNumeros;

    public void agregarValor() {
        double valor = 0;
        System.out.print("Ingrese un numero: ");
        valor = teclado.nextDouble();
        listaNumeros.add(valor);

    }

    public void buscarValor() {
        double valor = 0;
        int indice;

        System.out.print("Escriba el numero a buscar: ");
        valor = teclado.nextDouble();

        indice = listaNumeros.indexOf(valor);

        if (indice != -1) {
            System.out.println("El valor [ " + valor + " ] se encuentra en la posicion: " + indice);

        } else {
            System.out.println("Numero no encntrado");
        }

    }

    public void modificarValor() {
        double valor, nuevoValor;
        int indice;

        System.out.print("Ingrese Numero a modificar: ");
        valor = teclado.nextDouble();

        indice = listaNumeros.indexOf(valor);

        if (indice != -1) {

            System.out.print("Ingrese el nuevo numero: 1");
            nuevoValor = teclado.nextDouble();
            listaNumeros.set(indice, nuevoValor);

        } else {
            System.out.println("El valor [ " + valor + " ] no se encuenta");
        }

    }

    public void InsertarValor() {
        double valor;
        int indice;

        System.out.print("Escriba el numero que quiera insertar: ");
        valor = teclado.nextDouble();

        System.out.print("Posicion donde desea insertar el numero: ");
        indice = teclado.nextInt();

        listaNumeros.add(indice, valor);
    }

    public void mostrarLista() {
        //IsEmpty() Devuelve el valor 1 (true) si hay un campo vacío; de lo contrario, devuelve el valor 0 (false) si tiene valores.
        //IsEmpty() comprueva si el ArrayList esta vacio si lo esta devuelve un true (1) si no es vacion envia un false (0) 
        if (!listaNumeros.isEmpty()) { //si listaNumero tiene valores guardados si es diferente a (true = vacio) que ejecute el if  
            
            System.out.println("\n******Numeros existentes******");
            System.out.println("*********************************");
            
            for (int i = 0; i < listaNumeros.size(); i++) {
                System.out.print("[ " + listaNumeros.get(i) + " ]");
            }
            System.out.println("\n*********************************");
                    
        } else {
            System.out.println("No existe valores para mostrar");
        }

    }

    public void EliminarValor() {
        double valor;
        int indice;

        System.out.print("Ingrese numero a eliminar: ");
        valor = teclado.nextDouble();

        indice = listaNumeros.indexOf(valor);

        if (indice != -1) {
            listaNumeros.remove(indice);
            System.out.println("el valor [ " + valor + " ] ha sido eliminado");
        } else {
            System.out.println("el valor que sea eliminar no se encuentra");
        }

    }

}
