package com.bookmanager.service;

import com.bookmanager.model.Book;
import com.bookmanager.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * SERVICE LAYER — Business Logic
 * 
 * This layer sits between the Controller and Repository.
 * It contains business logic and keeps the controller thin.
 * 
 * Why use a Service layer?
 *   1. Keeps business logic separate from web/HTTP concerns
 *   2. Makes code reusable (multiple controllers can use same service)
 *   3. Makes testing easier (you can test business logic independently)
 *   4. Good place for transaction management (@Transactional)
 */
@Service  // Marks this as a Spring-managed service component
public class BookService {

    private final BookRepository bookRepository;

    /**
     * Constructor Injection — Spring automatically injects the BookRepository.
     * This is the recommended way to inject dependencies (over @Autowired on fields).
     */
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    // ==================
    // CRUD OPERATIONS
    // ==================

    /** Get all books */
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    /** Find a single book by its ID */
    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    /** Save a new book or update an existing one */
    public Book save(Book book) {
        return bookRepository.save(book);
    }

    /** Delete a book by its ID */
    public void deleteById(Long id) {
        bookRepository.deleteById(id);
    }

    /** Count total number of books */
    public long count() {
        return bookRepository.count();
    }

    // ==================
    // SEARCH OPERATIONS
    // ==================

    /** Search books by title keyword */
    public List<Book> searchByTitle(String keyword) {
        return bookRepository.findByTitleContainingIgnoreCase(keyword);
    }

    /** Search books by author name */
    public List<Book> searchByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }

    /** Filter books by genre */
    public List<Book> findByGenre(String genre) {
        return bookRepository.findByGenreIgnoreCase(genre);
    }
}
