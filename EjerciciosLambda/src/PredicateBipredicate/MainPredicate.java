package PredicateBipredicate;

import java.util.function.Predicate;

public class MainPredicate {

    public static void main(String[] args) {
        Predicate<Float> esMayorACero = value -> value > 0;
        Predicate<Float> esMenorA4000 = value -> value < 4000;
        Predicate<Float> orPredicate = Float::isFinite;
        Predicate<Float> notPredicate = Predicate.not(esMayorACero);

        var valide = usingPredicate(-2133f, esMayorACero, esMenorA4000, orPredicate);
        var result = valide ? "valor aceptado" : "valor rechazado";
        System.out.println(result);

        /*Predicate<Object> isString = e-> e instanceof String;
        var result = usingPredicate("hola", isString) ? "Es un string" : "No es un string";
        System.out.println(result);*/
    }

    private static <T> boolean usingPredicate(T value, Predicate<T> predicate) {
        return predicate.test(value);
    }

    private static <T> boolean usingPredicate(T value, Predicate<T> predicate, Predicate<T> andPredicate, Predicate<T> orPredicate) {
        return predicate.and(andPredicate)
                .or(orPredicate)
                .test(value);
    }

    static boolean isMayor(Integer t, Integer u) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    static boolean isGreater(Integer t, Integer u) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
