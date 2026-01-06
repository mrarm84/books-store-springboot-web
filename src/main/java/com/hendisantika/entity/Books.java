package com.hendisantika.entity;

import javax.persistence.*;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.HashSet;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "books")
public class Books {
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long id;

  @NotEmpty(message = "Title is required")
  @Column(nullable = false, name = "title")
  private String title;

  @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
  @JoinTable(
    name = "book_authors",
    joinColumns = @JoinColumn(name = "book_id"),
    inverseJoinColumns = @JoinColumn(name = "author_id")
  )
  private Set<Author> authors;

  @NotEmpty(message = "Description name is required")
  @Column(nullable = false, name = "description")
  private String description;

  @NotNull(message = "Price Number is required")
  @Column(nullable = false, name = "price")
  private int price;

  @NotNull(message = "Stock is required")
  @Column(nullable = false, name = "stock")
  private int stock;

  @Column(name = "rating", precision = 3, scale = 1)
  private Double rating;

  @Column(name = "rating_count")
  private Integer ratingCount;
}
