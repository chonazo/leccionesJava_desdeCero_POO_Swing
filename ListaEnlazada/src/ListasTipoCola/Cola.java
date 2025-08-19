package ListasTipoCola;

import javax.swing.JOptionPane;

public class Cola {

    private Nodo inicioCola, finalCola;
    String Cola = "";

    public Cola() {
        inicioCola = null;
        finalCola = null;

    }

    //Metodo para saber si la cola esta vacia
    public boolean colaVacia() {

        if (inicioCola == null) {
            return true;
        } else {
            return false;
        }
    }

    //Metodo para insertar a la cola
    public void insertar(int informacion) {

        Nodo nuevo_nodo = new Nodo();
        nuevo_nodo.infirmacion = informacion;
        nuevo_nodo.siguiente = null;

        if (colaVacia()) {
            inicioCola = nuevo_nodo;
            finalCola = nuevo_nodo;
        } else {
            finalCola.siguiente = nuevo_nodo;
            finalCola = nuevo_nodo;
        }

    }

    //Metodo para extraer de la cola
    public int extraer() {
        if (!colaVacia()) {

            int infirmacion = inicioCola.infirmacion;

            if (inicioCola == finalCola) {
                inicioCola = null;
                finalCola = null;
            } else {
                inicioCola = inicioCola.siguiente;
            }
            return infirmacion;

        } else {
            return Integer.MAX_VALUE;
        }
    }

    //Metodo para mostrar el contenido de la cola
    public void mostrarContenido() {
        Nodo recorrido = inicioCola;
        String colaInvertida = "";

        while (recorrido != null) {
            Cola += recorrido.infirmacion + " ";
            recorrido = recorrido.siguiente;
        }

        String cadena[] = Cola.split(" ");

        for (int i = cadena.length; i >= 0; i--) {
            colaInvertida += " " + cadena[i];
        }

        JOptionPane.showMessageDialog(null, colaInvertida);
        Cola = "";
    }

}
