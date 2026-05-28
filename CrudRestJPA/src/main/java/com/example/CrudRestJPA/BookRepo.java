package com.example.CrudRestJPA;

import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;


// Database helper, talks to the mysql for me so we dont have to write any sql

// Interface is basically, list of abilities, basically saying that this repo can do database stuff

// we extend to JPArepo so we instantly get spring methods without writing sql, we pass in Book as the "T" generic which means this repo works with the book table/entity
// we pass in integer because the primary key type is integer

public interface BookRepo extends JpaRepository<Book, Integer> {

    // spring now automatically creates the query, spring interpets it is SELECT * FROM books, WHERE author = ?
    // we use List<Book> because multiple books can have the same author, so spring returns a list of books, not just ine book
    List<Book> findByAuthor(String author);

    List<Book> findByTitleContaining(String keyword);

    List<Book> findByPriceBetween(double minPrice, double maxPrice);
}
