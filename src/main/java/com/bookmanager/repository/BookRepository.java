package com.bookmanager.repository;

import com.bookmanager.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * REPOSITORY LAYER — Data Access
 * 
 * This interface talks to the database. By extending JpaRepository,
 * Spring automatically provides implementations for common operations:
 * 
 *   - findAll()        → SELECT * FROM books
 *   - findById(id)     → SELECT * FROM books WHERE id = ?
 *   - save(book)       → INSERT or UPDATE
 *   - deleteById(id)   → DELETE FROM books WHERE id = ?
 *   - count()          → SELECT COUNT(*) FROM books
 * 
 * You can also define custom query methods by naming convention:
 *   - findByAuthor("Tolkien") → SELECT * FROM books WHERE author = 'Tolkien'
 */
@Repository  // Marks this as a Spring-managed data access component
public interface BookRepository extends JpaRepository<Book, Long> {

    // Custom query: find books by author name (Spring generates the SQL!)
    List<Book> findByAuthorContainingIgnoreCase(String author);

    // Custom query: find books by genre
    List<Book> findByGenreIgnoreCase(String genre);

    // Custom query: find books by title keyword
    List<Book> findByTitleContainingIgnoreCase(String keyword);
}
