import factory.BookFactory;
import model.Book;
import model.Patron;
import service.LibraryService;
import strategry.TitleSearchStrategy;

public class Main
{
    public static void main(String[] args)
    {
        LibraryService library = new LibraryService();
        Book b1 = BookFactory.createBook("1", "Clean Code", "Robert Martin", 2008);
        Book b2 = BookFactory.createBook("2", "Effective Java", "Joshua Bloch", 2018);
        library.addBook(b1);
        library.addBook(b2);
        library.updateBook("1", "Very Clean Code", "Robert Martin", 2010, null);
        Patron p1 = new Patron("P1", "Akash");
        library.addPatron(p1);
        library.checkoutBook("1", "P1");
        System.out.println("Search Results:");
        library.searchBooks(new TitleSearchStrategy(), "Clean").forEach(System.out::println);
        library.returnBook("1", "P1");
    }
}