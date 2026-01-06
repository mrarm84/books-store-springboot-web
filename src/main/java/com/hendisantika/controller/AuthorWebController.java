package com.hendisantika.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.hendisantika.entity.Author;
import com.hendisantika.service.framework.AuthorService;
import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class AuthorWebController {
  private AuthorService authorService;

  @GetMapping("/authors")
  public String index(Model model) {
    model.addAttribute("authors", authorService.getAllAuthors());
    return "authors";
  }

  @GetMapping("/authors/create")
  public String create(Model model) {
    model.addAttribute("author", new Author());
    return "formAuthor";
  }

  @PostMapping("/authors/create")
  public String addAuthor(Model model, Author author) {
    model.addAttribute("author", authorService.save(author));
    return "redirect:/authors";
  }

  @GetMapping("/authors/detail/{id}")
  public String detail(@PathVariable Long id, Model model) {
    authorService.findById(id).ifPresent(author -> model.addAttribute("author", author));
    return "detailAuthor";
  }

  @GetMapping("/authors/edit/{id}")
  public String edit(@PathVariable Long id, Model model) {
    authorService.findById(id).ifPresent(author -> model.addAttribute("author", author));
    return "formAuthor";
  }

  @GetMapping("/authors/delete/{id}")
  public String delete(@PathVariable Long id) {
    authorService.deleteById(id);
    return "redirect:/authors";
  }
}
