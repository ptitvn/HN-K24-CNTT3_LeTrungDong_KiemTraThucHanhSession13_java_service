package com.example.hnk24cntt3_letrungdong_kiemtrathuchanhsession13.service;

import com.example.hnk24cntt3_letrungdong_kiemtrathuchanhsession13.entity.Book;
import com.example.hnk24cntt3_letrungdong_kiemtrathuchanhsession13.exception.BookNotFoundException;
import com.example.hnk24cntt3_letrungdong_kiemtrathuchanhsession13.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookService {
    private final BookRepository bookRepository;

    public List<Book> getAllBooks() {
        log.debug("Fetching all books");
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        log.debug("Fetching book with id {}", id);
        return bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id " + id));
    }

    public Book createBook(Book book) {
        log.debug("Creating book {}", book);
        return bookRepository.save(book);
    }

    public Book updateBook(Long id, Book book) {
        Book existing = getBookById(id);
        existing.setTitle(book.getTitle());
        existing.setAuthor(book.getAuthor());
        existing.setCategory(book.getCategory());
        existing.setQuantity(book.getQuantity());
        return bookRepository.save(existing);
    }

    public Book patchBook(Long id, Book book) {
        Book existing = getBookById(id);
        if (book.getQuantity() != null) {
            existing.setQuantity(book.getQuantity());
        }
        return bookRepository.save(existing);
    }

    public void deleteBook(Long id) {
        Book existing = getBookById(id);
        bookRepository.delete(existing);
    }
}
