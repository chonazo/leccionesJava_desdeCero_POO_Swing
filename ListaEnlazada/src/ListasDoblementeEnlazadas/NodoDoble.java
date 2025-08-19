
package ListasDoblementeEnlazadas;

public class NodoDoble {
    public int dato;
    NodoDoble siguiente, anterior;

    //constructor para cuando la lista con enlase doble este vacia
    public NodoDoble(int el) {
        this(el,null,null);
    }
    
    //constructor para cuando ya hay nodos creados
    public NodoDoble(int el, NodoDoble s, NodoDoble a) {
        dato = el;
        siguiente = s;
        anterior = a;
    }
    
}
