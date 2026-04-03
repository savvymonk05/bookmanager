package com.bookmanager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * MODEL LAYER — Book Entity
 * 
 * This class represents the "Book" table in the database.
 * Each field maps to a column. JPA (Java Persistence API) handles
 * the conversion between this Java object and the database row.
 */
@Entity                  // Tells JPA: "this class maps to a database table"
@Table(name = "books")   // The table will be named "books"
public class Book {

    @Id                                          // Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-increment
    private Long id;

    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title must be under 200 characters")
    @Column(nullable = false)
    private String title;

    @NotBlank(message = "Author is required")
    @Size(max = 150, message = "Author must be under 150 characters")
    @Column(nullable = false)
    private String author;

    @Size(max = 1000, message = "Description must be under 1000 characters")
    @Column(length = 1000)
    private String description;

    @Column(name = "published_year")
    private Integer publishedYear;

    @Size(max = 50)
    private String genre;

    // ==================
    // CONSTRUCTORS
    // ==================

    /** Default constructor (required by JPA) */
    public Book() {
    }

    /** Convenience constructor for creating a book with all fields */
    public Book(String title, String author, String description, Integer publishedYear, String genre) {
        this.title = title;
        this.author = author;
        this.description = description;
        this.publishedYear = publishedYear;
        this.genre = genre;
    }

    // ==================
    // GETTERS & SETTERS
    // ==================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(Integer publishedYear) {
        this.publishedYear = publishedYear;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    // ==================
    // toString (for debugging)
    // ==================

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", genre='" + genre + '\'' +
                ", publishedYear=" + publishedYear +
                '}';
    }
}
