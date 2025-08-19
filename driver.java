import java.util.*;

public class driver {
    public static void main(String[] args) {


        List<Book> books = DatasetReader.readBooks("data.csv");
        BookService service = new BookService(books);

        //print all authors
        System.out.println("All Authors:");
        for (String author : service.getAllAuthors()) {
            System.out.println(author);
        }

        //example 
        String searchAuthor = "George Orwell";
        System.out.println("\nBooks by " + searchAuthor + ": " + service.getBooksByAuthor(searchAuthor));
        System.out.println("Total books by " + searchAuthor + ": " + service.countBooksByAuthor(searchAuthor));


        System.out.println("\nBooks with rating 4.8:");
        for (Book b : service.getBooksByRating(4.8)) {
            b.printDetails();
        }

        System.out.println("\nPrices of books by " + searchAuthor + ":");
        for (Map.Entry<String, Double> entry : service.getBooksAndPricesByAuthor(searchAuthor).entrySet()) {
            System.out.println(entry.getKey() + " → $" + entry.getValue());
        }
    }
}
