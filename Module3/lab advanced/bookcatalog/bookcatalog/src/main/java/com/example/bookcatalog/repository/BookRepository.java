package com.example.bookcatalog.repository;

import java.util.List;
import java.util.Optional;

import com.example.bookcatalog.model.Book;

public interface BookRepository {
    List<Book> findAll();
    Optional<Book> findById(Long id);
    Book save(Book book);
    void delete(Long id);
    boolean existsById(Long id);
}