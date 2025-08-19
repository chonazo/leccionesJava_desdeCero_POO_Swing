
package ConsumerYBiConsumer;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ConsumersEjemplos {

    static List<Object> lst = new ArrayList<>();
    
    public static void main(String[] args) {
        lst.add("Hellooo bros");
        lst.add(2020);
        lst.add(true);
        lst.add(48.88f);
        usingConsumer("Hola soy un valor tipo T",System.out::println,lst::add,ConsumersEjemplos::printLst);
                
    }

    private static <T> void usingConsumer(T value, Consumer<T> consumer,Consumer<T>consumer2,Consumer<T> consumer3) {
      
       // consumer.accept(value);
       /*consumer.accept(value);
       consumer2.accept(value);
       consumer3.accept(value);*/
      var consumerComplete = consumer.andThen(consumer2)
               .andThen(consumer3);
      consumerComplete.accept(value);
        
    }
    
    private static <T> void printLst(T value){
        System.out.println("Se añadio a la lista el valor: "+value+"-- Total de valores en la lista");
        lst.forEach(System.out::println);
    }
    
      
}
