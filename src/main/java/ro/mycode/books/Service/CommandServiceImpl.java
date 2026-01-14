package ro.mycode.books.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import ro.mycode.books.Repository.BookRepository;

import ro.mycode.books.model.Book;
@Service
public class CommandServiceImpl implements  CommandService {
    BookRepository bookRepository;

    public CommandServiceImpl(@Qualifier("bookRepositoryImpl2") BookRepository bookRepository) {
        this.bookRepository = bookRepository;

    }
    @Override
    public void addBook(Book book) {
       bookRepository.findAll().add(book);
    }

    @Override
    public void deleteBook(Book book) {
    bookRepository.findAll().remove(book);
    }
}
