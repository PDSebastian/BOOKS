package ro.mycode.books.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import ro.mycode.books.Repository.BookRepository;

@Service
public class QueryServiceImpl implements QueryService {
    BookRepository bookRepository;
        public QueryServiceImpl(@Qualifier("bookRepositoryImpl") BookRepository bookRepository) {
            this.bookRepository = bookRepository;
        }

    @Override
    public void getAllBooks() {
        this.bookRepository.findAll();
    }
}
