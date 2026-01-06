package com.hendisantika.service.implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hendisantika.entity.Author;
import com.hendisantika.repository.AuthorRepository;
import com.hendisantika.service.framework.AuthorService;

@Service
public class AuthorServiceImpl implements AuthorService {
  private final AuthorRepository authorRepository;

  @Autowired
  public AuthorServiceImpl(AuthorRepository authorRepository) {
    this.authorRepository = authorRepository;
  }

  @Override
  public List<Author> getAllAuthors() {
    return authorRepository.findAll();
  }

  @Override
  public Optional<Author> findById(Long id) {
    return authorRepository.findById(id);
  }

  @Override
  public Optional<Author> findByName(String name) {
    return authorRepository.findByName(name);
  }

  @Override
  public Author save(Author author) {
    return authorRepository.save(author);
  }

  @Override
  public void deleteById(Long id) {
    authorRepository.deleteById(id);
  }
}
