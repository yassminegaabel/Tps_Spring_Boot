package com.example.bookcatalog.service;

import java.util.List;

import com.example.bookcatalog.model.Book;

public interface BookService {
    List<Book> findAllBooks();
    Book findBookById(Long id);
    Book createBook(Book book);
    Book updateBook(Long id, Book book);
    void deleteBook(Long id);
}