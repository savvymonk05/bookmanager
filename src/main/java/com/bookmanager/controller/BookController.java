package com.bookmanager.controller;

import com.bookmanager.model.Book;
import com.bookmanager.service.BookService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * CONTROLLER LAYER — Handles HTTP Requests
 * 
 * This is the "C" in MVC. The controller:
 *   1. Receives HTTP requests from the browser
 *   2. Calls the Service layer to process data
 *   3. Adds data to the Model (for the View to display)
 *   4. Returns the name of the View (Thymeleaf template) to render
 * 
 * URL Mapping Summary:
 *   GET  /              → Redirect to /books
 *   GET  /books         → List all books
 *   GET  /books/new     → Show "create book" form
 *   POST /books         → Save a new book
 *   GET  /books/{id}    → View a single book
 *   GET  /books/{id}/edit   → Show "edit book" form
 *   POST /books/{id}        → Update an existing book
 *   GET  /books/{id}/delete → Delete a book
 */
@Controller  // Marks this as a Spring MVC controller (returns views, not JSON)
public class BookController {

    private final BookService bookService;

    /** Constructor injection of BookService */
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // ==================
    // HOME PAGE
    // ==================

    /**
     * GET / → Redirects to the book list page
     */
    @GetMapping("/")
    public String home() {
        return "redirect:/books";
    }

    // ==================
    // LIST ALL BOOKS
    // ==================

    /**
     * GET /books → Shows a list of all books
     * 
     * @param keyword  Optional search keyword (from query param ?keyword=...)
     * @param model    The Model object — we add data here for Thymeleaf to use
     */
    @GetMapping("/books")
    public String listBooks(@RequestParam(value = "keyword", required = false) String keyword,
                            Model model) {

        if (keyword != null && !keyword.trim().isEmpty()) {
            // If user searched, find matching books
            model.addAttribute("books", bookService.searchByTitle(keyword));
            model.addAttribute("keyword", keyword);
        } else {
            // Otherwise, show all books
            model.addAttribute("books", bookService.findAll());
        }

        model.addAttribute("totalBooks", bookService.count());
        return "books/list";   // → renders templates/books/list.html
    }

    // ==================
    // VIEW SINGLE BOOK
    // ==================

    /**
     * GET /books/{id} → Shows details of a single book
     * 
     * @param id  The book ID from the URL path
     */
    @GetMapping("/books/{id}")
    public String viewBook(@PathVariable Long id, Model model) {
        return bookService.findById(id)
                .map(book -> {
                    model.addAttribute("book", book);
                    return "books/view";   // → renders templates/books/view.html
                })
                .orElse("redirect:/books");  // If not found, go back to list
    }

    // ==================
    // CREATE NEW BOOK
    // ==================

    /**
     * GET /books/new → Shows an empty form to create a new book
     */
    @GetMapping("/books/new")
    public String showCreateForm(Model model) {
        model.addAttribute("book", new Book());  // Empty book for the form
        model.addAttribute("isEdit", false);      // Tell the template this is "create" mode
        return "books/form";   // → renders templates/books/form.html
    }

    /**
     * POST /books → Saves the new book from the form
     * 
     * @param book    The book object populated from form fields
     * @param result  Validation results (checks @NotBlank, @Size, etc.)
     */
    @PostMapping("/books")
    public String createBook(@Valid @ModelAttribute("book") Book book,
                             BindingResult result,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            // If validation fails, show the form again with error messages
            model.addAttribute("isEdit", false);
            return "books/form";
        }

        bookService.save(book);
        redirectAttributes.addFlashAttribute("successMessage", "Book created successfully!");
        return "redirect:/books";
    }

    // ==================
    // EDIT EXISTING BOOK
    // ==================

    /**
     * GET /books/{id}/edit → Shows a form pre-filled with the book's data
     */
    @GetMapping("/books/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        return bookService.findById(id)
                .map(book -> {
                    model.addAttribute("book", book);
                    model.addAttribute("isEdit", true);  // Tell template this is "edit" mode
                    return "books/form";
                })
                .orElse("redirect:/books");
    }

    /**
     * POST /books/{id} → Updates an existing book
     */
    @PostMapping("/books/{id}")
    public String updateBook(@PathVariable Long id,
                             @Valid @ModelAttribute("book") Book book,
                             BindingResult result,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("isEdit", true);
            return "books/form";
        }

        book.setId(id);  // Make sure we update the right book
        bookService.save(book);
        redirectAttributes.addFlashAttribute("successMessage", "Book updated successfully!");
        return "redirect:/books/" + id;
    }

    // ==================
    // DELETE BOOK
    // ==================

    /**
     * GET /books/{id}/delete → Deletes a book and redirects to list
     */
    @GetMapping("/books/{id}/delete")
    public String deleteBook(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        bookService.deleteById(id);
        redirectAttributes.addFlashAttribute("successMessage", "Book deleted successfully!");
        return "redirect:/books";
    }
}
