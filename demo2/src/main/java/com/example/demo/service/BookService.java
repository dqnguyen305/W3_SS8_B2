package com.example.demo.service;

import com.example.demo.dto.BookCreateDTO;
import com.example.demo.dto.BookUpdateStockDTO;
import com.example.demo.entity.Book;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Service
public class BookService {

    private final BookRepository bookRepository;

    private final String UPLOAD_DIR = "uploads";

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book createBook(BookCreateDTO dto) throws IOException {

        MultipartFile image = dto.getCoverImage();

        Files.createDirectories(Paths.get(UPLOAD_DIR));

        String fileName = UUID.randomUUID() + "_" + image.getOriginalFilename();

        Path filePath = Paths.get(UPLOAD_DIR, fileName);

        Files.copy(image.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setStock(dto.getStock());
        book.setCoverUrl(fileName);

        return bookRepository.save(book);
    }
    public Book updateBook(Long id, BookUpdateStockDTO dto){

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Không tìm thấy sách có id = " + id));

        book.setStock(dto.getStock());

        return bookRepository.save(book);
    }
}