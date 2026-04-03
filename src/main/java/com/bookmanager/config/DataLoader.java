package com.bookmanager.config;

import com.bookmanager.model.Book;
import com.bookmanager.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * DATA LOADER — Seeds sample data on application startup
 * 
 * CommandLineRunner runs automatically when the app starts.
 * This is perfect for loading initial/sample data into the H2 database.
 */
@Component
public class DataLoader implements CommandLineRunner {

    private final BookRepository bookRepository;

    public DataLoader(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {
        // Only seed data if the database is empty
        if (bookRepository.count() == 0) {
            bookRepository.save(new Book(
                "The Great Gatsby",
                "F. Scott Fitzgerald",
                "A story of the mysteriously wealthy Jay Gatsby and his love for Daisy Buchanan, set in the Jazz Age on Long Island.",
                1925,
                "Classic Fiction"
            ));

            bookRepository.save(new Book(
                "To Kill a Mockingbird",
                "Harper Lee",
                "A novel about racial injustice in the Deep South, seen through the eyes of young Scout Finch.",
                1960,
                "Classic Fiction"
            ));

            bookRepository.save(new Book(
                "Clean Code",
                "Robert C. Martin",
                "A handbook of agile software craftsmanship. Learn to write code that is clean, readable, and maintainable.",
                2008,
                "Technology"
            ));

            bookRepository.save(new Book(
                "The Pragmatic Programmer",
                "Andrew Hunt & David Thomas",
                "From journeyman to master — a guide to becoming a better programmer through practical advice and timeless tips.",
                1999,
                "Technology"
            ));

            bookRepository.save(new Book(
                "Sapiens: A Brief History of Humankind",
                "Yuval Noah Harari",
                "An exploration of how Homo sapiens came to dominate the world, from the Stone Age to the Silicon Age.",
                2011,
                "Non-Fiction"
            ));

            System.out.println("✅ Sample data loaded: " + bookRepository.count() + " books");
        }
    }
}
