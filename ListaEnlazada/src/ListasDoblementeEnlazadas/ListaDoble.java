package ListasDoblementeEnlazadas;

import javax.swing.JOptionPane;

public class ListaDoble {

    private NodoDoble inicio, fin;

    public ListaDoble() {
        inicio = null;
        fin = null;
    }

    //Metodo para saber si la lista esta vacia
    public boolean estaVacia() {

        return inicio == null;
    }

    //metodo para agregar nodos al final
    public void agregarAlFinal(int el) {
        if (!estaVacia()) {
            fin = new NodoDoble(el, null, fin);
            fin.anterior.siguiente = fin;
        } else {
            inicio = fin = new NodoDoble(el);
        }

    }

    //Metodo para agregar al inicio
    public void agregrarAlInicio(int el) {

        if (!estaVacia()) {
            inicio = new NodoDoble(el, inicio, null);
            inicio.siguiente.anterior = inicio;
        } else {
            inicio = fin = new NodoDoble(el);

        }

    }

    //Metodo para mostrar lista inicio a fin
    public void mostrarListaInicioFin() {

        if (!estaVacia()) {

            String datos = "  ";
            NodoDoble auxiliar = inicio;

            while (auxiliar != null) {
                datos = datos + "[ " + auxiliar.dato + " ]";
                auxiliar = auxiliar.siguiente;
            }
            JOptionPane.showMessageDialog(null, datos,
                    "Mostrando Lista de inicio a Fin", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    public void mostrarListaFinInicio() {

        if (!estaVacia()) {

            String datos = "  ";
            NodoDoble auxiliar = fin;

            while (auxiliar != null) {
                datos = datos + "[ " + auxiliar.dato + " ]";
                auxiliar = auxiliar.anterior;
            }
            JOptionPane.showMessageDialog(null, datos,
                    "Mostrando Lista de Fin a inicio", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    //Metodo para eliminar del inicio
    public int eliminarDelInicio() {
        int elemento = inicio.dato;
        if (inicio == fin) {
            inicio = fin = null;
        } else {
            inicio = inicio.siguiente;
            inicio.anterior = null;
        }

        return elemento;
    }

    //Metodo int eliminarDelFinal
    public int eliminarDelFiaL() {
        int elemento = fin.dato;
        if (inicio == fin) {
            inicio = fin = null;

        } else {
            fin = fin.anterior;
            fin.siguiente = null;
        }
        return elemento;
    }

    //Metodo para eliminar cualquier nodo(inicio, intermedio o el ultimo) 
    public int eliminarCualquierElemento(int elemento) {
        NodoDoble temp = inicio;
        if (inicio == fin && temp.dato == elemento) {
            inicio = fin = null;
        } else {
            if (!estaVacia()) {

                while (temp != null && temp.dato != elemento) {
                    temp = temp.siguiente;
                }
            }

            if (temp != null) {
                if (temp != inicio) {
                    if (temp != fin) {
                        temp.siguiente.anterior = temp.anterior;
                        temp.anterior.siguiente = temp.siguiente;
                    } else {//eliminar  del final
                        fin = fin.anterior;
                        fin.siguiente = null;
                    }
                } else {//eliminar del inicial
                    inicio = inicio.siguiente;
                    inicio.anterior = null;
                }
            }
        }
        return elemento;
    }

}
