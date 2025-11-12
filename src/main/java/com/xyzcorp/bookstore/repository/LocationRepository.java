package com.xyzcorp.bookstore.repository;
import com.xyzcorp.bookstore.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;
public interface LocationRepository extends JpaRepository<Location, Long> {}
