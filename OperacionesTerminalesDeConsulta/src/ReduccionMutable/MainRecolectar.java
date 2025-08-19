package ReduccionMutable;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors.*;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.mapping;
import static java.util.stream.Collectors.toList;
import static java.util.stream.Collectors.collectingAndThen;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.toMap;

public class MainRecolectar {

    public static void main(String[] args) {
        new MainRecolectar();
    }

    public MainRecolectar() {
        List<Book> myBooks = Arrays.asList(
                new Book("345-89", "Sufriendo a Pedro", 2018, Genre.TERROR),
                new Book("923-45", "Los papeles por delante", 1998, Genre.THRILLER),
                new Book("978-25", "La vida de baldemero", 2017, Genre.COMEDY),
                new Book("923-45", "Los papeles por delante", 1998, Genre.COMEDY),
                new Book("923-46", "Segundo libro de thriller", 1998, Genre.THRILLER),
                new Book("978-25", "La vida de baldemero", 2017, Genre.COMEDY)
        );

        /*Map<Integer, List<String>> result = myBooks.stream()//.map(Book::getTitle).collect(toList());
        //.collect(mapping(Book::getTitle,toList()));
        .collect(groupingBy(Book::getYearOfPublication,mapping(Book::getTitle, toList())));
        System.out.println(result);*/
 /*String collect = myBooks.stream()
        .collect(collectingAndThen(counting(),valor -> valor + " books"));
        System.out.println(collect);*/
 /*Map<Integer, String> collect = myBooks.stream()
        .collect(groupingBy(Book::getYearOfPublication,
        collectingAndThen(counting(), valor -> valor +" books" )));
        System.out.println(collect);*/
        System.out.println("************************************************************");
        /*Optional<Integer> max = myBooks.stream()
                .map(Book::getYearOfPublication)
                .collect(Collectors.maxBy(Integer::compare));
        Optional<Integer> min = myBooks.stream()
                .map(Book::getYearOfPublication)
                .collect(Collectors.minBy(Integer::compare));
        if(max.isPresent() && min.isPresent()){
            System.out.println("Diferencia: " + (max.get() - min.get()));
        }else{
            System.out.println("No hay elementos en la lista");*/

       /* myBooks.stream()
                .map(Book::getYearOfPublication)
                .collect(Collectors.teeing(Collectors.maxBy(Integer::compare),
                        Collectors.minBy(Integer::compare),
                        (maxOptional, minOptional) -> maxOptional.map(valor -> valor - minOptional.get())
                )
             
            )
            .ifPresentOrElse(
                    (x-> System.out.println("Dierencia"+x)),
                    () ->System.out.println("No hay elementos en la lista"));*/
        System.out.println("****************************************************");
        /*Objetivo: obtener todos los generos de libros ordenados de mayor a menor numero de libros
          pero quedandonos con solo los generos de tengan mas de 1 libro.*/
        myBooks.stream()
                .collect(groupingBy(Book::getGenre, counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue() > 1)
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .collect(toMap(Map.Entry::getKey, Map.Entry::getValue,(entry1,entry2) -> entry1, LinkedHashMap::new));
        System.out.println();
    }

}
