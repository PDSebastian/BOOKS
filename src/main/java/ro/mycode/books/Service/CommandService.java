package ro.mycode.books.Service;

import ro.mycode.books.model.Book;

public interface CommandService {
    void addBook(Book book);
    void deleteBook(Book book);
}
