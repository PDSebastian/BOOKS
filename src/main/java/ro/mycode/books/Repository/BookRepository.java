package ro.mycode.books.Repository;


import java.util.List;
import ro.mycode.books.model.Book;
public interface  BookRepository {
    List<Book> findAll();
    void afisareBooks();
}
