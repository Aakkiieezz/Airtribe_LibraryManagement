package strategry;

import java.util.*;
import model.Book;

public interface SearchStrategy
{
    List<Book> search(List<Book> books, String query);
}