package com.library_project.demo_library.service;

import com.library_project.demo_library.model.Book;
import com.library_project.demo_library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository repo;

    @Autowired
    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    public Optional<Book> getBookById(int id) {
        return repo.findById(id);
    }

    public void addBook(Book book) {
        repo.save(book);
    }

    public void updateBook(Book book) {
        repo.save(book);
    }

    public void deleteBook(int id) {
        repo.deleteById(id);
    }
}
