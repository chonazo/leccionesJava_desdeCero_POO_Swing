
package Ejercicio1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrdenarLista {

    public void ordenar(){
       
        List <String> lista = new ArrayList<>();
        lista.add("Jorge");
        lista.add("Pepe");
        lista.add("Lelo");
        lista.add("Abuela");
        
        /* Forma imperativa
        Collections.sort(lista, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return o1.compareTo(o2);
            }
        });*/

    /***************************************************************************/
        
        //expresiones Lambda
        //Collections.sort(lista, (String o1, String o2) -> o1.compareTo(o2));
        
        Collections.sort(lista, String::compareTo);//referencia a metodo
        
        for(String elemento: lista) {
            System.out.println(elemento);
        }
    }
    
    public static void main(String[] args) {
        OrdenarLista app = new OrdenarLista();
        app.ordenar();
        
    }
    
}
