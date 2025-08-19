package ListaEnlasada_crear;

public class Nodo {

    String dato;
    //cada ves que creamos un nuevo objeto de la clase nodo estaremos creando un nuevo nodo
    Nodo siguiente;//sera el enlase al siguiente nodo
    
    //constructor para agregar datos al inicio de la lista 
    public Nodo(String d, Nodo sig) {

        dato = d;
        siguiente = sig;
    }
//constructor para agregar datos al final de cada lista
    public Nodo(String d) {
        dato = d;
        siguiente = null; //el puntero siempre apunta a null
    }

}
