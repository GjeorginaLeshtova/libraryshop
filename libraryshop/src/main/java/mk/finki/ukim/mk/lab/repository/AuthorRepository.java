package mk.finki.ukim.mk.lab.repository;

import mk.finki.ukim.mk.lab.bootstrap.DataHolderAuthors;
import mk.finki.ukim.mk.lab.model.Author;
import mk.finki.ukim.mk.lab.model.exceptions.NotFoundException;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class AuthorRepository {
    public List<Author> findAll(){
        return DataHolderAuthors.authors;
    }

    public Author findById(Long id){
     Optional<Author> author = DataHolderAuthors.authors.stream().filter(a -> a.getId().equals(id)).findFirst();
     if(author.isEmpty()){
         throw new NotFoundException();
     }
    Author authorFound=author.get();
    return authorFound;
    }
}
