/*Los elementos del conjunto se encuentran en el orden que se insertan, similar 
a una lista pero sin dejar ingresar valores repetidos.
 */
package HashSetTreeSetLinkedHashSet;

import java.util.HashSet.*;
import java.util.LinkedHashSet;
import java.util.Set;

public class TestLinkedHashSet {

    public static void main(String[] args) {
        Set<Character> conjuntoLinked = new LinkedHashSet<>();
        conjuntoLinked.add('a');
        conjuntoLinked.add('e');
        conjuntoLinked.add('g');
        conjuntoLinked.add('z');
        conjuntoLinked.add('z');
        conjuntoLinked.add('z');

        System.out.println("LinkedHashSet");
        System.out.println("********************");

        for (Character valor : conjuntoLinked) {
            System.out.println("Valor : " + valor);
        }

    }

}
