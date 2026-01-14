package ro.mycode.books.Repository;

import org.springframework.stereotype.Component;

import ro.mycode.books.model.Book;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
@Component
public class BookRepositoryImpl implements BookRepository {
    List<Book> books;
    public BookRepositoryImpl() {
        this.books = new ArrayList<Book>();
        this.loadBooks();
        System.out.println("Books have been loaded successfully");
    }
    void loadBooks() {
        try {
            Scanner sc = new Scanner(new File("C:\\Users\\adria\\Desktop\\mycode\\spring\\Books\\src\\main\\java\\ro\\mycode\\books\\data\\data"));
            while (sc.hasNextLine()) {
                String line = sc.nextLine();

                    this.books.add(new Book(line));

            }


        }catch (Exception e){
            e.printStackTrace();
        }


    }


    @Override
    public List<Book> findAll() {
        return  books;
    }

    @Override
    public void afisareBooks() {
        this.books.stream().forEach(book -> {System.out.println(book);});
    }
}
