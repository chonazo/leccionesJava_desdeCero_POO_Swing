package ReduccionMutable;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MainGgte {
    
    public static void main(String[] args) {
        new MainGgte();
        
    }
    
    public MainGgte() {
        List<Book> myBook = Arrays.asList(
                new Book("345-89", "Sufriendo a Pedro", 2018, Genre.TERROR),
                new Book("923-45", "Los papeles por delante", 1998, Genre.THRILLER),
                new Book("978-25", "La vida de baldemero", 2017, Genre.COMEDY),
                new Book("923-46", "Los papeles por delante", 1998, Genre.THRILLER),
                new Book("978-25", "La vida de baldemero", 2017, Genre.COMEDY)
        );
        //Recolección de un stream con filtrado
        /* Map<Genre, Long> result = myBook.stream()
        .collect(Collectors.groupingBy(Book::getGenre,
        Collectors.filtering(book -> book.getYearOfPublication()>= 2000, Collectors.counting())));
        System.out.println(result);*/
 /*Long result = Ordenación con comparadores avanzados)
        .collect(Collectors.filtering(book -> book.getYearOfPublication() >= 2000, Collectors.counting()));
        System.out.println(result);*/
        //Ordenación con comparadores avanzados
        /*myBook.stream()
        .sorted((book1,book2) -> book1.getYearOfPublication() - book2.getYearOfPublication())
        .forEach(System.out::println);*/
 /*myBook.stream()
        .sorted((book1,book2) -> book1.getTitle().compareTo(book2.getTitle()))
        .forEach(System.out::println);*/
 /*myBook.stream()
                //.sorted(Comparator.naturalOrder())//la clase Book debe implementar compareTo
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);*/
 /* myBook.stream()
                .sorted((book1, book2) -> {
                    int titleComparation = book1.compareTo(book2);
                    if (titleComparation != 0) {
                        return titleComparation;
                    } else {
                       // return book1.getYearOfPublication() - book2.getYearOfPublication();
                       return book2.getYearOfPublication() - book1.getYearOfPublication();
                    }
                }).forEach(System.out::println);*/

        //myBook.stream()
        //.sorted(Comparator.comparing(Book::getTitle))//orden natural
        //.sorted(Comparator.comparing(Book::getTitle, Comparator.reverseOrder()))//oredena de forma reversa
        //ordenamos segn el nombre y si son iguales por el año de menor a mayor
        //.sorted(Comparator.comparing(Book::getTitle).thenComparing(Book::getYearOfPublication))
        //ordenamos segn el nombre y si son iguales por el año mayor a menor
        /*.sorted(Comparator.comparing(Book::getTitle).thenComparing(Book::getYearOfPublication,
                        Comparator.reverseOrder()))*/
 /*.sorted(Comparator.comparing(Book::getTitle, Comparator.reverseOrder())
                        .thenComparing(Book::getYearOfPublication,Comparator.reverseOrder()))*/
 /* .sorted(Comparator.comparing(Book::getTitle, Comparator.reverseOrder())
                        .thenComparing(Book::getYearOfPublication,Comparator.reverseOrder())
                        //.thenComparing(Book::getIsbn)
                        .thenComparing(Book::getIsbn, Comparator.reverseOrder())
                )      
                .forEach(System.out::println);*/
 /*myBook.stream()
                       .sorted(Comparator.comparing(Book::getTitle, Comparator.reverseOrder())
                        .thenComparing(Book::getYearOfPublication, Comparator.reverseOrder())
                        .thenComparing(Book::getIsbn, Comparator.reverseOrder())
                )
                .findFirst()
                .ifPresentOrElse(book -> System.out.println(book.getTitle()),
                        () -> System.out.println("No hay un primer libro")
                );*/
        myBook.stream()
                .sorted(Comparator.comparing(Book::getTitle, Comparator.reverseOrder())
                        .thenComparing(Book::getYearOfPublication, Comparator.reverseOrder())
                        .thenComparing(Book::getIsbn, Comparator.reverseOrder())
                )
                //.filter(book -> book.getYearOfPublication() > 2020)
                .findFirst()
                .filter(book -> book.getGenre() == Genre.TERROR)
                .map(Book::getTitle)
                .ifPresentOrElse(System.out::println,
                        () -> System.out.println("No hay un primer libro")
                );
    }
    
}
