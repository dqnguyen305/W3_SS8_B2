package com.example.demo.controller;

import com.example.demo.dto.BookCreateDTO;
import com.example.demo.dto.BookUpdateStockDTO;
import com.example.demo.entity.Book;
import com.example.demo.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.io.IOException;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<Book> createBook(
            @ModelAttribute BookCreateDTO dto
    ) throws IOException {

        Book book = bookService.createBook(dto);

        return ResponseEntity.ok(book);
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<Book> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookUpdateStockDTO dto){

        return ResponseEntity.ok(bookService.updateBook(id, dto));

    }
}