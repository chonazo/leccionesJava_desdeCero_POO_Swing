package ListaEnlasada_crear;

public class EjecutarAlFinal {

    public static void main(String[] args) {

        Lista lista = new Lista();
        lista.agregandoAlFinal("d");
        lista.agregandoAlFinal("d1");
        lista.agregandoAlFinal("d2");

        if (lista.estaVacia()) {
            System.out.println("La lista esta vacia");
        } else {
            System.out.println("La lista no esta vacia");
        }

        System.out.println("La lista contiene " + lista.contador() + " elementos cargados");

        System.out.println("El primer elemento de la lista es [ " + lista.primerElemento() + " ]->");
        System.out.println("El ultimo elemento de la lista es [ " + lista.ultimoElemento() + " ]->");

        if (lista.buscarDatos("d")) {
            System.out.println("El elemento existe en la lista");
        } else {
            System.out.println("El elemento no existe en la lista");
        }

        lista.mostrarLista();

        /*La impresion debe ser 
        [ d ]->[ d1 ]->[ d2 ]-> 
         */
        System.out.println("\nElemento eliminado: [ " + lista.EliminarElPrimerElemento()+" ]->");
        lista.mostrarLista();
    }

}
