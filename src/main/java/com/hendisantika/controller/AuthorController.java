package com.hendisantika.controller;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Min;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hendisantika.entity.Author;
import com.hendisantika.exception.AuthorNotFoundException;
import com.hendisantika.service.framework.AuthorService;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {
  private final AuthorService authorService;

  @Autowired
  public AuthorController(AuthorService authorService) {
    this.authorService = authorService;
  }

  @GetMapping
  public List<Author> getAllAuthors() {
    return authorService.getAllAuthors();
  }

  @GetMapping(value = "/{id}")
  public Author getAuthorById(@PathVariable("id") @Min(1) Long id) {
    Author author = authorService.findById(id)
        .orElseThrow(() -> new AuthorNotFoundException("Author with ID " + id + " is not found!"));

    return author;
  }

  @PostMapping
  public Author addAuthor(@Valid @RequestBody Author author) {
    return authorService.save(author);
  }

  @PutMapping(value = "/{id}")
  public Author updateAuthor(@PathVariable("id") @Min(1) Long id, @Valid @RequestBody Author newAuthor) {
    Author author = authorService.findById(id)
        .orElseThrow(() -> new AuthorNotFoundException("Author with ID " + id + " is not found!"));

    author.setName(newAuthor.getName());
    author.setBiography(newAuthor.getBiography());

    return authorService.save(author);
  }

  @DeleteMapping(value = "/{id}")
  public String deleteAuthor(@PathVariable("id") @Min(1) Long id) {
    Author author = authorService.findById(id)
        .orElseThrow(() -> new AuthorNotFoundException("Author with ID " + id + " is not found!"));
    authorService.deleteById(author.getId());

    return "Author with ID " + id + " is deleted";
  }
}
