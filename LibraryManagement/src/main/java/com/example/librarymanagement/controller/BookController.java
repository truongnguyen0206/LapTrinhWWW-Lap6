package com.example.librarymanagement.controller;

import com.example.librarymanagement.entity.Book;
import com.example.librarymanagement.repository.BookRepository;
import com.example.librarymanagement.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookRepository bookRepo;

    @Autowired
    private CategoryRepository catRepo;

    // Hiển thị danh sách có tìm kiếm và lọc
    @GetMapping
    public String listBooks(Model model,
                            @RequestParam(value = "keyword", required = false, defaultValue = "") String keyword,
                            @RequestParam(value = "categoryId", required = false) Long categoryId) {
        model.addAttribute("books", bookRepo.searchAndFilter(keyword, categoryId));
        model.addAttribute("categories", catRepo.findAll());
        return "index"; // Sẽ tạo file index.html ở bước sau
    }

    // Xóa sách
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookRepo.deleteById(id);
        return "redirect:/books";
    }
}