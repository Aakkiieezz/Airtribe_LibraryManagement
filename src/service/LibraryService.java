package service;

import java.util.*;
import model.Book;
import model.Patron;
import strategry.SearchStrategy;

public class LibraryService
{
    private Map<String, Book> books = new HashMap<>();
    private Map<String, Patron> patrons = new HashMap<>();

    public void addBook(Book book)
    {
        books.put(book.getIsbn(), book);
    }

    public void updateBook(String isbn, String title, String author, Integer year, Boolean available)
    {
        Book book = books.get(isbn);
        if(book==null)
            return;
        if(title!=null)
            book.setTitle(title);
        if(author!=null)
            book.setAuthor(author);
        if(year!=null)
            book.setPublicationYear(year);
        if(available!=null)
            book.setAvailable(available);
    }

    public void removeBook(String isbn)
    {
        books.remove(isbn);
    }

    public List<Book> searchBooks(SearchStrategy strategy, String query)
    {
        return strategy.search(new ArrayList<>(books.values()), query);
    }

    public void addPatron(Patron patron)
    {
        patrons.put(patron.getId(), patron);
    }

    public void checkoutBook(String isbn, String patronId)
    {
        Book book = books.get(isbn);
        Patron patron = patrons.get(patronId);
        if(book!=null && patron!=null && book.isAvailable())
        {
            book.setAvailable(false);
            patron.borrowBook(book);
        }
    }

    public void returnBook(String isbn, String patronId)
    {
        Book book = books.get(isbn);
        Patron patron = patrons.get(patronId);
        if(book!=null && patron!=null)
        {
            book.setAvailable(true);
            patron.returnBook(book);
        }
    }
}