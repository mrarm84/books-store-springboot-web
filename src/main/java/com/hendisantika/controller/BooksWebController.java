package com.hendisantika.controller;

import com.hendisantika.entity.Author;
import com.hendisantika.entity.Books;
import com.hendisantika.service.framework.AuthorService;
import com.hendisantika.service.framework.BooksService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Controller
@AllArgsConstructor
public class BooksWebController {
  private BooksService booksService;
  private AuthorService authorService;

  @GetMapping("/")
  public String index(Model model) {
    model.addAttribute("books", booksService.getAllBooks());
    return "index";
  }

  @GetMapping("/create")
  public String create(Model model) {
    model.addAttribute("books", new Books());
    model.addAttribute("allAuthors", authorService.getAllAuthors());
    return "formBooks";
  }

  @PostMapping("/create")
  public String addBooks(Model model, Books books, @RequestParam(required = false) List<Long> authorIds) {
    if (authorIds != null && !authorIds.isEmpty()) {
      Set<Author> authors = authorIds.stream()
          .map(id -> authorService.findById(id))
          .filter(java.util.Optional::isPresent)
          .map(java.util.Optional::get)
          .collect(Collectors.toSet());
      books.setAuthors(authors);
    } else {
      books.setAuthors(new HashSet<>());
    }
    booksService.save(books);
    return "redirect:/";
  }

  @GetMapping("/detail/{id}")
  public String detail(@PathVariable Long id, Model model) {
    booksService.findById(id).ifPresent(book -> model.addAttribute("book", book));
    return "detailBook";
  }

  @GetMapping("/edit/{id}")
  public String edit(@PathVariable Long id, Model model) {
    booksService.findById(id).ifPresent(book -> model.addAttribute("books", book));
    model.addAttribute("allAuthors", authorService.getAllAuthors());
    return "formBooks";
  }

  @GetMapping("/delete/{id}")
  public String delete(@PathVariable Long id) {
    booksService.deleteById(id);
    return "redirect:/";
  }

  @GetMapping("/rate/{id}")
  public String rate(@PathVariable Long id, Model model) {
    booksService.findById(id).ifPresent(book -> model.addAttribute("book", book));
    return "formRating";
  }

  @PostMapping("/rate/{id}")
  public String submitRating(@PathVariable Long id, int rating) {
    booksService.findById(id).ifPresent(book -> {
      double currentRating = book.getRating() != null ? book.getRating() : 0.0;
      int currentCount = book.getRatingCount() != null ? book.getRatingCount() : 0;

      double newRating = ((currentRating * currentCount) + rating) / (currentCount + 1);
      book.setRating(newRating);
      book.setRatingCount(currentCount + 1);
      booksService.save(book);
    });
    return "redirect:/detail/" + id;
  }
}

