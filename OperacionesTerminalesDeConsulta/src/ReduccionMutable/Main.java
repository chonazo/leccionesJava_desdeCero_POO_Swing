package ReduccionMutable;

import java.util.Arrays;
import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        new Main();
    }

    public Main() {
        List<Book> myBook = Arrays.asList(
                new Book("345-89", "Sufriendo a Pedro", 2018, Genre.TERROR),
                new Book("923-45", "Los papeles por delante", 1998, Genre.THRILLER),
                new Book("978-25", "La vida de baldemero", 2017, Genre.COMEDY),
                new Book("923-45", "Los papeles por delante", 1998, Genre.THRILLER),
                new Book("978-25", "La vida de baldemero", 2017, Genre.COMEDY)
        );

        /*
        List<Book> result = myBook.stream()
        .filter(book -> book.getYearOfPublication() < 2000)
        .collect(Collectors.toList());
        result.add(new Book("580-65", "new book", 1500, Genre.COMEDY));
        System.out.println(result);*/
        /*lista inmodificable
        List<Book> result1 = myBook.stream()
        .filter(book -> book.getYearOfPublication() < 2000)
        .collect(Collectors.toUnmodifiableList());
        //result.add(new Book("580-65", "new book", 1500, Genre.COMEDY));
        System.out.println(result1);*/
        /* Set<Book> result3 = myBook.stream()
        .filter(book -> book.getYearOfPublication() < 2000)
        //.collect(Collectors.toSet());//modificable
        .collect(Collectors.toUnmodifiableSet());//inmodificable
        System.out.println(result3);*/
        /*para que nos pase una lista de tipo TreeSet debemos hacer que la clase Book
        implemente *implements Comparable<Book>*en este caso la comparacion de su metodo
        abtracto lo hicimos con title
        Set<Book> result4 = myBook.stream()
        .filter(book -> book.getYearOfPublication() < 2000)
        // .collect(Collectors.toCollection(() -> new TreeSet<>()));
        .collect(Collectors.toCollection(TreeSet::new));
        System.out.println(result4);*/
        /*Map<String, Book> result = myBook.stream()
        .distinct()
        .collect(Collectors.toMap(Book::getIsbn, Function.identity()));
        System.out.println(result);*/
        /* Map<String, Book> result = myBook.stream()
        .filter(book -> book.getYearOfPublication() < 2000)
        .collect(Collectors.toMap(Book::getIsbn, Function.identity(),
        (book1,book2) -> new Book(book1.getIsbn(), book1.getTitle() + "+"+ book2.getTitle(),book1.getYearOfPublication(), book1.getGenre())));
        System.out.println(result);*/
        /*Map<String, Book> result = myBook.stream()
        .filter(book -> book.getYearOfPublication() < 2000)
        .collect(Collectors.toMap(Book::getIsbn, Function.identity(),
        (book1,book2) -> new Book(book1.getIsbn(), book1.getTitle() + "+"+ book2.getTitle(),book1.getYearOfPublication(), book1.getGenre()),
        TreeMap::new)
        );
        System.out.println(result);*/
        /*Book[] result = myBook.stream()
        .filter(book -> book.getYearOfPublication() > 2000)
        .distinct()
        //.toArray(size -> new Book[size]);
        .toArray(Book[]::new);
        Arrays.stream(result).forEach(System.out::println);
        // System.out.println(Arrays.toString(result));*/
        /*String result = myBook.stream()
        .distinct()
        .map(Book::getTitle)
        //.collect(Collectors.joining(", "));
        .collect(Collectors.joining(", ","(",")"));
        System.out.println(result);*/
        /* String result = myBook.stream()
        .distinct()
        .filter(book -> book.getYearOfPublication() < 1900)
        .collect(Collectors.mapping(Book::getTitle, Collectors.joining(", ")));
        System.out.println(result);*/
        /* Map<Integer, List<Book>> result = myBook.stream()
        .collect(Collectors.groupingBy(book -> book.getYearOfPublication()));
        System.out.println(result);*/
        /* Map<Integer, String> result = myBook.stream()
        .collect(Collectors.groupingBy(Book::getYearOfPublication,
        Collectors.mapping(Book::getTitle, Collectors.joining(","))));
        System.out.println(result);
        Impresion
        {2017=La vida de baldemero,La vida de baldemero, 2018=Sufriendo a Pedro, 1998=Los papeles por delante,Los papeles por delante}
         */
        /*Map<Integer, String> result = myBook.stream()
        .collect(Collectors.groupingBy(Book::getYearOfPublication, TreeMap::new,
        Collectors.mapping(Book::getTitle, Collectors.joining(","))));
        System.out.println(result);*/
        /* Map<Integer, Long> collect = myBook.stream()
        .collect(Collectors.groupingBy(Book::getYearOfPublication,Collectors.counting()));
        System.out.println(collect);*/
        /* Long collect = myBook.stream()
        .filter(book -> book.getYearOfPublication() > 2000).count();
        System.out.println(collect);*/
        /*Map<Genre, Integer> collect = myBook.stream()
        .collect(Collectors.groupingBy(Book::getGenre,Collectors.summingInt(Book::getYearOfPublication)));
        System.out.println(collect);*/
        /* Map<Genre, Optional<Book>> result = myBook.stream()
        .collect(Collectors.groupingBy(Book::getGenre,
        Collectors.minBy(Comparator.comparing(Book::getYearOfPublication))));
        System.out.println(result);*/
        /*Map<Genre, IntSummaryStatistics> result = myBook.stream()
        .collect(Collectors.groupingBy(Book::getGenre,
        Collectors.summarizingInt(Book::getYearOfPublication)));
        System.out.println(result);*/
        /*Map<Boolean, List<Book>> result = myBook.stream()
        .collect(Collectors.partitioningBy(book -> book.getYearOfPublication() < 2000));
        System.out.println(result);*/
        Map<Boolean, Long> collect = myBook.stream()
                .collect(Collectors.partitioningBy(book -> book.getYearOfPublication() 
                        < 2000, Collectors.counting()));
        System.out.println(collect);
        
        
        
    }

}
