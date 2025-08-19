package TransformaciónEnSreams;

import FiltradoStreams.*;
import streams.*;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main {

    Random random = new Random();

    public Main() {

        /*El metodo principal de transformacion (mapeo) es el metodo map(mapFuntion)
        que retorna un nuevo stream obtenido a partir de aplicar la funcion de 
        transformacion mapFunction indicada a cada uno de los elementos del stram original
        el tipo de stream resuoltante correspondera al tipo de retorno de la funcion de 
        trasformacion que puede ser distinto al tipo del stream original, eñ stream resultante
        contendra tantos elementos como el stream original
        
        Stream.of(1,2,3)
                .map(n -> "Valor " + n)
                .forEach(System.out::println);*/
        
       /*
        // List<Integer> resultado = IntStream.range(0, 10) // stream de InteStream
       List<String>resultado = IntStream.range(0, 10)//stream de cadena
                .boxed()//Stream Integer
                .map(integer -> "V("+integer * 2+")")//Stream<String>
                .collect(Collectors.toList());
        System.out.println(resultado);
        */
        
       /*List<Integer> resultado = Stream.of(2,4,6)
               .flatMap(this::getRandomNumbers)
               .collect(Collectors.toList());
        System.out.println(resultado);*/
       
      /* muestra los valores 1 del primer substream, 1 y 2 del segundo substream
       y 1,2,3 del tercer substream en ese orden
       
       Stream.of(1,2,3)
               .flatMap(n-> IntStream.rangeClosed(1, n).boxed())
               .forEach(System.out::println);*/
      
     /* Stream.of(1,2,3)
              .flatMapToInt(n -> IntStream.rangeClosed(1, n))
              .forEach(System.out::println);*/
        
    }

    public Stream<Integer> getRandomNumbers(Integer size){
        return random.ints(size, 0,10).boxed();
    }
    
    public static void main(String[] args) {
        new Main();
    }

    private int randomInt() {
        return random.nextInt(10);
    }

}
 