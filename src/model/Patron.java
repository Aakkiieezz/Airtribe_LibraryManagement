package model;
import java.util.*;

public class Patron
{
    private final String id;
    private String name;
    private List<Book> borrowedBooks = new ArrayList<>();

    public Patron(String id, String name)
    {
        this.id = id;
        this.name = name;
    }

    public String getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public List<Book> getBorrowedBooks()
    {
        return borrowedBooks;
    }

    public void borrowBook(Book book)
    {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book)
    {
        borrowedBooks.remove(book);
    }
}