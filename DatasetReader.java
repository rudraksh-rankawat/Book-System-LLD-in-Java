import java.io.*;
import java.util.*;



public class DatasetReader {
    public static List<Book> readBooks(String filename) {


        List<Book> books = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            br.readLine();

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)", -1);
                // handles commas inside quotes

                if (data.length != 7) continue; // skip malformed rows

                String title = data[0].replace("\"", "");
                String author = data[1].replace("\"", "");
                double userRating = Double.parseDouble(data[2]);
                int reviews = Integer.parseInt(data[3]);
                double price = Double.parseDouble(data[4]);
                int year = Integer.parseInt(data[5]);
                String genre = data[6].replace("\"", "");

                Book book = new Book(title, author, userRating, reviews, price, year, genre);
                books.add(book);
            }
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return books;
    }
}
