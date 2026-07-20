package com.example.BookAplication.Controller;

import com.example.BookAplication.Entity.Book;
import com.example.BookAplication.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/book/v1")
public class BookController {

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping("/addBook")
    public ResponseEntity addBook(@RequestBody Book book){
        System.out.println("innnn aaaaaaaaaaaaaaaaa");
        Book savedBook = bookService.addBook(book);
        return ResponseEntity.ok(savedBook);

    }
}
