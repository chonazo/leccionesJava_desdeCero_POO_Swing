package arraylist_metodos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Test_Lista {

    public static void main(String[] args) {

        //entre <> ponemos de que tipo va ser nuestro objeto 
        List<Integer> listaDeNumeros = new ArrayList<>();
        //add es para agregar 
        listaDeNumeros.add(10);
        listaDeNumeros.add(12);
        listaDeNumeros.add(3);
        listaDeNumeros.add(14);
     
        /*clear() borra todos los elementos   
        listaDeNumeros.clear(); */

        /*se usa para remover segun el indice (remove(index) las posiciones en este caso son 0 1 2 3 
       en este caso removera el numero 2 de la posicion 1
        listaDeNumeros.remove(1);*/
        
        /*Collections.sort() Es metodo ordena de menor a mayor el arreglo
        Collections.sort(listaDeNumeros);*/
        
        /* invertimos la lista
        Collections.reverse(listaDeNumeros);*/
        
        /* usamos for-each
        definimos el tipo (Integer) nombramos el objeto seguido de :  (valor:) 
        llamamos a la lista en este caso (listaDeNumeros)*/
        for (Integer valor : listaDeNumeros) {
            System.out.print("[ " + valor + " ]");
        }
        System.out.println("");

        //sise() no indica el  numero de elementos en una lista 
        System.out.println("El tamano de la lista es: " + listaDeNumeros.size());
       
        //con get() obtenemos el elemento segun la posicion que le indicamos 
        System.out.println("Obtenemos el elemento: " + listaDeNumeros.get(3));
        
        //indexOf() te indica en que posicion esta un elemento en este caso el 3 esta en la posicion 0 
        System.out.println("El elemento esta en la posicion: "+listaDeNumeros.indexOf(3));
       
        // con isEmpty() sabremos si la lista esta vacia o no 
        System.out.println("La lista esta vacia: " +listaDeNumeros.isEmpty());
        
        //para saber el elemento de mayor tamaño usamos Collections.max()
        System.out.println("El elemento de mayor tamaño es " + Collections.max(listaDeNumeros));
        
        // para saber el elemento de mayor tamaño usamos Collections.min()
        System.out.println("El elemento de mayor tamaño es: " + Collections.min(listaDeNumeros));
    }

}
