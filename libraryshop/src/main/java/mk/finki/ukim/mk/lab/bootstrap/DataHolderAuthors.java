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

public class DataHolderAuthors {
    public static List<Author> authors = new ArrayList<>();

    @PostConstruct

    public void init() {
       authors.add(new Author((long)1,"Petre","Petrovski","Jas imam id:1"));
        authors.add(new Author((long)2,"Ivan","Ivanovski","Jas imam id:2"));
        authors.add(new Author((long)3,"Kire","Kirevski","Jas imam id:3"));
        authors.add(new Author((long)4,"Filip","Filipovski","Jas imam id:4"));
        authors.add(new Author((long)5,"Stefan","Stefanov","Jas imam id:5"));
    }


}
