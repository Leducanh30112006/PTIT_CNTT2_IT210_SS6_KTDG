package com.ra.ptit_cntt2_it210_ss6_ktdg.controller;

import com.ra.ptit_cntt2_it210_ss6_ktdg.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {
    private static final List<Book> books = new ArrayList<>();

    static {
        books.add(new Book(1, "Java Programming", "Author A", 29.99));
        books.add(new Book(2, "Spring Boot in Action", "Author B", 39.99));
        books.add(new Book(3, "Hibernate Mastery", "Author C", 25.50));
        books.add(new Book(4, "Microservices Patterns", "Author D", 45.00));
    }

    @GetMapping({"/list"})
    public String listBooks(Model model) {
        model.addAttribute("books", books);
        return "book-layout";
    }

    @GetMapping("/list/{id}")
    public String bookDetail(@PathVariable int id, Model model) {
        Book book = books.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);

        model.addAttribute("book", book);
        return "book-detail";
    }
}
