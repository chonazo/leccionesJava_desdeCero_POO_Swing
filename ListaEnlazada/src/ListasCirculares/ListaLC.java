package ListasCirculares;

import javax.swing.JOptionPane;

public class ListaLC {

    NodoLC ultimo;

    public ListaLC() {

        ultimo = null;

    }

    //para saber si esta vacia
    public boolean estaVacia() {
        return ultimo == null;
    }

    //para insertar
    public ListaLC insertar(int elemento) {
        NodoLC nuevo = new NodoLC(elemento);

        if (!estaVacia()) {
            nuevo.siguiente = ultimo.siguiente;
            ultimo.siguiente = nuevo;
        }
        ultimo = nuevo;
        return this;
    }

    //listar
    public void mnostrarLista() {
        NodoLC auxiliar = ultimo.siguiente;
        String cadena = " ";

        do {
            cadena = cadena + "[" + auxiliar.dato + "]";
            auxiliar = auxiliar.siguiente;
        } while (auxiliar != ultimo.siguiente);
        JOptionPane.showMessageDialog(null, cadena,
                "Mostrar lista circular", JOptionPane.INFORMATION_MESSAGE);
    }

    //Eliminar
    public boolean eliminar(int elemento) {
        NodoLC actual;
        boolean encontrado = false;
        actual = ultimo;
        while (actual.siguiente != ultimo && !encontrado) {
            encontrado = (actual.siguiente.dato == elemento);
            if (!encontrado) {
                actual = actual.siguiente;
            }
        }

        encontrado = (actual.siguiente.dato == elemento);
        if (encontrado) {
            NodoLC auxiliar = actual.siguiente;
            if (ultimo == ultimo.siguiente) {
                ultimo = null;
            } else {
                if (auxiliar == ultimo) {
                    ultimo = actual;
                }
                actual.siguiente = auxiliar.siguiente;
            }
            auxiliar = null;
        }
        return encontrado == true;
    }

}
