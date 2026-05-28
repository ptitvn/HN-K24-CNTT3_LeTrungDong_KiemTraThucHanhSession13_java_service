package com.example.hnk24cntt3_letrungdong_kiemtrathuchanhsession13.controller;

import com.example.hnk24cntt3_letrungdong_kiemtrathuchanhsession13.entity.Book;
import com.example.hnk24cntt3_letrungdong_kiemtrathuchanhsession13.exception.BookNotFoundException;
import com.example.hnk24cntt3_letrungdong_kiemtrathuchanhsession13.service.BookService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookController.class)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookService bookService;

    @Test
    void getAllBooks_success() throws Exception {
        Mockito.when(bookService.getAllBooks()).thenReturn(List.of(
                new Book(1L, "Book A", "Author A", "Category A", 10),
                new Book(2L, "Book B", "Author B", "Category B", 5)
        ));

        mockMvc.perform(get("/api/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void getBookById_found() throws Exception {
        Mockito.when(bookService.getBookById(1L))
                .thenReturn(new Book(1L, "Book A", "Author A", "Category A", 10));

        mockMvc.perform(get("/api/books/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Book A"));
    }

    @Test
    void getBookById_notFound() throws Exception {
        Mockito.when(bookService.getBookById(1L))
                .thenThrow(new BookNotFoundException("Not found"));

        mockMvc.perform(get("/api/books/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void createBook_success() throws Exception {
        Book book = new Book(1L, "Book A", "Author A", "Category A", 10);
        Mockito.when(bookService.createBook(any(Book.class))).thenReturn(book);

        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Book A\",\"author\":\"Author A\",\"category\":\"Category A\",\"quantity\":10}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }
}
