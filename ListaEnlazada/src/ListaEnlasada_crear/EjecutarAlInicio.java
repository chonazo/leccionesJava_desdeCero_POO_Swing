package ListaEnlasada_crear;

public class EjecutarAlInicio {

    public static void main(String[] args) {
        Lista lista = new Lista();
        lista.agregandoAlInicio("d");
        lista.agregandoAlInicio("d1");
        lista.agregandoAlInicio("d2");
        
        if(lista.estaVacia()){
            System.out.println("La lista esta vacia");
        }else{
            System.out.println("La lista no esta vacia");
        }
        
        System.out.println("La lista contiene "+ lista.contador()+ " elementos cargados");

        lista.mostrarLista();

        /*La impresion debe ser 
        [ d2 ]->[ d1 ]->[ d ]->
         */
    }

}
