package com.xyzcorp.bookstore.service;
import com.xyzcorp.bookstore.entity.BookInventory;
import java.util.Map;

public interface BookService {
    BookInventory addBookToLocation(Long bookId, Long locationId, int quantity);
    Map<String, Object> getBookDetails(Long bookId);
}
