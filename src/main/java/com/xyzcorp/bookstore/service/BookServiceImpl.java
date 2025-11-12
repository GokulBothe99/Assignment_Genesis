package com.xyzcorp.bookstore.service;

import com.xyzcorp.bookstore.entity.*;
import com.xyzcorp.bookstore.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepo;
    private final LocationRepository locationRepo;
    private final BookInventoryRepository inventoryRepo;

    @Override
    public BookInventory addBookToLocation(Long bookId, Long locationId, int quantity) {
        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        Location location = locationRepo.findById(locationId)
                .orElseThrow(() -> new RuntimeException("Location not found"));

        BookInventory inventory = BookInventory.builder()
                .book(book)
                .location(location)
                .quantity(quantity)
                .build();

        return inventoryRepo.save(inventory);
    }

    @Override
    public Map<String, Object> getBookDetails(Long bookId) {
        Book book = bookRepo.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        List<BookInventory> inventories = inventoryRepo.findByBookAndQuantityGreaterThan(book, 0);

        List<Map<String, Object>> locations = inventories.stream().map(inv -> {
            Map<String, Object> locMap = new HashMap<>();
            locMap.put("locationName", inv.getLocation().getName());
            locMap.put("quantity", inv.getQuantity());
            return locMap;
        }).collect(Collectors.toList());

        Map<String, Object> result = new HashMap<>();
        result.put("bookId", book.getId());
        result.put("bookName", book.getName());
        result.put("locations", locations);

        return result;
    }
}
