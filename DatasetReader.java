import java.io.*;
import java.util.*;

public class DatasetReader {
    
    public static List<Book> readBooksFromCSV(String fileName) {
        List<Book> books = new ArrayList<>();
        String line;

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            br.readLine();

            while ((line = br.readLine()) != null) {
                String[] values = line.split(",(?=([^\"]*\"[^\"]*\")*[^\"]*$)"); 
                // ✅ regex: splits on commas but ignores those inside quotes

                if (values.length < 7) continue; 

                try {
                    String title = values[0].replaceAll("\"", "");   
                    String author = values[1].replaceAll("\"", "");
                    double userRating = Double.parseDouble(values[2]);
                    int reviews = Integer.parseInt(values[3]);
                    double price = Double.parseDouble(values[4]);
                    int year = Integer.parseInt(values[5]);
                    String genre = values[6].replaceAll("\"", "");

                    Book book = new Book(title, author, userRating, reviews, price, year, genre);
                    books.add(book);

                } catch (NumberFormatException e) {
                    System.out.println("Skipping malformed row: " + line);
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return books;
    }
}
