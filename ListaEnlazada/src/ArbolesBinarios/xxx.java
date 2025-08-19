
package ArbolesBinarios;

public class xxx {

    public static void main(String[] args) {
       ArbolBinario arbolito = new ArbolBinario();
       
       arbolito.agregarNodo(4, "g");
       arbolito.agregarNodo(6, "r");
       arbolito.agregarNodo(7, "t");
       arbolito.agregarNodo(8, "m"); 
       arbolito.inOrden(arbolito.raiz);
       
    }
    
}
