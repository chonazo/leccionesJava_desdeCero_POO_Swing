package ArbolesBinarios;

public class NodoArbol {

    int dato;
    String nombre;
    NodoArbol hijoIzquierdo, hijoDerecho;

    public NodoArbol(int d, String nom) {
        this.dato = d;
        this.nombre = nom;
        this.hijoDerecho = null;
        this.hijoIzquierdo = null;
    }

    @Override
    public String toString() {
        return nombre + " Su datos es: " + dato;
    }

}
