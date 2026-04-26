package model;

public class Book
{
    private final String isbn;
    private String title;
    private String author;
    private int publicationYear;
    private boolean available = true;

    public Book(String isbn, String title, String author, int year)
    {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publicationYear = year;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    public void setAuthor(String author)
    {
        this.author = author;
    }

    public void setPublicationYear(int year)
    {
        this.publicationYear = year;
    }

    public String getIsbn()
    {
        return isbn;
    }

    public String getTitle()
    {
        return title;
    }

    public String getAuthor()
    {
        return author;
    }

    public boolean isAvailable()
    {
        return available;
    }

    public void setAvailable(boolean available)
    {
        this.available = available;
    }

    @Override
    public String toString()
    {
        return title+" by "+author+" ("+isbn+")";
    }
}