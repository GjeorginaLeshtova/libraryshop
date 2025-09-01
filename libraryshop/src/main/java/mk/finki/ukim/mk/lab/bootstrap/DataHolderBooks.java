package mk.finki.ukim.mk.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import lombok.Data;
import mk.finki.ukim.mk.lab.model.Author;
import mk.finki.ukim.mk.lab.model.Book;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
@Data
@Component
public class DataHolderBooks {
    public static List<Book> books = new ArrayList<>();
@PostConstruct
    public void init(){
    Integer i=0;
    List<Author> list = new ArrayList<>();
    list.add(DataHolderAuthors.authors.get(i));
     books.add(new Book("1000","Mathematics","Educational",2018,list));
List<Author> list2 = new ArrayList<>();
    list2.add(DataHolderAuthors.authors.get(++i));
    books.add(new Book("1001","Physics","Educational",2019, list2));
    List<Author> list3 = new ArrayList<>();
    list3.add(DataHolderAuthors.authors.get(++i));
    books.add(new Book("1002","Chemistry","Educational",2020,list3));
    List<Author> list4 = new ArrayList<>();
    list4.add(DataHolderAuthors.authors.get(++i));
    books.add(new Book("1003","Biology","Educational",2021,list4));
    List<Author> list5 = new ArrayList<>();
    list5.add(DataHolderAuthors.authors.get(++i));
    books.add(new Book("1004","History","Educational",2022,list5));
}
}
