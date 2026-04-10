package com.session05.demo.controller;

import com.session05.demo.model.Book;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Controller
public class BookController {
    private final List<Book> books = List.of(
            new Book(1, "Doremon", "Robert C. Martin", 280000),
            new Book(2, "Effective Java", "Joshua Bloch", 350000),
            new Book(3, "Spring In Action", "Craig Walls", 420000),
            new Book(4, "Refactoring", "Martin Fowler", 310000)
    );

    @GetMapping("/books")
    public String showBooks(Model model) {
        model.addAttribute("pageTitle", "Danh sach sach");
        model.addAttribute("books", books);
        return "books/list";
    }

    @GetMapping("/books/{id}")
    public String showBookDetail(@PathVariable("id") int id, Model model) {
        Book book = books.stream()
                .filter(item -> item.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        model.addAttribute("pageTitle", "Chi tiet sach");
        model.addAttribute("book", book);
        return "books/detail";
    }
}

