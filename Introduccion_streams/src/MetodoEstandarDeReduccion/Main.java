package MetodoEstandarDeReduccion;

import java.util.Comparator;
import java.util.Random;
import java.util.stream.Stream;

public class Main {

    Random random = new Random();

    public Main() {

         /*El metedo count() retorna un long con el numero de elementos de un stream 
         
         long cuantosSonPares = Stream.of(1,2,3)
                 .filter(n -> n % 2==0)
                 .count();//cuenta cuantos pares hay en el stream
         System.out.println(cuantosSonPares);
        */
         
        /* int result = IntStream.range(1,10)
                 .sum();//suma los numeros generados
         System.out.println(result);
         */
        
        /*int result = Stream.of(1,2,3)
                .mapToInt(valor -> valor.intValue())
                .sum();
        System.out.println(result);*/
        
        /*long result = Stream.of(1,2,3)
                .mapToInt(valor -> valor.intValue())
                .sum();
        System.out.println(result);*/
        
        /*OptionalInt result = Stream.of(1,2,3)
                .mapToInt(Integer::intValue)
                .max();
        System.out.println(result);*/
        
        /*OptionalInt result = Stream.of(1,2,3)
                //.filter(valor -> valor >=5)
                .mapToInt(Integer::intValue)
                .max();
        if(result.isPresent()){
        System.out.println(result.getAsInt());
        }*/
        
       /* Stream.of(1,2,3)
                .mapToInt(Integer::intValue)
                //.filter(x-> x >=5)
                .average()//muestra la media arimetica del stream (double)
                //.min()//muestra el maximo elemento del stream
                //.max()//muestra el maximo elemento del stream
               // .ifPresent(System.out::println); //si contiene elemento
                .ifPresentOrElse(System.out::println, () -> System.out.println("No hay elementos para mostrar"));*/
       
      /* Clases simples de reduccion en streams
       Stream.of(1,2,3)
               //.filter(valor -> valor > 5)
               //.max((valor1, valor2) -> valor1 - valor2)
               //.min((valor1, valor2) -> valor1 - valor2)
               //.max(Integer::compareTo)
               //.min(Integer::compareTo)
               //.max(Comparator.naturalOrder())
               //.min(Comparator.naturalOrder())
               .ifPresentOrElse(System.out::println, ()-> System.out.println("No hay elementos para mostrar"));
        */
    }

    public static void main(String[] args) {
        new Main();
    }

    private int randomInt() {
        return random.nextInt(10);
    }

}
 