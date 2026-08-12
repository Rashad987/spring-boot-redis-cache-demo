package com.jet.redisbook2.rest;

import com.jet.redisbook2.dto.BookRequestDTO;
import com.jet.redisbook2.dto.BookResponseDTO;
import com.jet.redisbook2.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/book")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;
    @PostMapping("/add")
    public void addBook(@RequestBody BookRequestDTO dto){
        bookService.addBook(dto);
    }
    @GetMapping("/{id}")
    public BookResponseDTO getGroup(@PathVariable Long id){
        return bookService.getBook(id);
    }
    @GetMapping("/getBooks")
    public List<BookResponseDTO>getBooks(){
        return bookService.getBooks();
    }
}
