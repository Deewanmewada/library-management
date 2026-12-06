package com.kodewala.librarymanagement.Service;

import com.kodewala.librarymanagement.DTO.BookRequest;
import com.kodewala.librarymanagement.DTO.BookResponse;
import com.kodewala.librarymanagement.entity.Book;
import com.kodewala.librarymanagement.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.text.html.parser.Entity;
import java.util.List;

@Service
public class BookService {

    @Autowired
    BookRepository repository;

    // save
    public BookResponse saveBook(BookRequest request) {

        Book entity = new Book();

        entity.setAuthor(request.getAuthor());
        entity.setTitle(request.getTitle());

        repository.save(entity);

        BookResponse response = new BookResponse();

        response.setId(entity.getId());
        response.setAuthor(entity.getAuthor());
        response.setTitle(entity.getTitle());


        return response;

    }

    //getById

    public BookResponse findById(Long id) {

        Book entity = repository.findById(id).orElseThrow();

        if (entity == null) {
            return null;
        }

        BookResponse response = new BookResponse();

        response.setId(entity.getId());
        response.setTitle(entity.getTitle());
        response.setAuthor(entity.getAuthor());

        return  response;

    }

    //delete
    public String deleteById(Long id){

        Book entity = repository.findById(id).orElse(null);

        if(entity == null) {
            return "not found";
        }

        repository.delete(entity);

        return "deleted data" ;

    }

    //update

    public BookResponse updateBookData(BookRequest request , Long id ) {
        Book entity = repository.findById(id).orElse(null);

        if(entity == null){
            return  null;
        }

        entity.setTitle(request.getTitle());
        entity.setAuthor(request.getAuthor());

        repository.save(entity);

        BookResponse response = new BookResponse();

        response.setId(entity.getId());
        response.setAuthor(entity.getAuthor());
        response.setTitle(entity.getTitle());

        return response;

    }

    //findAllData
    public List<Book> findAllBook(){
        return  repository.findAll();
    }



}