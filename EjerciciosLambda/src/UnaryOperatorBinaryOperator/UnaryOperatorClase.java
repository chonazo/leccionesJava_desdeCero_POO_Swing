package UnaryOperatorBinaryOperator;

import java.util.ArrayList;
import java.util.List;
import java.util.function.UnaryOperator;

public class UnaryOperatorClase {

    public static void main(String[] args) {
        List<String> inmLst = List.of("-Juan-", "-Laura-", "-Rosa-", "-Pedro-", "-Eloy-");

        usingUnaryOperator(String::toUpperCase, inmLst).forEach(System.out::println);
        System.out.println("");
        usingUnaryOperator(String::toLowerCase, inmLst).forEach(System.out::println);
        System.out.println("");

        usingUnaryOperatorAndThen(String::toUpperCase, String::strip, inmLst).forEach(System.out::println);

    }

    private static <T> List<T> usingUnaryOperatorAndThen(UnaryOperator<T> unOp, UnaryOperator<T> unOp2, List<T> lst) {
        List<T> newLst = new ArrayList<>();
        lst.forEach(element -> newLst.add(unOp.andThen(unOp2).apply(element)));
        return newLst;
    }

    private static <T> List<T> usingUnaryOperator(UnaryOperator<T> unOp, List<T> lst) {
        List<T> newLst = new ArrayList<>();
        lst.forEach(element -> newLst.add(unOp.apply(element)));
        return newLst;
    }

}
