package ro.mycode.books;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import ro.mycode.books.Repository.BookRepository;
import ro.mycode.books.Repository.BookRepositoryImpl;

import java.util.List;

@SpringBootApplication
public class BooksApplication {

    public static void main(String[] args) {
        SpringApplication.run(BooksApplication.class, args);



    }

}
