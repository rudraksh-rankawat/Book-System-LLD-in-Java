
/* 
Services for:

1. Total number of books by an author
It takes the name of an author and dataset as input and returns the total number of books written by the author
2. All the authors in the dataset
Print name of all authors in the dataset
3. Names of all the books by an author
It takes the author as an input and returns all the books written by the author. Just for reference, Author is the second column, and Name (name of the book) is the first column in the dataset.
4. Classify with a user rating
It takes the rating as an input and returns all books with the user rating equal to rating.
5. Price of all the books by an author
It takes the name of the author as an input and returns the names and prices of all the books written by the author.
*/

import java.util.*;

public class BookService {
    private List<Book> books;

    public BookService(List<Book> books) {
        this.books = books;
    }

    // 1
    public long countBooksByAuthor(String author) {
        return books.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .count();
    }

    // 2
    public Set<String> getAllAuthors() {
        Set<String> authors = new HashSet<>();
        for (Book b : books) authors.add(b.getAuthor());
        return authors;
    }

    // 3
    public List<String> getBooksByAuthor(String author) {
        List<String> titles = new ArrayList<>();
        for (Book b : books)
            if (b.getAuthor().equalsIgnoreCase(author))
                titles.add(b.getTitle());
        return titles;
    }

    // 4
    public List<Book> getBooksByRating(double rating) {
        List<Book> result = new ArrayList<>();
        for (Book b : books)
            if (b.getUserRating() == rating)
                result.add(b);
        return result;
    }

    // 5
    public Map<String, Double> getBooksAndPricesByAuthor(String author) {
        Map<String, Double> map = new HashMap<>();
        for (Book b : books)
            if (b.getAuthor().equalsIgnoreCase(author))
                map.put(b.getTitle(), b.getPrice());
        return map;
    }
}
