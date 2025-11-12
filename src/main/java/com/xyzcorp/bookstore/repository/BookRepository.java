package com.xyzcorp.bookstore.repository;
import com.xyzcorp.bookstore.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BookRepository extends JpaRepository<Book, Long> {}
