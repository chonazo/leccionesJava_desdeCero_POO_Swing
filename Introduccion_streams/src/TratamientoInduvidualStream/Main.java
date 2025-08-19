package TratamientoInduvidualStream;

import java.util.Comparator;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;



public class Main {

    Random random = new Random();

    public Main() {
/*
    Stream.of(2,4,6)
        .flatMap(this::getRandomNumbers)
        .forEach(System.out::println);//operacion terminal
        */
/*List<Integer> result = Stream.of(2,4,6)
        .peek(System.out::println)//operacion intermedia
        .collect(Collectors.toList());
        System.out.println(result); // operacion final
        */
/*Stream.of(2,4,6).parallel()
       // .forEach(System.out::println);
       .forEachOrdered(System.out::println);//imprime en orden 
*/
       
/*Stream.of(4,2,6)
       //.sorted()//con solo poner el metodo sorted() arregla el stream
       // .sorted(Comparator.reverseOrder())//arregla de forma reversa
        .sorted(Comparator.naturalOrder())//arregla en forma natural
       .forEach(System.out::println);
*/
Stream.of("Baldomero","German Gines","Ambrosio","Cesto Refugio")
        .sorted((s1,s2)-> s1.compareTo(s2))
        .limit(2)
        .forEach(System.out::println);
        
       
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
 