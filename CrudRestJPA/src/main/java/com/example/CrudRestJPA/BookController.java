package com.example.CrudRestJPA;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


// combines 2 annotations, @Controller -> marks this class as a spring MVC controller
// @ResponseBody -> automatically serialized return values to JSON/XML in HTTP responses
@RestController
public class BookController {

    /* Autowire inject a dependency automatically by spring IoC container, instead of manually creating a new object
    "new BookRepo()", spring finds the matching bean and injects it - this is called dependency injection
     */
    @Autowired
    BookRepo bookRepo;

    // methods receives a Book object from the http request body, saves it to the database and returns the saved book as a json response
    @PostMapping("/books")
    // @requestbody -> data coming in and is passed as the http request body, getting data that much the fields in book
    public Book createBook(@RequestBody Book book) {
        /* in order to get the saved book with all of the information and primary key
        inserts a new record into the database if the book object has no id or updates the
        existing record, if it does
         */
        Book savedBook = bookRepo.save(book);
        return savedBook;
    }
    // Get Mapping for retrieving, just want data and not chaning anything on server use GET
    @GetMapping("/books")
    public List<Book> retrieveAllBooks() {
        // this repo method .findAll() returns all books
        return bookRepo.findAll();
    }
    // Update, use put mapping for updating
    // this is saying, if someone wants to update a book, they will give us the id and then update it
    @PutMapping("/books/{id}")
    public Book updateBook(@PathVariable int id, @RequestBody Book book) {
        book.setId(id);
        return bookRepo.save(book);
    }

    @DeleteMapping("/books/{id}")
    // response entity can return an object but can also return a status code
    public ResponseEntity<?> deleteBook(@PathVariable int id, @RequestBody Book book) {
        book.setId(id);
        bookRepo.delete(book);
        return ResponseEntity.ok().build();
    }
}
