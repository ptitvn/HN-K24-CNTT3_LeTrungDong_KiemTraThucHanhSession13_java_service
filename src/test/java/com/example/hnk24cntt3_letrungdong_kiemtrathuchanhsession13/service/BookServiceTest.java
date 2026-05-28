package com.example.hnk24cntt3_letrungdong_kiemtrathuchanhsession13.service;

import com.example.hnk24cntt3_letrungdong_kiemtrathuchanhsession13.entity.Book;
import com.example.hnk24cntt3_letrungdong_kiemtrathuchanhsession13.exception.BookNotFoundException;
import com.example.hnk24cntt3_letrungdong_kiemtrathuchanhsession13.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    void getAllBooks_returnList() {
        when(bookRepository.findAll()).thenReturn(Arrays.asList(
                new Book(1L, "Book A", "Author A", "Category A", 10),
                new Book(2L, "Book B", "Author B", "Category B", 5)
        ));

        var books = bookService.getAllBooks();
        assertEquals(2, books.size());
    }

    @Test
    void getBookById_found() {
        Book book = new Book(1L, "Book A", "Author A", "Category A", 10);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        Book result = bookService.getBookById(1L);
        assertEquals("Book A", result.getTitle());
    }

    @Test
    void getBookById_notFound() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> bookService.getBookById(1L));
    }

    @Test
    void createBook_success() {
        Book book = new Book(null, "Book A", "Author A", "Category A", 10);
        when(bookRepository.save(book)).thenReturn(new Book(1L, "Book A", "Author A", "Category A", 10));

        Book result = bookService.createBook(book);
        assertNotNull(result.getId());
        verify(bookRepository, times(1)).save(book);
    }

    @Test
    void deleteBook_notFound() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(BookNotFoundException.class, () -> bookService.deleteBook(1L));
        verify(bookRepository, never()).delete(any());
    }
}
