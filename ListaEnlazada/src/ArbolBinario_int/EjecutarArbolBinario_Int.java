package ArbolBinario_int;

public class EjecutarArbolBinario_Int {

    public static void main(String[] args) {

        Arbol arbol = new Arbol();
        arbol.insertar(5);
        arbol.insertar(3);
        arbol.insertar(6);
        arbol.insertar(2);
        arbol.insertar(4);
        arbol.insertar(7);
        System.out.println("Recorriendo inorden:");
        arbol.inorden();
        arbol.eliminar(5);
        System.out.println("Recorriendo inorden despues de eliminar:");
        arbol.inorden();
    }

}