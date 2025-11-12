package com.xyzcorp.bookstore.controller;
import com.xyzcorp.bookstore.entity.BookInventory;
import com.xyzcorp.bookstore.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @PostMapping("/{bookId}/locations/{locationId}")
    public BookInventory addBookToLocation(@PathVariable Long bookId, @PathVariable Long locationId, @RequestParam int quantity) {
        return bookService.addBookToLocation(bookId, locationId, quantity);
    }

    @GetMapping("/{bookId}")
    public Map<String, Object> getBookDetails(@PathVariable Long bookId) {
        return bookService.getBookDetails(bookId);
    }
}
