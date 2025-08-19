package ConsumerYBiConsumer;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

public class BiConsumerEjemplos {

    static List<Object> lst = new ArrayList<>();

    public static void main(String[] args) {
        lst.add("Hellooo bros");
        lst.add(2020);
        lst.add(true);
        lst.add(48.88f);
        usingBiConsumer(4, 1000, BiConsumerEjemplos::printBefore,lst::add,BiConsumerEjemplos::printAfter);

    }

    private static <T, U> void usingBiConsumer(T oneValue, U otherValue, BiConsumer<T, U> biconsumer,BiConsumer<T, U> biconsumer2,BiConsumer<T, U> biconsumer3) {
        biconsumer.andThen(biconsumer2)
                .andThen(biconsumer3)
                .accept(oneValue, otherValue);
    }

    private static void printBefore(Integer e, Integer v){
        System.out.println("En el index: " + e + " se añade: " + v);
    }
    
    private static void printAfter(Integer e, Integer v){
        System.out.println("En el index: " + e + " se añadio el elemento: " + v);
        lst.forEach(System.out::println);
    }
    
}
