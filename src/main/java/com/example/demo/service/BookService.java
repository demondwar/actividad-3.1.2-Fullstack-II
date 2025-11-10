package com.example.demo.service;

import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAll() {
        return bookRepository.findAll();
    }

    public Book getById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Libro no encontrado: " + id));
    }

    public List<Book> search(String title, String author) {
        if (title != null && !title.isBlank() && author != null && !author.isBlank())
            return bookRepository.findByTitleContainingIgnoreCaseAndAuthorContainingIgnoreCase(title, author);
        if (title != null && !title.isBlank())
            return bookRepository.findByTitleContainingIgnoreCase(title);
        if (author != null && !author.isBlank())
            return bookRepository.findByAuthorContainingIgnoreCase(author);
        return getAll();
    }

    @Transactional
    public Book create(Book book) {
        return bookRepository.save(book);
    }

    @Transactional
    public Book update(Long id, Book changes) {
        Book current = getById(id);
        if (changes.getTitle() != null) current.setTitle(changes.getTitle());
        if (changes.getAuthor() != null) current.setAuthor(changes.getAuthor());
        return bookRepository.save(current);
    }

    @Transactional
    public void delete(Long id) {
        getById(id);
        bookRepository.deleteById(id);
    }
}
