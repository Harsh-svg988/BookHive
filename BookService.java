import java.util.*;

public class BookService {

    private List<Book> books;

    public BookService(List<Book> books) {
        this.books = books;
    }

    //  Total number of books by an author
    public int getTotalBooksByAuthor(String author) {
        int count = 0;
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                count++;
            }
        }
        return count;
    }

    //  All authors in the dataset
    public Set<String> getAllAuthors() {
        Set<String> authors = new HashSet<>();
        for (Book book : books) {
            authors.add(book.getAuthor());
        }
        return authors;
    }

    //  Names of all books by an author
    public List<String> getBooksByAuthor(String author) {
        List<String> authorBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                authorBooks.add(book.getTitle());
            }
        }
        return authorBooks;
    }

    // Classify with a user rating
    public List<String> getBooksByRating(double rating) {
        List<String> ratedBooks = new ArrayList<>();
        for (Book book : books) {
            if (book.getUserRating() == rating) {
                ratedBooks.add(book.getTitle());
            }
        }
        return ratedBooks;
    }
    //  Price of all the books by an author
    public Map<String, Double> getBooksAndPricesByAuthor(String author) {
        Map<String, Double> bookPrices = new LinkedHashMap<>();
        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                bookPrices.put(book.getTitle(), book.getPrice());
            }
        }
        return bookPrices;
    }
}
