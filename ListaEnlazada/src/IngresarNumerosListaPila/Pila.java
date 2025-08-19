/*En esta clase vamos a generar los codigo necesarios para asignarle el 
comportamiento que va tener una lista tipo pila a nuestro programa*/
package IngresarNumerosListaPila;

import ListaTipoPila.*;
import javax.swing.JOptionPane;

public class Pila {

    //esta variable nos va ayudar a conocer el ultimo valor ingresado a la pila
    private Nodo ultimoValorIngresado;
    int tamano;
    String lista = "";

    public Pila() {
        ultimoValorIngresado = null;
        tamano = 0;

    }

    //Metodo para saber si la pila esta vacia
    public boolean PilaVacia() {
        /*El ultimo dato que ingresamos en la lista siempre sera el primero por 
        lo tanto podemos usar la variable ultimoValorIngresado para saber si el
        nodo esta vacio*/
        return ultimoValorIngresado == null; 
        /*si en la variable ultimoValorIngresado no hay nigun dato o esta sin valor
        se entiende que no se ingreso nungun valor a la pila entonces esta vacia*/
    }

    //Metodo para insertar un nodo en la pila
    public void insertarNodo(int nodo) {
        Nodo nuevo_nodo = new Nodo(nodo);
        /*recuerda que cada nodo tiene dos campos uno con informacionotro con un apuntador
    que nos indica cual es el sgte nodo, acuerdate que eso ya lo creamos anteriormente*/
        nuevo_nodo.siguiente = ultimoValorIngresado;

    //El ultimo datos ingresado por el usuario se va guardar en la variable nuevo_nodo
        ultimoValorIngresado = nuevo_nodo;

        //incrementamos el valor de la lista 
        tamano++;

    }

    //Metodo para eliminar un nodo de la lista
    public int eliminarNodo() {
        int auxiliar = ultimoValorIngresado.informacion;
        ultimoValorIngresado = ultimoValorIngresado.siguiente;
        tamano--;
        return auxiliar;
    }

    //Metodo para saber el ultimo valor ingresado
    public int mostrarUltimoValorIngresado() {
        return ultimoValorIngresado.informacion;
    }

    //Metodso para saber el tamaño de la pila
    public int tamañoPila() {
        return tamano;
    }

    //Metodo para vaciar nuestra pila
    public void vaciarPila() {
        //mientras que la pila no este vacia o sea false
        while (!PilaVacia()) {
            eliminarNodo();//Eliminamos uno a uno 
        }
    }

    //Metodo para listar la pila
    public void mostrarValores() {
        Nodo recorrido = ultimoValorIngresado;
        //mientras que el recorrido sea diferente a null
        while (recorrido != null) {
            lista += recorrido.informacion + "\n";
            recorrido = recorrido.siguiente;
        }
        JOptionPane.showMessageDialog(null, lista );
        lista = "";
    }
}
