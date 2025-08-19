/*HashSet: El conjunto de datos no se almacena en un orden especifico,
si bien se garantiza que no hay dulicados.  
 */
package HashSetTreeSetLinkedHashSet;

import java.util.HashSet.*;
import java.util.HashSet;
import java.util.Set;

public class TesHashSet {

    public static void main(String[] args) {
        Set<String> conjuntoHash = new HashSet<>();

        conjuntoHash.add("Paraguay");
        conjuntoHash.add("Peru");
        conjuntoHash.add("Brasil");
        conjuntoHash.add("Colombia");
        conjuntoHash.add("Colombia");
        conjuntoHash.add("Colombia");
        
        System.out.println("HashSet");
        System.out.println("********************");

        for (String valor : conjuntoHash) {
            System.out.println("Valor : " + valor);
        }

    }

}
