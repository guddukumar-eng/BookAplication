package com.example.BookAplication.Service;

import com.example.BookAplication.Entity.Book;
import com.example.BookAplication.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {
    @Autowired
    BookRepository bookRepository;
    public Book addBook(Book book) {
       return bookRepository.save(book);
    }
}
