
package OperacionesDeConsultas;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class Consultas {

    public static void main(String[] args) {
        /*pregunta si todos cumplen con el predicado en este caso, no todos
        cumplen con el predicado dara un false
        boolean allMatch = Stream.of(1,2,3)
        .allMatch(n -> n % 2 != 0);
        System.out.println(allMatch);*/
        /*Pregunta si ningno cumple con el predicado en este caso dos cumplen dara un false
        boolean noneMatch = Stream.of(1,2,3)
        .noneMatch(n -> n % 2 != 0);
        System.out.println(noneMatch);*/
        /* pregunta si alguno cumple con el predicado en este caso dara un true
        boolean anyMatch = Stream.of(1,2,3)
        .anyMatch(n -> n % 2 != 0);
        System.out.println(anyMatch);*/
        /*devuelve el primer elemento de un stream
        Optional<Integer> findAny = Stream.of(1,2,3)
        .filter(n -> n % 2 != 0)
        .findAny();
        System.out.println(findAny);*/
        /*retorna algun elemento del stream no esta ndicado
        Optional<Integer> findAny = Stream.of(1,2,3)
        .filter(n -> n % 2 != 0)
        .findAny();
        System.out.println(findAny);*/
        
        /*//cuenta cuantos elemento hay en un stream
        long count = Stream.of(1,2,3)
                .count(); 
       // System.out.println(count);*/
        
      /*devuelve el ultimo elemento de una lista
      List<Integer> lisOfInterger = new ArrayList<>();
      lisOfInterger.add(1);
      lisOfInterger.add(2);
      lisOfInterger.add(3);
      
        long count = lisOfInterger.stream().count();
        Optional<Integer> findFirst = lisOfInterger.stream()
                .skip(count -1)
                .findFirst();
        System.out.println(findFirst);*/
        
      
    }
    
}
