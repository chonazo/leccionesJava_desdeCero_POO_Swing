package ReduccionMutable;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class MainOptional {

    public static void main(String[] args) {
        new MainOptional();

    }

    public MainOptional() {
        List<String> isbn = List.of("345-89","978-25");
        List<Book> result = isbn.stream()
                .map(this::findBookByIsbn)
               // .filter(Optional::isPresent)
                //.map(Optional::get)
                .flatMap(Optional -> Optional.stream())//Stream<book>
                .collect(Collectors.toList());
        System.out.println(result);
    }
    
    

    Optional<Book> findBookByIsbn(String isbn) {
        List<Book> myBooks = Arrays.asList(
                new Book("345-89", "Sufriendo a Pedro", 2018, Genre.TERROR),
                new Book("923-45", "Los papeles por delante", 1998, Genre.THRILLER),
                new Book("978-25", "La vida de baldemero", 2017, Genre.COMEDY),
                new Book("923-46", "Los papeles por delante", 1998, Genre.THRILLER),
                new Book("978-25", "La vida de baldemero", 2017, Genre.COMEDY)
        );
        return myBooks.stream().filter(book -> book.getIsbn().equals(isbn)).findFirst();
    }

}
