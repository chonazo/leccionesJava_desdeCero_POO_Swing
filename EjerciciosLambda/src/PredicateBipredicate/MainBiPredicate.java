
package PredicateBipredicate;

import java.util.function.BiPredicate;

public class MainBiPredicate {

    public static void main(String[] args) {
       BiPredicate<Integer,Integer> isGreater = MainBiPredicate::isGreater;
        System.out.println("Es mayor el primer numero? : " +isGreater.test(12314, 43));
        System.out.println("Es mayor el primer numero? : " +isGreater.negate().test(12314, 43));
    }
    
    public static boolean isGreater(Integer greater, Integer less){
        return greater > less;
    }
}
