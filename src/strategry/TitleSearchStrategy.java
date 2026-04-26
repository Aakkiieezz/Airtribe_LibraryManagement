package strategry;

import java.util.*;
import model.Book;

public class TitleSearchStrategy implements SearchStrategy
{
    public List<Book> search(List<Book> books, String query)
    {
        List<Book> result = new ArrayList<>();
        for(Book b : books)
        {
            if(b.getTitle().toLowerCase().contains(query.toLowerCase()))
            {
                result.add(b);
            }
        }
        return result;
    }
}