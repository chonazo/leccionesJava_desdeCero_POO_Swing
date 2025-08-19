package ListaTipoPila;

public class EjecutarPila {

    public static void main(String[] args) {

        Pila pila = new Pila();
        pila.insertar(10);
        pila.insertar(40);
        pila.insertar(3);

        System.out.println("la cantidad de nodos es"+ pila.cantidad());
        System.out.println("");
        pila.imprimir();
        System.out.println("");
        System.out.println("Extraemos de la pila el primer dato ingresado:[" + pila.extraer()+"] [ ]");
        System.out.println("");
        pila.imprimir();
        System.out.println("");
        pila.vacia();
        System.out.println("");
        System.out.println("la cantidad de nodos es " + pila.cantidad());

    }

}
