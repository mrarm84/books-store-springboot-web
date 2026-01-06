package com.hendisantika.service.framework;

import java.util.List;
import java.util.Optional;

import com.hendisantika.entity.Books;

public interface BooksService {
  List<Books> getAllBooks();

  List<Books> getTopRatedBooks();

  Optional<Books> findById(Long id);

  Books save(Books book);

  void deleteById(Long id);
}

