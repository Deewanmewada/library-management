package com.kodewala.librarymanagement.controller;

import com.kodewala.librarymanagement.DTO.BookRequest;
import com.kodewala.librarymanagement.DTO.BookResponse;
import com.kodewala.librarymanagement.Service.BookService;
import com.kodewala.librarymanagement.entity.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("book")
public class BookController {

    @Autowired
    BookService service ;
    // save data
    @PostMapping("/save")
    public BookResponse saveBooks(@RequestBody BookRequest request) {
        return  service.saveBook(request);

    }

    @GetMapping("/findById/{id}")
    public BookResponse getById(@PathVariable("id") Long id) {
        return  service.findById(id);
    }

    //delete by id
    @GetMapping("/deleteBook/{id}")
    public  String deleteById(@PathVariable("id") Long id) {

        service.deleteById(id);
        return  "deleted :" + id;
    }

    // update api
    @GetMapping("/update/{id}")
    public BookResponse update(@PathVariable("id") Long id, @RequestBody BookRequest request) {

        return  service.updateBookData(request,id);
    }

    @GetMapping("/findAll")
    public List<Book> findAllBook(){
        return service.findAllBook();
    }


}