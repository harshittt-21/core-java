package Streams.Intermediate;

import java.util.ArrayList;

import java.util.Comparator;
import java.util.List;

import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class IntermedDemo {
    public static void main(String[] args) {
        List<Book> books = new ArrayList<>();

        books.add(new Book("The Alchemist", 1988, 399.50, "Fiction"));
        books.add(new Book("Clean Code", 2008, 550.00, "Programming"));
        books.add(new Book("The Pragmatic Programmer", 1999, 600.00, "Programming"));
        books.add(new Book("Atomic Habits", 2018, 450.00, "Self-Help"));
        books.add(new Book("The Power of Now", 1997, 350.00, "Spirituality"));
        books.add(new Book("1984", 1949, 299.00, "Fiction"));
        books.add(new Book("Rich Dad Poor Dad", 1997, 400.00, "Finance"));
        books.add(new Book("Introduction to Algorithms", 2009, 950.00, "Education"));
        books.add(new Book("To Kill a Mockingbird", 1960, 375.00, "Classic"));
        books.add(new Book("Deep Work", 2016, 420.00, "Productivity"));
        //FILTERING
        Stream<Book> filtered = books.stream().filter(book -> book.price<500);
        filtered.forEach(System.out::println);

        //mapping
        Stream<String> upperCaseTitles = books.stream().map(book->book.title.toUpperCase());
        upperCaseTitles.forEach(System.out::println);

        //sorted
        Stream<Book> sortedBooks = books.stream().sorted(Comparator.comparingInt(book->book.publicationYear));
        sortedBooks.forEach(System.out::println);

        //unique
        Stream<Book> distinctBooks = books.stream().distinct();
        distinctBooks.forEach(System.out::println);

        //limit
        Stream<Book> limBooks = books.stream().limit(3);
        limBooks.forEach(System.out::println);

        //skipfirst2
        Stream<Book> skiptwo = books.stream().skip(2);
        skiptwo.forEach(System.out::println);


        //add suffix
        books.stream().map(book->book.title+"coming soon").forEach(System.out::println);

        System.out.println(books.stream().mapToDouble(book->book.price).reduce(0,Double::sum));
        System.out.println(books.stream().map(book->book.title).collect(Collectors.toList()));

    }
       static Function<Book,String> bookStringFunction= new Function<Book, String>() {
            @Override
            public String apply(Book book) {
                return book.getCategory();
            }
        };
}
