import java.util.*;

public class Driver {
    public static void main(String[] args) {
        String fileName = "Resources/bestsellers with categories.csv";

        List<Book> books = DatasetReader.readBooksFromCSV(fileName);
        BookService service = new BookService(books);

        // Example Usage
        String author = "J.K. Rowling";

        System.out.println("Total books by " + author + ": " + service.getTotalBooksByAuthor(author));

        System.out.println("\nAll Authors:");
        for (String a : service.getAllAuthors()) {
            System.out.println(a);
        }

        System.out.println("\nBooks by " + author + ":");
        for (String title : service.getBooksByAuthor(author)) {
            System.out.println(title);
        }

        double rating = 4.9;
        System.out.println("\nBooks with rating " + rating + ":");
        for (String title : service.getBooksByRating(rating)) {
            System.out.println(title);
        }

        System.out.println("\nBooks and Prices by " + author + ":");
        Map<String, Double> bookPrices = service.getBooksAndPricesByAuthor(author);
        for (Map.Entry<String, Double> entry : bookPrices.entrySet()) {
            System.out.println(entry.getKey() + " - $" + entry.getValue());
        }
    }
}
