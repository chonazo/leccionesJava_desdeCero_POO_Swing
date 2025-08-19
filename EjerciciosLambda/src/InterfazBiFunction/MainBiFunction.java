package InterfazBiFunction;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

public class MainBiFunction {

    public static void main(String[] args) {
       // System.out.println(usingBiFunction("holalala", "lala", String::contains));
       System.out.print(usingBiFunctionAndThen(
              "Arriba" , 
               "Arriba", 
               String::equals, 
               MainBiFunction::sendResponse));
       
    }
    
    private static String sendResponse(boolean e){
        return e? "Son iguaes " : "Son diferentes";
    }

    private static <T, U, R> R usingBiFunction(T value, U value2, BiFunction<T, U, R> bifun) {
        return bifun.apply(value, value2);
    }

    private static <T, U, R, O> O usingBiFunctionAndThen(T value, U value2, BiFunction<T, U, R> bifun, Function<R, O> fun) {
        return bifun.andThen(fun)
                .apply(value, value2);
    }

}
