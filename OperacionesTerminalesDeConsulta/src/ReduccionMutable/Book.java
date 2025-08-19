
package ReduccionMutable;

import java.util.Objects;

class Book /*implements Comparable<Book>*/{
   private final String isbn;
   private final String title;
   private final int yearOfPublication;
   private final Genre genre;

    public Book(String isbn, String title, int yearOfPublication, Genre genre) {
       Objects.requireNonNull(isbn);
       Objects.requireNonNull(title);
       Objects.requireNonNull(genre);
        this.isbn = isbn;
        this.title = title;
        this.yearOfPublication = yearOfPublication;
        this.genre = genre;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public int getYearOfPublication() {
        return yearOfPublication;
    }

    public Genre getGenre() {
        return genre;
    }

    @Override
    public String toString() {
        return "Book{" + "isbn=" + isbn + ", title=" + title + ", yearOfPublication=" + yearOfPublication + ", genre=" + genre + '}';
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 53 * hash + Objects.hashCode(this.isbn);
        hash = 53 * hash + Objects.hashCode(this.title);
        hash = 53 * hash + this.yearOfPublication;
        hash = 53 * hash + Objects.hashCode(this.genre);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Book other = (Book) obj;
        if (this.yearOfPublication != other.yearOfPublication) {
            return false;
        }
        if (!Objects.equals(this.isbn, other.isbn)) {
            return false;
        }
        if (!Objects.equals(this.title, other.title)) {
            return false;
        }
        return this.genre == other.genre;
    }

    /*@Override
    public int compareTo(Book o) {
     return title.compareTo(o.title);
    }*/
   
   
}
