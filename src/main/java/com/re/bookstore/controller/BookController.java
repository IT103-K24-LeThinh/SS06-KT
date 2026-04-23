package com.re.bookstore.controller;

import com.re.bookstore.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/")
public class BookController {
    private final List<Book> books;

    public BookController() {
        books = new ArrayList<>();
        books.add(new Book(1, "Sách 1", "NVA", 150000));
        books.add(new Book(2, "Sách 2", "NVB", 100000));
        books.add(new Book(3, "Sách 3", "NVC", 50000));
        books.add(new Book(4, "Sách 4", "NBMĐ", 350000));
        books.add(new Book(5, "Sách 5", "LPT", 450000));
    }

    @GetMapping("/books")
    public String getAllBook(Model model) {
        model.addAttribute("books", books);
        return "book";
    }

    @GetMapping("/books/{id}")
    public String getBookDetail(@PathVariable(name = "id", required = false) Integer id, Model model) {
        Book book = books.stream()
                .filter(i -> i.getId() == (id))
                .findFirst()
                .orElse(null);

        model.addAttribute("book", book);
        return "book-detail";
    }


}
