/*HashMap en Java es una tabla hash basado en una implementación de la interfaz 
Map de Java, el cual será una colección de Key-value (clave-valor). Un HashMap 
permite nulos y no se encuentra ordenada.*/
package ListaDiccionario;

import java.security.KeyStore;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

public class TestHashMapTreeMap {

    public static void main(String[] args) {
        Map<Integer, String> diccionarioHash = new HashMap<>();
        diccionarioHash.put(1, "Sebas");
        diccionarioHash.put(2, "Pepe");
        diccionarioHash.put(3, "Leo");
        diccionarioHash.put(4, "Papa");

        System.out.println("HashMap");
        System.out.println("********************");
        for (Entry<Integer, String> entry : diccionarioHash.entrySet()) {
            System.out.println("Clave: " + entry.getKey() + " - " + "Valor: " + entry.getValue());
        }
        //se necesitan orden para la llave 
        System.out.println("");
        System.out.println("TreeMap");
        System.out.println("********************");

        Map<Integer, String> diccionarioTree = new TreeMap<>();
        diccionarioTree.put(1, "Sebas");
        diccionarioTree.put(2, "Pepe");
        diccionarioTree.put(3, "Leo");
        diccionarioTree.put(4, "Papa");

        for (Entry<Integer, String> entry1 : diccionarioTree.entrySet()) {
            System.out.println("Clave: " + entry1.getKey() + " - " + "Valor: " + entry1.getValue());
        }
        
        System.out.println("");
        System.out.println("LinkedHashMap");
        System.out.println("********************");

        Map<Integer, String> diccionarioLinke = new LinkedHashMap<>();
        diccionarioLinke.put(1, "Sebas");
        diccionarioLinke.put(2, "Pepe");
        diccionarioLinke.put(3, "Leo");
        diccionarioLinke.put(4, "Papa");

        for (Entry<Integer, String> entry1 : diccionarioLinke.entrySet()) {
            System.out.println("Clave: " + entry1.getKey() + " - " + "Valor: " + entry1.getValue());
        }

    }

}
