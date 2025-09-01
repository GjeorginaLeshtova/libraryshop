package mk.finki.ukim.mk.lab.repository;


import mk.finki.ukim.mk.lab.bootstrap.DataHolderBooks;
import mk.finki.ukim.mk.lab.model.Author;
import mk.finki.ukim.mk.lab.model.Book;
import mk.finki.ukim.mk.lab.model.exceptions.InvalidArgumentsException;
import mk.finki.ukim.mk.lab.model.exceptions.NotFoundException;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class BookRepository {
    public List<Book> findAll(){
        return DataHolderBooks.books;
    }

    public Book findByIsbn(String isbn){
        Optional<Book> book= DataHolderBooks.books.stream().filter(b -> b.getIsbn().equals(isbn)).findFirst();
        if(book.isEmpty()){
            throw new NotFoundException();
        }
        Book bookFound = book.get();
        return bookFound;
    }

    public Author addAuthorToBook(Author author, Book book){
        Optional<Book> booktmp= DataHolderBooks.books.stream().filter(b -> b.getIsbn().equals(book.getIsbn())).findFirst();
        if(booktmp.isEmpty()){
            throw new NotFoundException();
        }
        booktmp.get().getAuthors().add(author);
       return  author;
    }
}
