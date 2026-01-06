package com.hendisantika.service.framework;

import java.util.List;
import java.util.Optional;

import com.hendisantika.entity.Author;

public interface AuthorService {
  List<Author> getAllAuthors();

  Optional<Author> findById(Long id);

  Optional<Author> findByName(String name);

  Author save(Author author);

  void deleteById(Long id);
}
