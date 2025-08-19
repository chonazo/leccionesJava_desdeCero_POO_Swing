//los elementos del conjunto se almacenan de menor a mayor 
package HashSetTreeSetLinkedHashSet;

import java.util.HashSet.*;
import com.sun.source.tree.Tree;
import java.util.Set;
import java.util.TreeSet;

public class TesTreeSet {

    public static void main(String[] args) {
        Set<String> conjuntoTree = new TreeSet<>();
        conjuntoTree.add("Bolivia");
        conjuntoTree.add("Peru");
        conjuntoTree.add("Colombia");
        conjuntoTree.add("Venezuela");
        conjuntoTree.add("Ecuador");
        conjuntoTree.add("Bolivia");
        conjuntoTree.add("Bolivia");
        conjuntoTree.add("Bolivia");
        
        System.out.println("TreeSet");
        System.out.println("********************");

        for (String valor : conjuntoTree) {
            System.out.println("Valor : " + valor);
        }
    }

}
