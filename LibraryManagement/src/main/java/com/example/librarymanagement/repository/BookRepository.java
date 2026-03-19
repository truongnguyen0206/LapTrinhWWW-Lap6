package com.example.librarymanagement.repository;

import com.example.librarymanagement.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    // Custom query để tìm kiếm theo tên/tác giả VÀ lọc theo loại sách
    @Query("SELECT b FROM Book b WHERE " +
            "(b.title LIKE %:k% OR b.author LIKE %:k%) " +
            "AND (:cId IS NULL OR b.category.id = :cId)")
    List<Book> searchAndFilter(@Param("k") String keyword, @Param("cId") Long categoryId);
}