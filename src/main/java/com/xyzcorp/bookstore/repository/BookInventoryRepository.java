package com.xyzcorp.bookstore.repository;
import com.xyzcorp.bookstore.entity.BookInventory;
import com.xyzcorp.bookstore.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookInventoryRepository extends JpaRepository<BookInventory, Long> {
    List<BookInventory> findByBookAndQuantityGreaterThan(Book book, int quantity);
}
